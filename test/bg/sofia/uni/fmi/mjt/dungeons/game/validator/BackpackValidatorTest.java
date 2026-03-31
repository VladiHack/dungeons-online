package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

import bg.sofia.uni.fmi.mjt.dungeons.game.exception.BackpackValidationException;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

class BackpackValidatorTest {

    @Test
    void validateAddItem_shouldNotThrow_whenBackpackHasFreeSpace() {
        assertDoesNotThrow(
                () -> BackpackValidator.validateAddItem(2, 5),
                "Expected no exception when backpack has free space"
        );
    }

    @Test
    void validateAddItem_shouldThrowException_whenBackpackIsFull() {
        assertThrows(
                BackpackValidationException.class,
                () -> BackpackValidator.validateAddItem(5, 5),
                "Expected exception when backpack is full"
        );
    }

    @Test
    void validateContainsItem_shouldNotThrow_whenItemExistsInBackpack() {
        Item item = mock(Item.class);
        List<Item> items = List.of(item);

        assertDoesNotThrow(
                () -> BackpackValidator.validateContainsItem(items, item),
                "Expected no exception when item exists in backpack"
        );
    }

    @Test
    void validateContainsItem_shouldThrowException_whenItemDoesNotExistInBackpack() {
        Item item = mock(Item.class);
        List<Item> items = List.of();

        assertThrows(
                IllegalStateException.class,
                () -> BackpackValidator.validateContainsItem(items, item),
                "Expected exception when item is not found in backpack"
        );
    }

    @Test
    void validateCapacity_shouldNotThrow_whenCapacityIsPositive() {
        assertDoesNotThrow(
                () -> BackpackValidator.validateCapacity(1),
                "Expected no exception when capacity is positive"
        );
    }

    @Test
    void validateCapacity_shouldThrowException_whenCapacityIsZeroOrNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> BackpackValidator.validateCapacity(0),
                "Expected exception when capacity is zero"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> BackpackValidator.validateCapacity(-1),
                "Expected exception when capacity is negative"
        );
    }
}
