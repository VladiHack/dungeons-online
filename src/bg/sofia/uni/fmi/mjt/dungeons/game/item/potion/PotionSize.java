package bg.sofia.uni.fmi.mjt.dungeons.game.item.potion;

public enum PotionSize {
    SMALL(20),
    MEDIUM(40),
    LARGE(70),
    EXTRA_LARGE(120);

    private final int amount;

    PotionSize(int amount) {
        this.amount = amount;
    }

    public int amount() {
        return amount;
    }
}
