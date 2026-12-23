package com.terminalvelocitycabbage.game.client.particles;

import com.terminalvelocitycabbage.engine.client.particle.ColorCurve;
import com.terminalvelocitycabbage.engine.client.particle.Curve;
import com.terminalvelocitycabbage.engine.client.particle.ParticleEffect;
import com.terminalvelocitycabbage.engine.client.particle.ParticleInfluence;
import com.terminalvelocitycabbage.engine.client.particle.ParticleMotion;
import com.terminalvelocitycabbage.engine.client.particle.ParticleSprite;
import com.terminalvelocitycabbage.engine.client.particle.SpawnShape;
import com.terminalvelocitycabbage.engine.util.Color;
import com.terminalvelocitycabbage.game.client.registry.GameTextures;
import org.joml.Vector3f;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * What the particle scene's panel can change, and the effect it adds up to.
 */
public class ParticleSettings {

    public enum Section { EMISSION, LOOK, INFLUENCES, COLLISION }

    /** Settings with a slider. */
    public enum Number {
        BURST(Section.EMISSION, "Burst count", 1, 500, 1, 32),
        RATE(Section.EMISSION, "Rate per second", 1, 2000, 1, 60),
        LIFETIME(Section.EMISSION, "Longest life (s)", 0.2f, 8, 0.1f, 1.7f),
        SHAPE_SIZE(Section.EMISSION, "Shape size", 0.1f, 4, 0.1f, 0.8f),
        SPEED(Section.EMISSION, "Outward speed", 0, 10, 0.1f, 2),
        UPWARD(Section.EMISSION, "Upward velocity", -5, 15, 0.1f, 1.8f),
        SPREAD(Section.EMISSION, "Random velocity", 0, 5, 0.1f, 0.6f),
        SIZE(Section.LOOK, "Size", 0.02f, 2, 0.02f, 0.16f),
        SPIN(Section.LOOK, "Spin (rad/s)", 0, 15, 0.5f, 0),
        GRAVITY(Section.INFLUENCES, "Gravity", -10, 40, 0.5f, 19),
        DRAG(Section.INFLUENCES, "Drag", 0, 10, 0.1f, 0.5f),
        WIND(Section.INFLUENCES, "Wind (needs drag)", -10, 10, 0.5f, 0),
        TURBULENCE(Section.INFLUENCES, "Turbulence", 0, 40, 0.5f, 0),
        VORTEX(Section.INFLUENCES, "Vortex spin", -40, 40, 0.5f, 0),
        PULL(Section.INFLUENCES, "Vortex pull", 0, 40, 0.5f, 0),
        ATTRACT(Section.INFLUENCES, "Attractor 2 above", -40, 40, 0.5f, 0),
        BOUNCE(Section.COLLISION, "Bounce", 0, 1, 0.05f, 0.3f),
        FRICTION(Section.COLLISION, "Friction", 0, 20, 0.5f, 8);

        public final Section section;
        public final String label;
        public final float min, max, step, initial;

        Number(Section section, String label, float min, float max, float step, float initial) {
            this.section = section;
            this.label = label;
            this.min = min;
            this.max = max;
            this.step = step;
            this.initial = initial;
        }
    }

    /** Settings with a list; the first option is the default. */
    public enum Choice {
        SHAPE(Section.EMISSION, "Shape", "Cube", "Point", "Sphere", "Sphere surface", "Disc", "Ring", "Cone"),
        DIRECTION(Section.EMISSION, "Direction", "Up", "Sideways", "Down"),
        TEXTURE(Section.LOOK, "Texture", "Block pieces", "Whole block", "Smoke", "Spark", "Flame (animated)"),
        BLEND(Section.LOOK, "Blend", "CUTOUT", "ALPHA", "ADDITIVE"),
        SIZE_CURVE(Section.LOOK, "Size over life", "Hold, then shrink", "Constant", "Shrink", "Grow"),
        COLOR(Section.LOOK, "Color over life", "White", "Fade out", "Fire", "Rainbow"),
        MOTION(Section.INFLUENCES, "Path over time", "None", "Helix", "Wave"),
        COLLIDE(Section.COLLISION, "Collide", "On", "Off");

        public final Section section;
        public final String label;
        public final List<String> options;

        Choice(Section section, String label, String... options) {
            this.section = section;
            this.label = label;
            this.options = List.of(options);
        }
    }

    public static final List<String> PRESETS = List.of("Block break", "Smoke", "Sparks", "Fire", "Fountain", "Vortex", "Snow", "Helix");

    public final Map<Number, Float> numbers = new EnumMap<>(Number.class);
    public final Map<Choice, String> choices = new EnumMap<>(Choice.class);

    public ParticleSettings() {
        preset("Block break");
    }

