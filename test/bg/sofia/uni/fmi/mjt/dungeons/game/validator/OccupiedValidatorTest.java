package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

import bg.sofia.uni.fmi.mjt.dungeons.game.map.CellType;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.GameMap;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;
import bg.sofia.uni.fmi.mjt.dungeons.game.entity.Actor;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.InvalidMoveException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

class OccupiedValidatorTest {

    private GameMap map;
    private OccupiedValidator validator;

    @BeforeEach
    void setUp() {
        map = new GameMap(new CellType[][]{
                { CellType.EMPTY }
        });
        validator = new OccupiedValidator();
    }

    @Test
    void validate_shouldNotThrow_whenCellIsEmpty() {
        Position pos = new Position(0, 0);

        assertDoesNotThrow(
                () -> validator.validate(map, pos),
                "Expected no exception when cell is empty"
        );
    }

    @Test
    void validate_shouldThrowException_whenCellIsOccupied() {
        Position pos = new Position(0, 0);
        Actor actor = mock(Actor.class);

        map.placeActor(actor, pos);

        assertThrows(
                InvalidMoveException.class,
                () -> validator.validate(map, pos),
                "Expected exception when cell is occupied"
        );
    }
}
