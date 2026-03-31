package bg.sofia.uni.fmi.mjt.dungeons.game.item.spell;

import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;

public record Spell(String name, int levelRequirement, int manaCost, int damage) implements Item {
    @Override
    public String getName() {
        return name;
    }
}
