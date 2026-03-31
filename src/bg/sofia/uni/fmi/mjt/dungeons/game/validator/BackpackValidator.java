package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

import bg.sofia.uni.fmi.mjt.dungeons.game.exception.BackpackValidationException;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;

import java.util.List;

public final class BackpackValidator {

    private BackpackValidator() {
    }

    public static void validateAddItem(int size, int capacity) {
        if (size >= capacity) {
            throw new BackpackValidationException(BackpackValidationError.FULL.message());
        }
    }

    public static void validateContainsItem(List<Item> items, Item item) {
        if (!items.contains(item)) {
            throw new IllegalStateException(BackpackValidationError.ITEM_NOT_FOUND.message());
        }
    }

    public static void validateCapacity(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException(BackpackValidationError.INVALID_CAPACITY.message());
        }
    }

}
