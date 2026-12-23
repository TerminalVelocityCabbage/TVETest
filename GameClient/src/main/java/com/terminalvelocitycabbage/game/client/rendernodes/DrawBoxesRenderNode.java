package com.terminalvelocitycabbage.game.client.rendernodes;

import com.terminalvelocitycabbage.engine.client.particle.ParticleCollider.Box;
import com.terminalvelocitycabbage.engine.client.renderer.elements.VertexAttribute;
import com.terminalvelocitycabbage.engine.client.renderer.elements.VertexFormat;
import com.terminalvelocitycabbage.engine.client.renderer.model.Mesh;
import com.terminalvelocitycabbage.engine.client.renderer.shader.ShaderProgramConfig;
import com.terminalvelocitycabbage.engine.client.scene.Scene;
import com.terminalvelocitycabbage.engine.client.window.WindowProperties;
import com.terminalvelocitycabbage.engine.graph.RenderNode;
import com.terminalvelocitycabbage.engine.util.HeterogeneousMap;
import com.terminalvelocitycabbage.game.client.GameClient;
import com.terminalvelocitycabbage.game.client.particles.ParticleTestWorld;
import com.terminalvelocitycabbage.game.common.ecs.components.PlayerCameraComponent;

import java.util.List;

/**
 * Draws the particle scene's floor and boxes with a checker pattern.
 */
public class DrawBoxesRenderNode extends RenderNode {

    public static final VertexFormat FORMAT = VertexFormat.builder()
            .addElement(VertexAttribute.XYZ_POSITION)
            .addElement(VertexAttribute.XYZ_NORMAL)
            .build();

    private final Mesh mesh = mesh(ParticleTestWorld.BOXES);

    public DrawBoxesRenderNode(ShaderProgramConfig config) {
        super(config);
    }

    @Override
    public void execute(Scene scene, WindowProperties properties, HeterogeneousMap renderConfig, long deltaTime) {
        var player = GameClient.getInstance().getManager().getFirstEntityWith(PlayerCameraComponent.class);
        var camera = player.getComponent(PlayerCameraComponent.class);
        if (properties.isResized()) camera.updateProjectionMatrix(properties.getWidth(), properties.getHeight());
        var shader = getShaderProgram();
        shader.bind();
        shader.getUniform("projectionMatrix").setUniform(camera.getProjectionMatrix());
        shader.getUniform("viewMatrix").setUniform(camera.getViewMatrix(player));
        mesh.render();
        shader.unbind();
    }

    private static Mesh mesh(List<Box> boxes) {
        float[] data = new float[boxes.size() * 6 * 4 * 6];
        int[] indices = new int[boxes.size() * 6 * 6];
        int at = 0, vertex = 0, index = 0;
        for (var box : boxes) {
            for (int side = 0; side < 6; side++) {
                int axis = side / 2, a = (axis + 1) % 3, b = (axis + 2) % 3;
                boolean high = side % 2 == 1;
                for (int corner = 0; corner < 4; corner++) {
                    boolean u = corner == 1 || corner == 2, v = corner >= 2;
                    if (!high) { boolean swapped = u; u = v; v = swapped; } // the other way around, to face out
                    data[at + axis] = (float) (high ? box.max() : box.min()).get(axis);
                    data[at + a] = (float) (u ? box.max() : box.min()).get(a);
                    data[at + b] = (float) (v ? box.max() : box.min()).get(b);
                    data[at + 3 + axis] = high ? 1 : -1;
                    at += 6;
                }
                for (int i : new int[] {0, 1, 2, 0, 2, 3}) indices[index++] = vertex + i;
                vertex += 4;
            }
        }
        return new Mesh(FORMAT, data, indices);
    }
}
