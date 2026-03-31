package bg.sofia.uni.fmi.mjt.dungeons.game.view;

import bg.sofia.uni.fmi.mjt.dungeons.constants.TextConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Backpack;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class BackpackRendererTest {

    @Test
    void render_shouldReturnSingleLine_whenBackpackIsEmpty() {
        Backpack backpack = mock(Backpack.class);
        when(backpack.isEmpty()).thenReturn(true);

        String result = BackpackRenderer.render(backpack);

        assertFalse(result.contains(TextConstants.NEW_LINE), "Expected single-line output when backpack is empty");
    }

    @Test
    void render_shouldContainNewLine_whenBackpackHasItems() {
        Backpack backpack = mock(Backpack.class);
        Item item = mock(Item.class);

        when(backpack.isEmpty()).thenReturn(false);
        when(backpack.getItems()).thenReturn(java.util.List.of(item));
        when(item.getName()).thenReturn("Item");

        String result = BackpackRenderer.render(backpack);

        assertTrue(result.contains(TextConstants.NEW_LINE), "Expected multiline output when backpack has items");
    }

}
