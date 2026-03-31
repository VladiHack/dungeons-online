package bg.sofia.uni.fmi.mjt.dungeons.game.item.potion;

import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;

public abstract class Potion implements Item {

    private final String name;
    private final int amount;

    protected Potion(String name, int amount) {
        this.name = name;
        this.amount = amount;
    }

    @Override
    public String getName() {
        return name;
    }

    public abstract void applyTo(Player player);

    protected int getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Potion potion = (Potion) o;
        return name.equals(potion.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

}