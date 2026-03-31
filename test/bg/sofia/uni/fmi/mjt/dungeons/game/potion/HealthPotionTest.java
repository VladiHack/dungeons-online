package bg.sofia.uni.fmi.mjt.dungeons.game.potion;

import bg.sofia.uni.fmi.mjt.dungeons.game.item.potion.HealthPotion;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;
import bg.sofia.uni.fmi.mjt.dungeons.game.stats.StatAttribute;
import bg.sofia.uni.fmi.mjt.dungeons.game.stats.Stats;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class HealthPotionTest {

    @Test
    void applyTo_shouldIncreasePlayerHealth_whenPotionIsUsed() {
        Player player = new Player(1);

        player.getStats().health().decrease(10);

        int initialHealth = player.getStats().health().getCurrent();

        HealthPotion potion = new HealthPotion(10);
        potion.applyTo(player);

        assertEquals(
                initialHealth + 10,
                player.getStats().health().getCurrent(),
                "Expected health potion to increase player's health"
        );
    }

}