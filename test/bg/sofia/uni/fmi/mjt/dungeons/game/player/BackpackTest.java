package bg.sofia.uni.fmi.mjt.dungeons.game.player;

import bg.sofia.uni.fmi.mjt.dungeons.game.exception.BackpackValidationException;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.InvalidItemIndexException;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

class BackpackTest {
    @Test
    void addItem_shouldAddItem_whenItemIsValid() {
        Backpack backpack = new Backpack(2);
        Item item = mock(Item.class);

        backpack.addItem(item);

        assertEquals(
                1,
                backpack.getItems().size(),
                "Expected item to be added to backpack"
        );
    }

    @Test
    void addItem_shouldThrowException_whenItemIsNull() {
        Backpack backpack = new Backpack(2);

        assertThrows(
                IllegalArgumentException.class,
                () -> backpack.addItem(null),
                "Expected exception when adding null item"
        );
    }

    @Test
    void addItem_shouldThrowException_whenBackpackIsFull() {
        Backpack backpack = new Backpack(1);
        backpack.addItem(mock(Item.class));

        assertThrows(
                BackpackValidationException.class,
                () -> backpack.addItem(mock(Item.class)),
                "Expected exception when adding item to full backpack"
        );
    }

    @Test
    void removeItem_shouldRemoveItem_whenItemExists() {
        Backpack backpack = new Backpack(2);
        Item item = mock(Item.class);
        backpack.addItem(item);

        backpack.removeItem(item);

        assertTrue(
                backpack.getItems().isEmpty(),
                "Expected item to be removed from backpack"
        );
    }

    @Test
    void removeItem_shouldThrowException_whenItemDoesNotExist() {
        Backpack backpack = new Backpack(2);

        assertThrows(
                IllegalStateException.class,
                () -> backpack.removeItem(mock(Item.class)),
                "Expected exception when removing missing item"
        );
    }

    @Test
    void dropRandomItem_shouldReturnEmptyOptional_whenBackpackIsEmpty() {
        Backpack backpack = new Backpack(2);

        Optional<Item> result = backpack.dropRandomItem();

        assertTrue(
                result.isEmpty(),
                "Expected empty Optional when backpack is empty"
        );
    }

    @Test
    void dropRandomItem_shouldReturnItem_whenBackpackIsNotEmpty() {
        Backpack backpack = new Backpack(2);
        backpack.addItem(mock(Item.class));

        Optional<Item> result = backpack.dropRandomItem();

        assertTrue(
                result.isPresent(),
                "Expected Optional with item when backpack is not empty"
        );
    }

    @Test
    void getItemAt_shouldReturnItem_whenIndexIsValid() {
        Backpack backpack = new Backpack(2);
        Item item = mock(Item.class);
        backpack.addItem(item);

        Item result = backpack.getItemAt(1);

        assertEquals(
                item,
                result,
                "Expected correct item to be returned for valid index"
        );
    }

    @Test
    void getItemAt_shouldThrowException_whenIndexIsInvalid() {
        Backpack backpack = new Backpack(2);

        assertThrows(
                InvalidItemIndexException.class,
                () -> backpack.getItemAt(1),
                "Expected exception when index is invalid"
        );
    }

    @Test
    void removeItemAt_shouldReturnAndRemoveItem_whenIndexIsValid() {
        Backpack backpack = new Backpack(2);
        Item item = mock(Item.class);
        backpack.addItem(item);

        Item removed = backpack.removeItemAt(1);

        assertEquals(
                item,
                removed,
                "Expected removed item to be returned"
        );
    }
}
