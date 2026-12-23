package com.terminalvelocitycabbage.game.client.particles;

import com.terminalvelocitycabbage.engine.client.ClientBase;
import com.terminalvelocitycabbage.engine.client.particle.ParticleCollider.Box;
import com.terminalvelocitycabbage.engine.client.particle.ParticleEmission;
import com.terminalvelocitycabbage.engine.client.particle.ParticleEmitter;
import org.joml.Vector3d;

import java.util.List;

/**
 * The boxes of the particle scene, and what emits particles over them. Only the window thread uses it.
 */
public final class ParticleTestWorld {

    // A floor, steps up on the left, and a wall on the right for particles to run into
    public static final List<Box> BOXES = List.of(
            new Box(-8, -1, -8, 8, 0, 8),
            new Box(-4, 0, -2, -2.5, 0.5, 2),
            new Box(-5.5, 0, -2, -4, 1, 2),
            new Box(2.5, 0, -2, 3, 2.5, 2));

    public static final ParticleSettings SETTINGS = new ParticleSettings();
    public static boolean continuous;

    private static ParticleEmitter emitter;
    private static Object applied; // what the emitter was started with

    private ParticleTestWorld() {
    }

    public static void burst() {
        ClientBase.getInstance().getParticleManager().burst(emission());
    }

    /** Starts, stops or restarts the emitter to match the settings. */
    public static void update() {
        Object wanted = continuous ? SETTINGS.snapshot() : null;
        if (wanted == null ? emitter == null : wanted.equals(applied)) return;
        if (emitter != null) emitter.stop();
        emitter = continuous ? ClientBase.getInstance().getParticleManager().start(emission()) : null;
        applied = wanted;
    }

    private static ParticleEmission emission() {
        // up where snow should start, else just over the floor
        boolean high = SETTINGS.choices.get(ParticleSettings.Choice.SHAPE).equals("Disc") && SETTINGS.numbers.get(ParticleSettings.Number.UPWARD) < 0;
        return new ParticleEmission(SETTINGS.build(), new Vector3d(0, high ? 5 : 1, 0)).direction(SETTINGS.direction());
    }
}
