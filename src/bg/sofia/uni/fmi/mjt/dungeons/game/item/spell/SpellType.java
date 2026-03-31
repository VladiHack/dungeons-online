package bg.sofia.uni.fmi.mjt.dungeons.game.item.spell;

public enum SpellType {
    FIRE("Fire Spell"),
    ICE("Ice Spell"),
    LIGHTNING("Lightning Spell"),
    POISON("Poison Spell");

    private final String displayName;

    SpellType(String displayName) {
        this.displayName = displayName;
    }

    public String displayName() {
        return displayName;
    }
}
