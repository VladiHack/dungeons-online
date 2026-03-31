package bg.sofia.uni.fmi.mjt.dungeons.game.generator;

import bg.sofia.uni.fmi.mjt.dungeons.game.map.GameMap;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;
import bg.sofia.uni.fmi.mjt.dungeons.game.validator.MoveValidator;

import java.util.List;
import java.util.Random;

public class RandomPositionGenerator {

    private static final Random RANDOM = new Random();

    private final List<MoveValidator> validators;

    public RandomPositionGenerator(List<MoveValidator> validators) {
        this.validators = validators;
    }

    public Position generate(GameMap map) {
        while (true) {
            Position pos = new Position(
                    RANDOM.nextInt(map.rows()),
                    RANDOM.nextInt(map.cols())
            );

            try {
                for (MoveValidator v : validators) {
                    v.validate(map, pos);
                }
                return pos;
            } catch (RuntimeException ignored) {
                // position failed validation, so we continue the cycle
            }
        }
    }
}
