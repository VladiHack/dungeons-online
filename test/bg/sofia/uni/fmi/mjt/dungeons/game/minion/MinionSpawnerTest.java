package bg.sofia.uni.fmi.mjt.dungeons.game.minion;

import bg.sofia.uni.fmi.mjt.dungeons.constants.minion.MinionSpawnConstants;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MinionSpawnerTest {

    @Test
    void spawn_shouldCreateMinionWithLevelInExpectedRange_whenCalled() {
        MinionSpawner spawner = new MinionSpawner();

        Minion minion = spawner.spawn();

        int level = minion.getLevel();

        assertTrue(
                level >= MinionSpawnConstants.MIN_INITIAL_LEVEL
                        && level < MinionSpawnConstants.MIN_INITIAL_LEVEL
                        + MinionSpawnConstants.INITIAL_LEVEL_RANGE,
                "Expected spawned minion level to be within initial level range"
        );
    }

    @Test
    void spawnStrongerThan_shouldCreateMinionWithHigherLevel_whenDeadMinionIsGiven() {
        MinionSpawner spawner = new MinionSpawner();
        Minion deadMinion = new Minion(5);

        Minion strongerMinion = spawner.spawnStrongerThan(deadMinion);

        assertTrue(
                strongerMinion.getLevel() > deadMinion.getLevel(),
                "Expected stronger minion to have higher level than dead minion"
        );
    }

    @Test
    void spawnStrongerThan_shouldIncreaseLevelByAtLeastBaseIncrease_whenCalled() {
        MinionSpawner spawner = new MinionSpawner();
        Minion deadMinion = new Minion(10);

        Minion strongerMinion = spawner.spawnStrongerThan(deadMinion);

        assertTrue(
                strongerMinion.getLevel()
                        >= deadMinion.getLevel() + MinionSpawnConstants.LEVEL_INCREASE_BASE,
                "Expected stronger minion level to be increased by at least base increase"
        );
    }
}
