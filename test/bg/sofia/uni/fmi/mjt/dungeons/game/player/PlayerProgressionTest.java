package bg.sofia.uni.fmi.mjt.dungeons.game.player;

import bg.sofia.uni.fmi.mjt.dungeons.constants.player.PlayerProgressionConstants;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PlayerProgressionTest {

    private PlayerProgression progression;

    @BeforeEach
    void setUp() {
        progression = new PlayerProgression(new PlayerStats());
    }

    @Test
    void gainExperience_shouldNotLevelUp_whenExperienceIsInsufficient() {
        progression.gainExperience(
                PlayerProgressionConstants.EXPERIENCE_PER_LEVEL_MULTIPLIER - 1
        );

        assertEquals(
                PlayerProgressionConstants.INITIAL_LEVEL,
                progression.getLevel(),
                "Expected level to remain unchanged when experience is insufficient"
        );
    }

    @Test
    void gainExperience_shouldLevelUpOnce_whenExperienceReachesThreshold() {
        progression.gainExperience(
                PlayerProgressionConstants.EXPERIENCE_PER_LEVEL_MULTIPLIER
        );

        assertEquals(
                PlayerProgressionConstants.INITIAL_LEVEL + 1,
                progression.getLevel(),
                "Expected level to increase by one when enough experience is gained"
        );
    }

    @Test
    void gainExperience_shouldLevelUpMultipleTimes_whenExperienceIsEnough() {
        progression.gainExperience(
                PlayerProgressionConstants.EXPERIENCE_PER_LEVEL_MULTIPLIER * 3
        );

        assertEquals(
                PlayerProgressionConstants.INITIAL_LEVEL + 2,
                progression.getLevel(),
                "Expected level to increase multiple times when enough experience is gained"
        );
    }

    @Test
    void experienceForNextLevel_shouldReturnCorrectValue_whenCalled() {
        int expected = PlayerProgressionConstants.INITIAL_LEVEL
                        * PlayerProgressionConstants.EXPERIENCE_PER_LEVEL_MULTIPLIER;

        assertEquals(
                expected,
                progression.experienceForNextLevel(),
                "Expected experience for next level to match formula"
        );
    }

    @Test
    void resetExperience_shouldResetExperienceToInitialValue_whenCalled() {
        progression.gainExperience(100);
        progression.resetExperience();

        assertEquals(
                PlayerProgressionConstants.INITIAL_EXPERIENCE,
                progression.getExperience(),
                "Expected experience to be reset to initial value"
        );
    }
}
