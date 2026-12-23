package com.terminalvelocitycabbage.game.client.registry;

import com.terminalvelocitycabbage.engine.client.renderer.ParticleRenderNode;
import com.terminalvelocitycabbage.engine.client.renderer.RenderGraph;
import com.terminalvelocitycabbage.engine.client.renderer.shader.ShaderProgramConfig;
import com.terminalvelocitycabbage.engine.registry.Identifier;
import com.terminalvelocitycabbage.engine.util.HeterogeneousMap;
import com.terminalvelocitycabbage.game.client.GameClient;
import com.terminalvelocitycabbage.game.client.rendernodes.AnimationControllerTestUIRenderNode;
import com.terminalvelocitycabbage.game.client.rendernodes.DrawBoxesRenderNode;
import com.terminalvelocitycabbage.game.client.rendernodes.DrawParticlesRenderNode;
import com.terminalvelocitycabbage.game.client.rendernodes.DrawSceneRenderNode;
import com.terminalvelocitycabbage.game.client.rendernodes.ParticlePanelRenderNode;
import com.terminalvelocitycabbage.templates.events.RendererRegistrationEvent;

public class GameRenderers {

    //Render Node Identifiers
    public static Identifier DRAW_SCENE_RENDER_NODE;
    public static Identifier DRAW_ANIMATED_SCENE_RENDER_NODE;
    public static Identifier DRAW_UI_RENDER_NODE;
    public static Identifier DRAW_ANIMATION_CONTROLLER_UI;

    //Routine Node Identifiers
    public static Identifier UPDATE_ROTATIONS_ROUTINE_NODE;

    //Route Identifiers
    public static Identifier BOOLEAN_ROUTE;

    //Render Graph Identifiers
    public static Identifier DEFAULT_RENDER_GRAPH;
    public static Identifier PARTICLE_RENDER_GRAPH;
    //Graph configs
    public static HeterogeneousMap.Key<Boolean> PRINT_ON_EXECUTE = new HeterogeneousMap.Key<>("printOnExecute", Boolean.class);

    public static void init(RendererRegistrationEvent event) {

        //Render Nodes
        DRAW_SCENE_RENDER_NODE = event.registerNode(GameClient.ID, "drawScene");
        DRAW_ANIMATED_SCENE_RENDER_NODE = event.registerNode(GameClient.ID, "drawAnimatedScene");
        DRAW_UI_RENDER_NODE = event.registerNode(GameClient.ID, "drawUI");
        DRAW_ANIMATION_CONTROLLER_UI = event.registerNode(GameClient.ID, "drawAnimationControllerUI");
        //Routines
        UPDATE_ROTATIONS_ROUTINE_NODE = event.registerNode(GameClient.ID, "updateRotations");
        //Routes
        BOOLEAN_ROUTE = event.registerRoute(GameClient.ID, "booleanRoute");

        PARTICLE_RENDER_GRAPH = event.registerGraph(GameClient.ID, "draw_particle_scene",
                new RenderGraph(RenderGraph.RenderPath.builder()
                        .addRoutineNode(GameRoutines.PARTICLE_ROUTINE)
                        .addRenderNode(event.registerNode(GameClient.ID, "drawBoxes"), DrawBoxesRenderNode.class, GameShaders.BOXES_SHADER_PROGRAM_CONFIG)
                        .addRenderNode(event.registerNode(GameClient.ID, "drawParticles"), DrawParticlesRenderNode.class, ParticleRenderNode.shader())
                        .addRenderNode(event.registerNode(GameClient.ID, "drawParticlePanel"), ParticlePanelRenderNode.class, ShaderProgramConfig.EMPTY)
                )
        );

        DEFAULT_RENDER_GRAPH = event.registerGraph(GameClient.ID, "draw_scene",
                new RenderGraph(RenderGraph.RenderPath.builder()
                        .addRoutineNode(GameRoutines.DEFAULT_ROUTINE)
                        .addRenderNode(DRAW_SCENE_RENDER_NODE, DrawSceneRenderNode.class, GameShaders.MESH_SHADER_PROGRAM_CONFIG)
                        .addRenderNode(DRAW_ANIMATED_SCENE_RENDER_NODE, DrawSceneRenderNode.class, GameShaders.ANIMATED_MESH_SHADER_PROGRAM_CONFIG)
                        .addRenderNode(DRAW_ANIMATION_CONTROLLER_UI, AnimationControllerTestUIRenderNode.class, ShaderProgramConfig.EMPTY)
                        //.addRenderNode(DRAW_UI_RENDER_NODE, DrawTestTWUIRenderNode.class, ShaderProgramConfig.EMPTY)
                        .configure(PRINT_ON_EXECUTE, false)
                )
        );
    }

}

