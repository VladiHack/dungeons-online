package bg.sofia.uni.fmi.mjt.dungeons.game.view;

import bg.sofia.uni.fmi.mjt.dungeons.constants.TextConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.entity.Actor;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

class ActorRendererTest {

    @Test
    void renderActorsInCell_shouldReturnSingleLine_whenOnlyViewerIsPresent() {
        Player viewer = mock(Player.class);
        Set<Actor> actors = Set.of(viewer);

        String result = ActorRenderer.renderActorsInCell(actors, viewer);

        assertFalse(result.contains(TextConstants.NEW_LINE), "Expected single-line output when only viewer is present");
    }

    @Test
    void renderActorsInCell_shouldContainNewLine_whenOtherActorsArePresent() {
        Player viewer = mock(Player.class);
        Actor other = mock(Actor.class);

        Set<Actor> actors = Set.of(viewer, other);

        String result = ActorRenderer.renderActorsInCell(actors, viewer);

        assertTrue(result.contains(TextConstants.NEW_LINE), "Expected multiline output when other actors are present");
    }

    @Test
    void renderActors_shouldReturnNonBlankString_whenActorsArePresent() {
        Actor actor = new Player(1);

        String result = ActorRenderer.renderActors(Set.of(actor));

        assertFalse(
                result.isBlank(),
                "Expected rendered actors output to be non-blank"
        );
    }


    @Test
    void renderSymbol_shouldReturnDefinedCharacter_whenActorIsValid() {
        Actor actor = mock(Actor.class);

        char result = ActorRenderer.renderSymbol(actor);

        assertTrue(Character.isDefined(result), "Expected renderSymbol to return a defined character");
    }
}
