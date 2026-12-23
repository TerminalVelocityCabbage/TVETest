package com.terminalvelocitycabbage.game.client.registry;

import com.terminalvelocitycabbage.engine.registry.Identifier;
import com.terminalvelocitycabbage.game.client.ecs.RotateEntitiesSystem;
import com.terminalvelocitycabbage.game.common.GameCommon;
import com.terminalvelocitycabbage.game.common.ecs.components.PitchYawRotationComponent;
import com.terminalvelocitycabbage.game.common.ecs.components.PlayerCameraComponent;
import com.terminalvelocitycabbage.game.common.ecs.components.PositionComponent;
import com.terminalvelocitycabbage.templates.ecs.components.AnimationControllerComponent;
import com.terminalvelocitycabbage.templates.ecs.components.DirectionalLightComponent;
import com.terminalvelocitycabbage.templates.ecs.components.ModelComponent;
import com.terminalvelocitycabbage.templates.ecs.components.TransformationComponent;
import com.terminalvelocitycabbage.templates.ecs.components.VelocityComponent;
import com.terminalvelocitycabbage.templates.ecs.systems.AnimationSystem;
import com.terminalvelocitycabbage.templates.ecs.systems.ParticleSystem;
import com.terminalvelocitycabbage.templates.events.EntityComponentRegistrationEvent;
import com.terminalvelocitycabbage.templates.events.EntitySystemRegistrationEvent;
import com.terminalvelocitycabbage.templates.events.EntityTemplateRegistrationEvent;

public class GameEntities {

    public static Identifier PLAYER_ENTITY;
    public static Identifier SMILE_SQUARE_ENTITY;
    public static Identifier SAD_SQUARE_ENTITY;
    public static Identifier PIG_ENTITY;
    public static Identifier TYRANNOSAURUS_ENTITY;
    public static Identifier SUN_ENTITY;

    public static void registerComponents(EntityComponentRegistrationEvent event) {
        event.registerComponent(ModelComponent.class);
        event.registerComponent(AnimationControllerComponent.class);
        event.registerComponent(TransformationComponent.class);
        event.registerComponent(PositionComponent.class);
        event.registerComponent(PitchYawRotationComponent.class);
        event.registerComponent(PlayerCameraComponent.class);
        event.registerComponent(VelocityComponent.class);
        event.registerComponent(DirectionalLightComponent.class);
    }

    public static void createSystems(EntitySystemRegistrationEvent event) {
        event.createSystem(RotateEntitiesSystem.class);
        event.createSystem(AnimationSystem.class);
        event.createSystem(ParticleSystem.class);
    }

    public static void createEntityTemplates(EntityTemplateRegistrationEvent event) {
        PLAYER_ENTITY = event.createEntityTemplateFromFile(GameCommon.ID, "player");
        SMILE_SQUARE_ENTITY = event.createEntityTemplateFromFile(GameCommon.ID, "smile_square");
        SAD_SQUARE_ENTITY = event.createEntityTemplateFromFile(GameCommon.ID, "sad_square");
        PIG_ENTITY = event.createEntityTemplateFromFile(GameCommon.ID, "pig_test");
        TYRANNOSAURUS_ENTITY = event.createEntityTemplateFromFile(GameCommon.ID, "tyrannosaurus_adult_v2");
        SUN_ENTITY = event.createEntityTemplateFromFile(GameCommon.ID, "sun");
    }
}
