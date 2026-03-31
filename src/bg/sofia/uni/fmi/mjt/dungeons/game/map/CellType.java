package bg.sofia.uni.fmi.mjt.dungeons.game.map;

public enum CellType {
    EMPTY('.'),
    WALL('#'),
    TREASURE('T');

    private final char symbol;

    CellType(char symbol) {
        this.symbol = symbol;
    }

    public char render() {
        return symbol;
    }
}

