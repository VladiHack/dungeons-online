package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

import bg.sofia.uni.fmi.mjt.dungeons.game.map.CellType;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.GameMap;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.InvalidMoveException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BoundsValidatorTest {

    private BoundsValidator validator;
    private GameMap map;

    @BeforeEach
    void setUp() {
        validator = new BoundsValidator();
        map = new GameMap(new CellType[][]{
                { CellType.EMPTY, CellType.EMPTY },
                { CellType.EMPTY, CellType.EMPTY }
        });
    }

    @Test
    void validate_shouldNotThrow_whenPositionIsInsideMap() {
        Position pos = new Position(1, 1);

        assertDoesNotThrow(
                () -> validator.validate(map, pos),
                "Expected no exception when position is inside map bounds"
        );
    }

    @Test
    void validate_shouldThrowException_whenRowIsOutOfBounds() {
        Position pos = new Position(-1, 0);

        assertThrows(
                InvalidMoveException.class,
                () -> validator.validate(map, pos),
                "Expected exception when row is out of bounds"
        );
    }

    @Test
    void validate_shouldThrowException_whenColumnIsOutOfBounds() {
        Position pos = new Position(0, 2);

        assertThrows(
                InvalidMoveException.class,
                () -> validator.validate(map, pos),
                "Expected exception when column is out of bounds"
        );
    }
}
