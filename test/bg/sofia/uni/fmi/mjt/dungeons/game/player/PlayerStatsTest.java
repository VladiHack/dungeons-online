package bg.sofia.uni.fmi.mjt.dungeons.game.player;

import bg.sofia.uni.fmi.mjt.dungeons.game.stats.Stats;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


class PlayerStatsTest {

    @Test
    void raw_shouldReturnStats_whenCalled() {
        PlayerStats playerStats = new PlayerStats();

        Stats result = playerStats.raw();

        assertNotNull(result, "Expected raw() to return non-null Stats");
    }

    @Test
    void restore_shouldRestoreHealthToMax_whenHealthIsReduced() {
        PlayerStats playerStats = new PlayerStats();
        Stats stats = playerStats.raw();

        stats.health().decrease(stats.health().getMax());

        playerStats.restore();

        assertEquals(
                stats.health().getMax(),
                stats.health().getCurrent(),
                "Expected health to be restored to max"
        );
    }

    @Test
    void restore_shouldRestoreManaToMax_whenManaIsReduced() {
        PlayerStats playerStats = new PlayerStats();
        Stats stats = playerStats.raw();

        stats.mana().decrease(stats.mana().getMax());

        playerStats.restore();

        assertEquals(
                stats.mana().getMax(),
                stats.mana().getCurrent(),
                "Expected mana to be restored to max"
        );
    }

    @Test
    void baseAttack_shouldReturnCurrentAttack_whenCalled() {
        PlayerStats playerStats = new PlayerStats();
        Stats stats = playerStats.raw();

        int expectedAttack = stats.attack().getCurrent();

        int result = playerStats.baseAttack();

        assertEquals(
                expectedAttack,
                result,
                "Expected baseAttack() to return current attack"
        );
    }
}