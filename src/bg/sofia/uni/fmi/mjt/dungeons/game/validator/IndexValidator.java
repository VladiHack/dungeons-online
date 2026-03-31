package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

import bg.sofia.uni.fmi.mjt.dungeons.game.exception.InvalidItemIndexException;

public final class IndexValidator {

    private IndexValidator() {
    }

    public static void validate1BasedIndex(int index, int size) {
        if (index < 1 || index > size) {
            throw new InvalidItemIndexException(IndexValidationError.INVALID_1_BASED_INDEX.message() + ": " + index);
        }
    }
}