    /** Sets everything back, then what sets the preset apart. */
    public void preset(String name) {
        for (var number : Number.values()) numbers.put(number, number.initial);
        for (var choice : Choice.values()) choices.put(choice, choice.options.getFirst());
        switch (name) {
            case "Smoke" -> {
                set(Number.LIFETIME, 4, Number.SPEED, 0.2f, Number.UPWARD, 1, Number.SPREAD, 0.3f, Number.SIZE, 1, Number.SPIN, 0.5f, Number.GRAVITY, -0.5f, Number.TURBULENCE, 2, Number.RATE, 30, Number.SHAPE_SIZE, 0.3f);
                set(Choice.TEXTURE, "Smoke", Choice.BLEND, "ALPHA", Choice.SIZE_CURVE, "Grow", Choice.COLOR, "Fade out");
            }
            case "Sparks" -> {
                set(Number.SPEED, 7, Number.UPWARD, 3, Number.SIZE, 0.12f, Number.BOUNCE, 0.6f, Number.FRICTION, 1, Number.GRAVITY, 12, Number.BURST, 80);
                set(Choice.SHAPE, "Point", Choice.TEXTURE, "Spark", Choice.BLEND, "ADDITIVE", Choice.SIZE_CURVE, "Shrink", Choice.COLOR, "Fire");
            }
            case "Fire" -> {
                set(Number.LIFETIME, 1.2f, Number.SPEED, 0, Number.UPWARD, 1.5f, Number.SPREAD, 0.4f, Number.SIZE, 0.7f, Number.GRAVITY, -2, Number.RATE, 100, Number.SHAPE_SIZE, 0.6f);
                set(Choice.SHAPE, "Disc", Choice.TEXTURE, "Flame (animated)", Choice.BLEND, "ADDITIVE", Choice.SIZE_CURVE, "Shrink", Choice.COLOR, "Fire", Choice.COLLIDE, "Off");
            }
            case "Fountain" -> {
                set(Number.LIFETIME, 3, Number.SPEED, 9, Number.UPWARD, 0, Number.SPREAD, 0.2f, Number.SIZE, 0.12f, Number.GRAVITY, 12, Number.RATE, 400, Number.SHAPE_SIZE, 0.6f);
                set(Choice.SHAPE, "Cone", Choice.COLOR, "Rainbow");
            }
            case "Vortex" -> {
                set(Number.LIFETIME, 5, Number.SPEED, 0, Number.UPWARD, 0.8f, Number.SPREAD, 0, Number.SIZE, 0.15f, Number.GRAVITY, 0, Number.DRAG, 2, Number.VORTEX, 12, Number.PULL, 9, Number.RATE, 200, Number.SHAPE_SIZE, 2);
                set(Choice.SHAPE, "Ring", Choice.TEXTURE, "Spark", Choice.BLEND, "ADDITIVE", Choice.COLOR, "Rainbow", Choice.COLLIDE, "Off");
            }
            case "Snow" -> {
                set(Number.LIFETIME, 8, Number.SPEED, 0, Number.UPWARD, -1, Number.SPREAD, 0.2f, Number.SIZE, 0.08f, Number.GRAVITY, 2, Number.DRAG, 2, Number.WIND, 1, Number.TURBULENCE, 3, Number.RATE, 300, Number.SHAPE_SIZE, 4);
                set(Choice.SHAPE, "Disc", Choice.TEXTURE, "Spark", Choice.BLEND, "ALPHA");
            }
            case "Helix" -> {
                set(Number.LIFETIME, 3, Number.SPEED, 0, Number.UPWARD, 1, Number.SPREAD, 0, Number.SIZE, 0.12f, Number.GRAVITY, 0, Number.DRAG, 0, Number.RATE, 80);
                set(Choice.SHAPE, "Point", Choice.TEXTURE, "Spark", Choice.BLEND, "ADDITIVE", Choice.MOTION, "Helix", Choice.COLOR, "Rainbow", Choice.COLLIDE, "Off");
            }
            default -> { }
        }
    }

    // Number, value, number, value, ...
    private void set(Object... pairs) {
        for (int i = 0; i < pairs.length; i += 2) {
            if (pairs[i] instanceof Number number) numbers.put(number, ((java.lang.Number) pairs[i + 1]).floatValue());
            else choices.put((Choice) pairs[i], (String) pairs[i + 1]);
        }
    }

    private float get(Number number) {
        return numbers.get(number);
    }

    private String get(Choice choice) {
        return choices.get(choice);
    }

    /** The way the effect faces. */
    public Vector3f direction() {
        return switch (get(Choice.DIRECTION)) {
            case "Sideways" -> new Vector3f(1, 0, 0);
            case "Down" -> new Vector3f(0, -1, 0);
            default -> new Vector3f(0, 1, 0);
        };
    }

