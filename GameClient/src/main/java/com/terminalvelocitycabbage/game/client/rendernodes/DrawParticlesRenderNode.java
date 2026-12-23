package com.terminalvelocitycabbage.game.client.rendernodes;

import com.terminalvelocitycabbage.engine.client.renderer.ParticleRenderNode;
import com.terminalvelocitycabbage.engine.client.renderer.shader.ShaderProgramConfig;
import com.terminalvelocitycabbage.engine.ecs.Entity;
import com.terminalvelocitycabbage.game.client.GameClient;
import com.terminalvelocitycabbage.game.common.ecs.components.PlayerCameraComponent;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector3dc;

/**
 * Draws particles unlit from the player's camera. The scene is small enough to draw relative to the world's origin.
 */
public class DrawParticlesRenderNode extends ParticleRenderNode {

    private static final Vector3dc ORIGIN = new Vector3d();

    public DrawParticlesRenderNode(ShaderProgramConfig config) {
        super(config);
    }

    @Override
    protected Matrix4f getProjectionMatrix() {
        return player().getComponent(PlayerCameraComponent.class).getProjectionMatrix();
    }

    @Override
    protected Matrix4f getViewMatrix() {
        return player().getComponent(PlayerCameraComponent.class).getViewMatrix(player());
    }

    @Override
    protected Vector3dc getOrigin() {
        return ORIGIN;
    }

    private static Entity player() {
        return GameClient.getInstance().getManager().getFirstEntityWith(PlayerCameraComponent.class);
    }
}
