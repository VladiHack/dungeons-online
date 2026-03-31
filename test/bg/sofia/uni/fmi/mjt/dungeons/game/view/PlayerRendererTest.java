package bg.sofia.uni.fmi.mjt.dungeons.game.view;

import bg.sofia.uni.fmi.mjt.dungeons.constants.TextConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PlayerRendererTest {

    @Test
    void render_shouldContainNewLines_whenPlayerIsRendered() {
        Player player = new Player(1);

        String result = PlayerRenderer.render(player);

        assertTrue(result.contains(TextConstants.NEW_LINE), "Expected rendered player output to be multiline");
    }

    @Test
    void render_shouldContainPlayerId_whenPlayerIsRendered() {
        Player player = new Player(42);

        String result = PlayerRenderer.render(player);

        assertTrue(result.contains("42"), "Expected rendered output to contain player id");
    }

    @Test
    void render_shouldNotReturnBlankString_whenPlayerIsRendered() {
        Player player = new Player(1);

        String result = PlayerRenderer.render(player);

        assertFalse(result.isBlank(), "Expected rendered player output to be non-blank");
    }
}