    /** What to compare to see whether the effect must be rebuilt. */
    public List<Object> snapshot() {
        return List.of(Map.copyOf(numbers), Map.copyOf(choices));
    }

    public ParticleEffect build() {
        int burst = (int) get(Number.BURST);
        float life = get(Number.LIFETIME), size = get(Number.SIZE), speed = get(Number.SPEED), spread = get(Number.SPREAD), spin = get(Number.SPIN);
        var effect = ParticleEffect.builder(GameTextures.PARTICLE_TEXTURES)
                .shape(shape(get(Number.SHAPE_SIZE)))
                .burst(burst, burst).rate(get(Number.RATE))
                .lifetime(life * 0.55f, life)
                .speed(speed * 0.4f, speed)
                .velocity(new Vector3f(0, get(Number.UPWARD), 0), new Vector3f(spread))
                .size(size * 0.6f, size).sizeOverLife(sizeCurve())
                .colorOverLife(color())
                .spin(-spin, spin)
                .blend(ParticleEffect.Blend.valueOf(get(Choice.BLEND)))
                .influences(new ParticleInfluence.Gravity(get(Number.GRAVITY)),
                        new ParticleInfluence.Drag(new Vector3f(get(Number.WIND), 0, 0), get(Number.DRAG)),
                        new ParticleInfluence.Turbulence(get(Number.TURBULENCE), 1),
                        new ParticleInfluence.Vortex(get(Number.VORTEX), get(Number.PULL)),
                        new ParticleInfluence.Attractor(new Vector3f(0, 2, 0), get(Number.ATTRACT)))
                .motion(motion());
        if (get(Choice.COLLIDE).equals("On")) effect.collide(get(Number.BOUNCE), get(Number.FRICTION));
        if (spin > 0) effect.randomRotation();
        switch (get(Choice.TEXTURE)) {
            case "Block pieces" -> effect.textures(GameTextures.PARTICLE_BLOCK).texturePiece(8, 32);
            case "Whole block" -> effect.textures(GameTextures.PARTICLE_BLOCK);
            case "Smoke" -> effect.textures(GameTextures.PARTICLE_SMOKE);
            case "Spark" -> effect.textures(GameTextures.PARTICLE_SPARK);
            default -> effect.sprites(new ParticleSprite(GameTextures.PARTICLE_FLAME)).framesPerSecond(10);
        }
        return effect.build();
    }

    private SpawnShape shape(float size) {
        return switch (get(Choice.SHAPE)) {
            case "Point" -> SpawnShape.point();
            case "Sphere" -> SpawnShape.sphere(size);
            case "Sphere surface" -> SpawnShape.sphereSurface(size);
            case "Disc" -> SpawnShape.disc(size);
            case "Ring" -> SpawnShape.ring(size);
            case "Cone" -> SpawnShape.cone(Math.min(size, 3) / 2); // the size sets its angle
            default -> SpawnShape.cube(size);
        };
    }

    private Curve sizeCurve() {
        return switch (get(Choice.SIZE_CURVE)) {
            case "Constant" -> Curve.constant(1);
            case "Shrink" -> Curve.linear(1, 0);
            case "Grow" -> Curve.linear(0.3f, 1.5f);
            default -> Curve.keys(0, 1, 0.75f, 1, 1, 0);
        };
    }

    private ColorCurve color() {
        return switch (get(Choice.COLOR)) {
            case "Fade out" -> ColorCurve.gradient(new Color(1f, 1f, 1f, 0.7f), new Color(0.7f, 0.7f, 0.7f, 0.4f), new Color(0.5f, 0.5f, 0.5f, 0f));
            case "Fire" -> ColorCurve.gradient(new Color(1f, 0.95f, 0.7f, 1f), new Color(1f, 0.5f, 0.1f, 0.8f), new Color(0.6f, 0.05f, 0f, 0f));
            case "Rainbow" -> ColorCurve.gradient(new Color(1f, 0.3f, 0.3f, 1f), new Color(1f, 1f, 0.3f, 1f), new Color(0.3f, 1f, 0.4f, 1f), new Color(0.3f, 0.6f, 1f, 1f), new Color(0.9f, 0.3f, 1f, 1f));
            default -> ColorCurve.gradient(new Color(1f, 1f, 1f, 1f));
        };
    }

    private ParticleMotion motion() {
        return switch (get(Choice.MOTION)) {
            case "Helix" -> (particle, dest) -> dest.set((float) Math.cos(particle.age * 6), 0, (float) Math.sin(particle.age * 6));
            case "Wave" -> (particle, dest) -> dest.set((float) Math.sin(particle.age * 4 + particle.seed * 2), 0, 0);
            default -> null;
        };
    }
}
