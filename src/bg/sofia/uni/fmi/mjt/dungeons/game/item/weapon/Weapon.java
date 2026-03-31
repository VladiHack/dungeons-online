package bg.sofia.uni.fmi.mjt.dungeons.game.item.weapon;

import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;
import bg.sofia.uni.fmi.mjt.dungeons.game.view.WeaponRenderer;

public record Weapon(String name, int levelRequirement, int attackBonus) implements Item {
    @Override
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return WeaponRenderer.render(this);
    }
}
