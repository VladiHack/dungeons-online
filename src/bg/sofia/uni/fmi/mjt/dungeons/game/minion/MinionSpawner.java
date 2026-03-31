package bg.sofia.uni.fmi.mjt.dungeons.game.minion;

import bg.sofia.uni.fmi.mjt.dungeons.constants.minion.MinionSpawnConstants;

import java.util.Random;

public class MinionSpawner {

    private static final Random RANDOM = new Random();

    public Minion spawn() {
        int level = MinionSpawnConstants.MIN_INITIAL_LEVEL + RANDOM.nextInt(MinionSpawnConstants.INITIAL_LEVEL_RANGE);
        return new Minion(level);
    }

    public Minion spawnStrongerThan(Minion deadMinion) {
        int baseLevel = deadMinion.getLevel();
        int newLevel = baseLevel
                + MinionSpawnConstants.LEVEL_INCREASE_BASE
                + RANDOM.nextInt(MinionSpawnConstants.STRONGER_LEVEL_RANGE);
        return new Minion(newLevel);
    }
}
