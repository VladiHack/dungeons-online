package bg.sofia.uni.fmi.mjt.dungeons.game.item.potion;

public enum PotionType {

    HEALTH("Health Potion"),
    MANA("Mana Potion");

    private final String displayName;

    PotionType(String displayName) {
        this.displayName = displayName;
    }

    public String displayName() {
        return displayName;
    }
}
