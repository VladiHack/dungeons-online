package bg.sofia.uni.fmi.mjt.dungeons.game.map;

import bg.sofia.uni.fmi.mjt.dungeons.game.view.PositionRenderer;

public record Position(int row, int col) {
    @Override
    public String toString() {
        return PositionRenderer.render(this);
    }
}
