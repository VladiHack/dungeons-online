package bg.sofia.uni.fmi.mjt.dungeons.game.player;

import bg.sofia.uni.fmi.mjt.dungeons.game.stats.Stats;
import bg.sofia.uni.fmi.mjt.dungeons.game.stats.StatsFactory;

public class PlayerStats {

    private final Stats stats = StatsFactory.createPlayerStats();

    public Stats raw() {
        return stats;
    }

    public void restore() {
        stats.health().restoreToMax();
        stats.mana().restoreToMax();
    }

    public int baseAttack() {
        return stats.attack().getCurrent();
    }
}
