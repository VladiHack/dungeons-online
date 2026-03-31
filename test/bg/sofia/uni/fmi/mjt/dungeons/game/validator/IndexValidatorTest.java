package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

import bg.sofia.uni.fmi.mjt.dungeons.game.exception.InvalidItemIndexException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class IndexValidatorTest {

    @Test
    void validate1BasedIndex_shouldNotThrow_whenIndexIsOne() {
        assertDoesNotThrow(
                () -> IndexValidator.validate1BasedIndex(1, 5),
                "Expected no exception when index is 1"
        );
    }

    @Test
    void validate1BasedIndex_shouldNotThrow_whenIndexEqualsSize() {
        assertDoesNotThrow(
                () -> IndexValidator.validate1BasedIndex(5, 5),
                "Expected no exception when index equals size"
        );
    }

    @Test
    void validate1BasedIndex_shouldThrowException_whenIndexIsLessThanOne() {
        assertThrows(
                InvalidItemIndexException.class,
                () -> IndexValidator.validate1BasedIndex(0, 5),
                "Expected exception when index is less than 1"
        );
    }

    @Test
    void validate1BasedIndex_shouldThrowException_whenIndexIsGreaterThanSize() {
        assertThrows(
                InvalidItemIndexException.class,
                () -> IndexValidator.validate1BasedIndex(6, 5),
                "Expected exception when index is greater than size"
        );
    }
}
