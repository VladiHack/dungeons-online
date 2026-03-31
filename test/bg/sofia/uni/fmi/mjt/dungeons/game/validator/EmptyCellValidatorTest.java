package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

import bg.sofia.uni.fmi.mjt.dungeons.game.exception.InvalidMoveException;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.CellType;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.GameMap;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmptyCellValidatorTest {

    private GameMap map;
    private EmptyCellValidator validator;

    @BeforeEach
    void setUp() {
        validator = new EmptyCellValidator();
    }

    @Test
    void validate_shouldNotThrow_whenCellIsEmpty() {
        map = new GameMap(new CellType[][]{
                { CellType.EMPTY }
        });

        Position pos = new Position(0, 0);

        assertDoesNotThrow(
                () -> validator.validate(map, pos),
                "Expected no exception when cell is empty"
        );
    }

    @Test
    void validate_shouldThrowException_whenCellIsNotEmpty() {
        map = new GameMap(new CellType[][]{
                { CellType.TREASURE }
        });

        Position pos = new Position(0, 0);

        assertThrows(
                InvalidMoveException.class,
                () -> validator.validate(map, pos),
                "Expected exception when cell is not empty"
        );
    }
}
