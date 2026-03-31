package bg.sofia.uni.fmi.mjt.dungeons.game.player;

import bg.sofia.uni.fmi.mjt.dungeons.constants.player.PlayerProgressionConstants;

public class PlayerProgression {

    private int level = PlayerProgressionConstants.INITIAL_LEVEL;
    private int experience = PlayerProgressionConstants.INITIAL_EXPERIENCE;

    private final PlayerStats stats;

    public PlayerProgression(PlayerStats stats) {
        this.stats = stats;
    }

    public void gainExperience(int exp) {
        experience += exp;

        while (experience >= experienceForNextLevel()) {
            experience -= experienceForNextLevel();
            levelUp();
        }
    }

    private void levelUp() {
        level++;

        stats.raw().health().increaseMax(PlayerProgressionConstants.HEALTH_INCREASE_PER_LEVEL);
        stats.raw().mana().increaseMax(PlayerProgressionConstants.MANA_INCREASE_PER_LEVEL);
        stats.raw().attack().increaseMax(PlayerProgressionConstants.ATTACK_INCREASE_PER_LEVEL);
        stats.raw().defense().increaseMax(PlayerProgressionConstants.DEFENSE_INCREASE_PER_LEVEL);
    }

    public int experienceForNextLevel() {
        return level *  PlayerProgressionConstants.EXPERIENCE_PER_LEVEL_MULTIPLIER;
    }

    public int getLevel() {
        return level;
    }

    public int getExperience() {
        return experience;
    }

    public void resetExperience() {
        experience = PlayerProgressionConstants.INITIAL_EXPERIENCE;
    }
}
