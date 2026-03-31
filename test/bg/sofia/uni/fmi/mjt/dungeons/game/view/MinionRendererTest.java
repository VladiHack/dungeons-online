package bg.sofia.uni.fmi.mjt.dungeons.game.view;

import bg.sofia.uni.fmi.mjt.dungeons.constants.TextConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.minion.Minion;
import bg.sofia.uni.fmi.mjt.dungeons.game.stats.StatAttribute;
import bg.sofia.uni.fmi.mjt.dungeons.game.stats.Stats;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class MinionRendererTest {

    @Test
    void render_shouldContainNewLines_whenMinionIsRendered() {
        Minion minion = mock(Minion.class);
        Stats stats = mock(Stats.class);

        when(minion.getStats()).thenReturn(stats);
        when(minion.getLevel()).thenReturn(3);

        when(stats.health()).thenReturn(new StatAttribute(20));
        when(stats.attack()).thenReturn(new StatAttribute(5));
        when(stats.defense()).thenReturn(new StatAttribute(2));

        String result = MinionRenderer.render(minion);

        assertTrue(result.contains(TextConstants.NEW_LINE), "Expected rendered minion output to be multiline");
    }

    @Test
    void render_shouldContainHealthValues_whenMinionIsRendered() {
        Minion minion = mock(Minion.class);
        Stats stats = mock(Stats.class);

        when(minion.getStats()).thenReturn(stats);
        when(minion.getLevel()).thenReturn(1);

        StatAttribute health = new StatAttribute(10);

        when(stats.health()).thenReturn(health);
        when(stats.attack()).thenReturn(new StatAttribute(3));
        when(stats.defense()).thenReturn(new StatAttribute(1));

        String result = MinionRenderer.render(minion);

        assertTrue(result.contains(
                String.valueOf(health.getCurrent())
        ) && result.contains(
                String.valueOf(health.getMax())
        ), "Expected rendered output to contain current and max health values");
    }

    @Test
    void render_shouldNotReturnBlankString_whenMinionIsRendered() {
        Minion minion = mock(Minion.class);
        Stats stats = mock(Stats.class);

        when(minion.getStats()).thenReturn(stats);
        when(minion.getLevel()).thenReturn(1);

        when(stats.health()).thenReturn(new StatAttribute(1));
        when(stats.attack()).thenReturn(new StatAttribute(1));
        when(stats.defense()).thenReturn(new StatAttribute(1));

        String result = MinionRenderer.render(minion);

        assertFalse(result.isBlank(), "Expected rendered minion output to be non-blank");
    }
}
