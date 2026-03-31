package bg.sofia.uni.fmi.mjt.dungeons.game.map;

import bg.sofia.uni.fmi.mjt.dungeons.game.entity.Actor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class GameMapTest {

    @Test
    void placeActor_shouldAddActorAtGivenPosition_whenPositionIsEmpty() {
        CellType[][] cells = {
                {CellType.EMPTY}
        };
        GameMap map = new GameMap(cells);

        Actor actor = mock(Actor.class);
        Position position = new Position(0, 0);

        map.placeActor(actor, position);

        assertTrue(
                map.getActorsAt(position).contains(actor),
                "Expected actor to be placed at the given position"
        );
    }

    @Test
    void moveActor_shouldMoveActorToNewPosition_whenActorIsPlacedOnMap() {
        CellType[][] cells = {
                {CellType.EMPTY, CellType.EMPTY}
        };
        GameMap map = new GameMap(cells);

        Actor actor = mock(Actor.class);
        Position oldPosition = new Position(0, 0);
        Position newPosition = new Position(0, 1);

        when(actor.currentPosition()).thenReturn(oldPosition);

        map.placeActor(actor, oldPosition);
        map.moveActor(actor, newPosition);

        assertTrue(
                map.getActorsAt(newPosition).contains(actor),
                "Expected actor to be moved to the new position"
        );
    }

    @Test
    void removeActor_shouldRemoveActorFromMap_whenActorExists() {
        CellType[][] cells = {
                {CellType.EMPTY}
        };
        GameMap map = new GameMap(cells);

        Actor actor = mock(Actor.class);
        Position position = new Position(0, 0);

        when(actor.currentPosition()).thenReturn(position);

        map.placeActor(actor, position);
        map.removeActor(actor);

        assertTrue(
                map.getActorsAt(position).isEmpty(),
                "Expected no actors at position after removeActor is called"
        );
    }

    @Test
    void tryLockPositionForCombat_shouldReturnTrue_whenPositionIsNotLocked() {
        CellType[][] cells = {
                {CellType.EMPTY}
        };
        GameMap map = new GameMap(cells);

        Position position = new Position(0, 0);

        boolean result = map.tryLockPositionForCombat(position);

        assertTrue(
                result,
                "Expected tryLockPositionForCombat to return true when position is not locked"
        );
    }

    @Test
    void tryLockPositionForCombat_shouldReturnFalse_whenPositionIsAlreadyLocked() {
        CellType[][] cells = {
                {CellType.EMPTY}
        };
        GameMap map = new GameMap(cells);

        Position position = new Position(0, 0);
        map.tryLockPositionForCombat(position);

        boolean result = map.tryLockPositionForCombat(position);

        assertFalse(
                result,
                "Expected tryLockPositionForCombat to return false when position is already locked"
        );
    }

    @Test
    void unlockPositionFromCombat_shouldUnlockPreviouslyLockedPosition() {
        CellType[][] cells = {
                {CellType.EMPTY}
        };
        GameMap map = new GameMap(cells);

        Position position = new Position(0, 0);
        map.tryLockPositionForCombat(position);

        map.unlockPositionFromCombat(position);

        assertFalse(
                map.isPositionLockedForCombat(position),
                "Expected position to be unlocked after unlockPositionFromCombat is called"
        );
    }


}