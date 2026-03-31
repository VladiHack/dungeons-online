package bg.sofia.uni.fmi.mjt.dungeons.command;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CommandParserTest {

    @Test
    void parseInt_shouldReturnParsedInteger_whenValueIsValidNumber() {
        int result = CommandParser.parseInt("42", "error");

        assertEquals(
                42,
                result,
                "Expected parsed integer when value is a valid number"
        );
    }

    @Test
    void parseInt_shouldThrowIllegalArgumentException_whenValueIsNotNumber() {
        org.junit.jupiter.api.Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> CommandParser.parseInt("notANumber", "error"),
                "Expected IllegalArgumentException when value is not a number"
        );
    }

}
