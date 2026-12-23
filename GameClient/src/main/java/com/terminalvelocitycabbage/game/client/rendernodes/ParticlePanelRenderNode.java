package com.terminalvelocitycabbage.game.client.rendernodes;

import com.terminalvelocitycabbage.engine.client.ClientBase;
import com.terminalvelocitycabbage.engine.client.renderer.shader.ShaderProgramConfig;
import com.terminalvelocitycabbage.engine.client.ui.UITheme;
import com.terminalvelocitycabbage.engine.client.ui.WidgetRenderNode;
import com.terminalvelocitycabbage.engine.event.Event;
import com.terminalvelocitycabbage.game.client.particles.ParticleSettings;
import com.terminalvelocitycabbage.game.client.particles.ParticleTestWorld;
import com.terminalvelocitycabbage.game.client.registry.GameFonts;
import com.terminalvelocitycabbage.templates.events.UICharInputEvent;
import com.terminalvelocitycabbage.templates.events.UIClickEvent;
import com.terminalvelocitycabbage.templates.events.UIScrollEvent;

/**
 * The particle scene's controls: presets, every setting an effect has, and how to emit it.
 */
public class ParticlePanelRenderNode extends WidgetRenderNode {

    private UITheme theme;

    public ParticlePanelRenderNode(ShaderProgramConfig config) {
        super(config);
    }

    @Override
    @SuppressWarnings("unchecked")
    protected Class<? extends Event>[] getInterestedEvents() {
        return new Class[] {UIClickEvent.class, UIScrollEvent.class, UICharInputEvent.class};
    }

    @Override
    protected UITheme theme() {
        if (theme == null) theme = UITheme.dark(GameFonts.LEXEND_FONT);
        return theme;
    }

    @Override
    protected void declareContent() {
        var settings = ParticleTestWorld.SETTINGS;
        container("grow p-[12px]", () -> panel("particles", "w-[430px] fit-y", () -> {
            header("Particles", ClientBase.getInstance().getParticleManager().getParticles().size() + " alive");
            hint("WASD, space and shift move; hold right click to look.");
            property("Preset", () -> {
                var preset = dropdown("preset", "Pick one...", ParticleSettings.PRESETS);
                if (preset != null) {
                    settings.preset(preset);
                    ParticleTestWorld.burst();
                }
            });
            row(() -> {
                if (accentButton("burst", "Burst")) ParticleTestWorld.burst();
                if (button("clear", "Clear")) {
                    ParticleTestWorld.continuous = false;
                    ClientBase.getInstance().getParticleManager().clear();
                }
                label("Continuous");
                ParticleTestWorld.continuous = toggle("continuous", ParticleTestWorld.continuous);
            });
            scrollList("settings", "grow-x fit-y max-h-[460px] layout-[ttb] gap-[6px] pr-[10px]", () -> {
                for (var section : ParticleSettings.Section.values()) {
                    String title = section.name().charAt(0) + section.name().substring(1).toLowerCase();
                    if (!section(title, title, section == ParticleSettings.Section.EMISSION)) continue;
                    for (var choice : ParticleSettings.Choice.values()) {
                        if (choice.section != section) continue;
                        property(choice.label, () -> {
                            var picked = dropdown(choice.name(), settings.choices.get(choice), choice.options);
                            if (picked != null) settings.choices.put(choice, picked);
                        });
                    }
                    for (var number : ParticleSettings.Number.values()) {
                        if (number.section != section) continue;
                        // clamped, since a typed number may be past the slider's ends
                        property(number.label, () -> settings.numbers.put(number, Math.clamp(numberSlider(number.name(), settings.numbers.get(number), number.min, number.max, number.step), number.min, number.max)));
                    }
                }
            });
        }));
        ParticleTestWorld.update();
    }
}
