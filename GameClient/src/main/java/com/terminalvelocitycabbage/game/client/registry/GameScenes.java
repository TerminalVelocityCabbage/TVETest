package com.terminalvelocitycabbage.game.client.registry;

import com.terminalvelocitycabbage.engine.client.ClientBase;
import com.terminalvelocitycabbage.engine.client.particle.ParticleCollider;
import com.terminalvelocitycabbage.engine.client.scene.Scene;
import com.terminalvelocitycabbage.engine.ecs.Manager;
import com.terminalvelocitycabbage.engine.registry.Identifier;
import com.terminalvelocitycabbage.game.client.GameClient;
import com.terminalvelocitycabbage.game.client.particles.ParticleTestWorld;
import com.terminalvelocitycabbage.game.common.ecs.components.PitchYawRotationComponent;
import com.terminalvelocitycabbage.game.common.ecs.components.PlayerCameraComponent;
import com.terminalvelocitycabbage.game.common.ecs.components.PositionComponent;
import com.terminalvelocitycabbage.templates.events.SceneRegistrationEvent;

public class GameScenes {

    public static Identifier DEFAULT_SCENE;
    public static Identifier PARTICLE_SCENE;

    public static void init(SceneRegistrationEvent event) {
        DEFAULT_SCENE = event.registerSceneFromFile(GameClient.ID, "default");
        PARTICLE_SCENE = event.registerScene(GameClient.ID, "particles", Scene.builder()
                .renderGraph(GameRenderers.PARTICLE_RENDER_GRAPH)
                .textureArrays(GameTextures.PARTICLE_TEXTURES)
                .inputControllers(GameInput.UI_CLICK, GameInput.SCROLL, GameInput.MOVE_AROUND, GameInput.LOOK_AROUND, GameInput.CLOSE_WINDOW_ON_ESCAPE)
                .entities(GameScenes::createParticleCamera)
                .onInit(scene -> ClientBase.getInstance().getParticleManager().setCollider(ParticleCollider.boxes(ParticleTestWorld.BOXES)))
                .build());
    }

    // Back from the boxes, looking slightly down at them. This game's cameras hold the opposite of their position
    private static void createParticleCamera(Manager manager) {
        var player = manager.createEntity();
        player.addComponent(PositionComponent.class).setPosition(1.5f, -3f, -9f);
        player.addComponent(PitchYawRotationComponent.class).getRotation().set(0, -0.2f);
        player.addComponent(PlayerCameraComponent.class);
    }
}
