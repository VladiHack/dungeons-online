package bg.sofia.uni.fmi.mjt.dungeons.game.entity;

import bg.sofia.uni.fmi.mjt.dungeons.game.stats.Stats;

public interface LivingEntity {

    Stats getStats();

    default boolean isDead() {
        return getStats().health().isEmpty();
    }

    default boolean isAlive() {
        return !isDead();
    }

    default void takeDamage(int damage) {
        getStats().health().decrease(damage);
    }
}

