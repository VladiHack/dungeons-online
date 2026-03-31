package bg.sofia.uni.fmi.mjt.dungeons.game.minion;

import bg.sofia.uni.fmi.mjt.dungeons.constants.progression.ExperienceConstants;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MinionTest {

    @Test
    void getExperienceReward_shouldReturnCorrectValueBasedOnLevel() {
        Minion minion = new Minion(3);

        int experience = minion.getExperienceReward();

        assertEquals(
                3 * ExperienceConstants.EXPERIENCE_PER_MINION_LEVEL,
                experience,
                "Expected experience reward to be level multiplied by EXPERIENCE_PER_MINION_LEVEL"
        );
    }

    @Test
    void getTotalAttack_shouldReturnPositiveAttackValue() {
        Minion minion = new Minion(1);

        int attack = minion.getTotalAttack();

        assertTrue(
                attack > 0,
                "Expected minion total attack to be a positive value"
        );
    }
}
