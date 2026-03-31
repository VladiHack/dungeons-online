package bg.sofia.uni.fmi.mjt.dungeons.game.generator;

import bg.sofia.uni.fmi.mjt.dungeons.game.item.potion.HealthPotion;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.potion.ManaPotion;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.potion.Potion;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.potion.PotionSize;

import java.util.Random;

public class PotionGenerator {

    private static final Random RANDOM = new Random();

    public Potion generateHealthPotion() {
        PotionSize size = randomSize();
        return new HealthPotion(size.amount());
    }

    public Potion generateManaPotion() {
        PotionSize size = randomSize();
        return new ManaPotion(size.amount());
    }

    private PotionSize randomSize() {
        PotionSize[] values = PotionSize.values();
        return values[RANDOM.nextInt(values.length)];
    }
}
