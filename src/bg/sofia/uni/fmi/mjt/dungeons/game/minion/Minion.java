package bg.sofia.uni.fmi.mjt.dungeons.game.minion;

import bg.sofia.uni.fmi.mjt.dungeons.constants.progression.ExperienceConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.entity.Actor;
import bg.sofia.uni.fmi.mjt.dungeons.game.entity.ActorVisitor;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;
import bg.sofia.uni.fmi.mjt.dungeons.game.stats.Stats;
import bg.sofia.uni.fmi.mjt.dungeons.game.stats.StatsFactory;

public class Minion implements Actor {

    private final int level;
    private final Stats stats;
    private Position position;

    public Minion(int level) {
        this.level = level;
        this.stats = StatsFactory.createMinionStats(level);
    }

    public int getLevel() {
        return level;
    }

    @Override
    public Stats getStats() {
        return stats;
    }

    @Override
    public Position currentPosition() {
        return position;
    }

    @Override
    public void setPosition(Position position) {
        this.position = position;
    }

    public int getExperienceReward() {
        return level * ExperienceConstants.EXPERIENCE_PER_MINION_LEVEL;
    }

    @Override
    public void accept(ActorVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public int getTotalAttack() {
        return stats.attack().getCurrent();
    }
}
