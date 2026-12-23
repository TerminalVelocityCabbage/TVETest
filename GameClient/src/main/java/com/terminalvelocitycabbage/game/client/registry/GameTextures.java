package com.terminalvelocitycabbage.game.client.registry;

import com.terminalvelocitycabbage.engine.client.renderer.materials.TextureArray;
import com.terminalvelocitycabbage.engine.registry.Identifier;
import com.terminalvelocitycabbage.game.client.GameClient;
import com.terminalvelocitycabbage.templates.events.ConfigureTexturesEvent;

import static com.terminalvelocitycabbage.engine.filesystem.resources.ResourceCategory.TEXTURE;

public class GameTextures {

    //Texture Resources
    public static final Identifier SMILE = TEXTURE.identifierOf(GameClient.ID, "smile");
    public static final Identifier SAD = TEXTURE.identifierOf(GameClient.ID, "sad");
    public static final Identifier SMILE_SMALL = TEXTURE.identifierOf(GameClient.ID, "smile_small");
    public static final Identifier SMILE_TINY = TEXTURE.identifierOf(GameClient.ID, "smile_tiny");
    public static final Identifier SAD_SMALL = TEXTURE.identifierOf(GameClient.ID, "sad_small");
    public static final Identifier HAPPY = TEXTURE.identifierOf(GameClient.ID, "happy");
    public static final Identifier PIG = TEXTURE.identifierOf(GameClient.ID, "pig_test");
    public static final Identifier TYRANNOSAURUS = TEXTURE.identifierOf(GameClient.ID, "tyranosaurus_adult_adult_male_tlw");

    public static final Identifier PARTICLE_BLOCK = TEXTURE.identifierOf(GameClient.ID, "particles/block");
    public static final Identifier PARTICLE_SMOKE = TEXTURE.identifierOf(GameClient.ID, "particles/smoke");
    public static final Identifier PARTICLE_SPARK = TEXTURE.identifierOf(GameClient.ID, "particles/spark");
    public static final Identifier[] PARTICLE_FLAME = {
            TEXTURE.identifierOf(GameClient.ID, "particles/flame_0"), TEXTURE.identifierOf(GameClient.ID, "particles/flame_1"),
            TEXTURE.identifierOf(GameClient.ID, "particles/flame_2"), TEXTURE.identifierOf(GameClient.ID, "particles/flame_3")};

    //Atlases
    public static Identifier DEFAULT_SCENE_ATLAS;
    public static Identifier UI_TEXTURE_ATLAS;
    //Texture arrays
    public static Identifier PARTICLE_TEXTURES;

    public static void cacheTextures(ConfigureTexturesEvent event) {

        DEFAULT_SCENE_ATLAS = event.registerAtlas(GameClient.ID, "default_scene");
        UI_TEXTURE_ATLAS = event.registerAtlas(GameClient.ID, "ui_texture_atlas");

        event.addTexture(SMILE, DEFAULT_SCENE_ATLAS);
        event.addTexture(SAD, DEFAULT_SCENE_ATLAS);
        event.addTexture(SMILE_SMALL, DEFAULT_SCENE_ATLAS);
        event.addTexture(SAD_SMALL, DEFAULT_SCENE_ATLAS);
        event.addTexture(SMILE_TINY, DEFAULT_SCENE_ATLAS);
        event.addTexture(HAPPY, DEFAULT_SCENE_ATLAS, UI_TEXTURE_ATLAS);
        event.addTexture(PIG, DEFAULT_SCENE_ATLAS);
        event.addTexture(TYRANNOSAURUS, DEFAULT_SCENE_ATLAS);

        PARTICLE_TEXTURES = event.registerTextureArray(GameClient.ID, "particles", TextureArray.Config.DEFAULT);
        event.addTexture(PARTICLE_BLOCK, PARTICLE_TEXTURES);
        event.addTexture(PARTICLE_SMOKE, PARTICLE_TEXTURES);
        event.addTexture(PARTICLE_SPARK, PARTICLE_TEXTURES);
        for (var frame : PARTICLE_FLAME) event.addTexture(frame, PARTICLE_TEXTURES);
    }

}
