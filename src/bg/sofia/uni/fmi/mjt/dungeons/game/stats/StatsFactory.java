package bg.sofia.uni.fmi.mjt.dungeons.game.stats;

import bg.sofia.uni.fmi.mjt.dungeons.constants.stats.StatsBalanceConstants;

public class StatsFactory {

    public static Stats createPlayerStats() {
        return new Stats(
                new StatAttribute(StatsBalanceConstants.PLAYER_BASE_HEALTH),
                new StatAttribute(StatsBalanceConstants.PLAYER_BASE_MANA),
                new StatAttribute(StatsBalanceConstants.PLAYER_BASE_ATTACK),
                new StatAttribute(StatsBalanceConstants.PLAYER_BASE_DEFENSE)
        );
    }

    public static Stats createMinionStats(int level) {
        return new Stats(
                new StatAttribute(
                        StatsBalanceConstants.MINION_BASE_HEALTH
                                + level * StatsBalanceConstants.MINION_HEALTH_PER_LEVEL
                ),

                StatAttribute.zeroAllowed(StatsBalanceConstants.MINION_BASE_MANA),

                new StatAttribute(
                        StatsBalanceConstants.MINION_BASE_ATTACK
                                + level * StatsBalanceConstants.MINION_ATTACK_PER_LEVEL
                ),

                new StatAttribute(
                        StatsBalanceConstants.MINION_BASE_DEFENSE
                                + level * StatsBalanceConstants.MINION_DEFENSE_PER_LEVEL
                )
        );
    }
}

