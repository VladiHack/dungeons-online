package bg.sofia.uni.fmi.mjt.dungeons.command;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CommandCreatorTest {

    @Test
    void newCommand_shouldCreateCommandWithoutArgs_whenOnlyCommandIsProvided() {
        Command command = CommandCreator.newCommand("look");

        assertEquals(
                "look",
                command.command(),
                "Expected command name to be parsed correctly"
        );

        assertEquals(
                0,
                command.arguments().length,
                "Expected no arguments when only command is provided"
        );
    }

    @Test
    void newCommand_shouldSplitArgumentsCorrectly_whenMultipleArgumentsAreProvided() {
        Command command = CommandCreator.newCommand("move north fast");

        assertEquals(
                "move",
                command.command(),
                "Expected command name to be parsed correctly"
        );

        assertArrayEquals(
                new String[]{"north", "fast"},
                command.arguments(),
                "Expected arguments to be split by spaces"
        );
    }

    @Test
    void newCommand_shouldTreatQuotedTextAsSingleArgument_whenQuotesAreUsed() {
        Command command = CommandCreator.newCommand("say \"hello world\"");

        assertEquals(
                "say",
                command.command(),
                "Expected command name to be parsed correctly"
        );

        assertArrayEquals(
                new String[]{"hello world"},
                command.arguments(),
                "Expected quoted text to be treated as a single argument"
        );
    }

    @Test
    void newCommand_shouldHandleMixedQuotedAndUnquotedArguments() {
        Command command = CommandCreator.newCommand("trade \"magic sword\" 2");

        assertEquals(
                "trade",
                command.command(),
                "Expected command name to be parsed correctly"
        );

        assertArrayEquals(
                new String[]{"magic sword", "2"},
                command.arguments(),
                "Expected mixed quoted and unquoted arguments to be parsed correctly"
        );
    }

    @Test
    void newCommand_shouldRemoveQuotesFromArguments_whenQuotesArePresent() {
        Command command = CommandCreator.newCommand("say \"quoted text\"");

        assertArrayEquals(
                new String[]{"quoted text"},
                command.arguments(),
                "Expected quotes to be removed from argument value"
        );
    }
}
