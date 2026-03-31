package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

import bg.sofia.uni.fmi.mjt.dungeons.game.map.CellType;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.GameMap;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.InvalidMoveException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WallValidatorTest {

    private GameMap map;
    private WallValidator validator;

    @BeforeEach
    void setUp() {
        map = new GameMap(new CellType[][]{
                { CellType.WALL, CellType.EMPTY }
        });
        validator = new WallValidator();
    }

    @Test
    void validate_shouldThrowException_whenPositionIsWall() {
        Position wallPos = new Position(0, 0);

        assertThrows(
                InvalidMoveException.class,
                () -> validator.validate(map, wallPos),
                "Expected exception when moving into wall"
        );
    }

    @Test
    void validate_shouldNotThrow_whenPositionIsNotWall() {
        Position emptyPos = new Position(0, 1);

        assertDoesNotThrow(
                () -> validator.validate(map, emptyPos),
                "Expected no exception when position is not a wall"
        );
    }
}
