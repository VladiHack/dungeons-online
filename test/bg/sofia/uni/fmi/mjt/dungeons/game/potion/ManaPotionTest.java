package bg.sofia.uni.fmi.mjt.dungeons.game.potion;

import bg.sofia.uni.fmi.mjt.dungeons.game.item.potion.ManaPotion;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ManaPotionTest {

    @Test
    void applyTo_shouldIncreasePlayerMana_whenPotionIsUsed() {
        Player player = new Player(1);

        player.getStats().mana().decrease(10);

        int initialMana = player.getStats().mana().getCurrent();

        ManaPotion potion = new ManaPotion(10);
        potion.applyTo(player);

        assertEquals(
                initialMana + 10,
                player.getStats().mana().getCurrent(),
                "Expected mana potion to increase player's mana"
        );
    }
}
