package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArgumentValidatorTest {

    @Test
    void requireNonNull_shouldReturnObject_whenObjectIsNotNull() {
        String obj = "test";

        String result = ArgumentValidator.requireNonNull(obj, "error");

        assertEquals(
                obj,
                result,
                "Expected object to be returned when not null"
        );
    }

    @Test
    void requireNonNull_shouldThrowException_whenObjectIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ArgumentValidator.requireNonNull(null, "error"),
                "Expected exception when object is null"
        );
    }

    @Test
    void requirePositive_shouldReturnValue_whenValueIsPositive() {
        int result = ArgumentValidator.requirePositive(5, "error");

        assertEquals(
                5,
                result,
                "Expected positive value to be returned"
        );
    }

    @Test
    void requirePositive_shouldThrowException_whenValueIsZeroOrNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ArgumentValidator.requirePositive(0, "error"),
                "Expected exception when value is zero"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> ArgumentValidator.requirePositive(-1, "error"),
                "Expected exception when value is negative"
        );
    }

    @Test
    void requireNonNegative_shouldReturnValue_whenValueIsZeroOrPositive() {
        int result = ArgumentValidator.requireNonNegative(0, "error");

        assertEquals(
                0,
                result,
                "Expected zero value to be allowed"
        );
    }

    @Test
    void requireNonNegative_shouldThrowException_whenValueIsNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ArgumentValidator.requireNonNegative(-1, "error"),
                "Expected exception when value is negative"
        );
    }
}
