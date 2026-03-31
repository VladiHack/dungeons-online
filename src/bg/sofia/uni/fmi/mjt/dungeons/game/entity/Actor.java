package bg.sofia.uni.fmi.mjt.dungeons.game.entity;

import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;

public interface Actor extends LivingEntity , Combatant {

    Position currentPosition();

    void setPosition(Position position);

    void accept(ActorVisitor visitor);
}
