package bg.sofia.uni.fmi.mjt.dungeons.game.validator;

import bg.sofia.uni.fmi.mjt.dungeons.game.map.GameMap;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;

public interface MoveValidator {
    void validate(GameMap map, Position pos);
}
