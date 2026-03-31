package bg.sofia.uni.fmi.mjt.dungeons.game.state;

import bg.sofia.uni.fmi.mjt.dungeons.constants.CombatMessages;
import bg.sofia.uni.fmi.mjt.dungeons.constants.ErrorMessages;
import bg.sofia.uni.fmi.mjt.dungeons.constants.validation.ValidationMessageTemplates;
import bg.sofia.uni.fmi.mjt.dungeons.constants.validation.ValidationSubjects;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.CombatStateException;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.PlayerAlreadyAliveException;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.PlayerAlreadyExistsException;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.PlayerInteractionException;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.PlayerNotInGameException;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.GameMap;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;
import bg.sofia.uni.fmi.mjt.dungeons.game.validator.ArgumentValidator;

import java.util.Map;

final class InMemoryGameStateGuards {

    private InMemoryGameStateGuards() {
    }

    static Player requirePlayerExists(Map<Integer, Player> players, Player player) {
        ArgumentValidator.requireNonNull(player,
                ValidationSubjects.PLAYER + ValidationMessageTemplates.MUST_NOT_BE_NULL);

        if (!players.containsKey(player.getId())) {
            throw new PlayerNotInGameException(ErrorMessages.PLAYER_NOT_IN_GAME);
        }

        return player;
    }

    static Player requireTargetPlayerExists(Map<Integer, Player> players, int targetPlayerId) {
        Player target = players.get(targetPlayerId);
        if (target == null) {
            throw new PlayerNotInGameException(ErrorMessages.PLAYER_NOT_IN_GAME);
        }
        return target;
    }

    static void requirePlayerNotExists(Map<Integer, Player> players, Player player) {
        ArgumentValidator.requireNonNull(player,
                ValidationSubjects.PLAYER + ValidationMessageTemplates.MUST_NOT_BE_NULL);

        if (players.containsKey(player.getId())) {
            throw new PlayerAlreadyExistsException(ErrorMessages.PLAYER_ALREADY_EXISTS);
        }
    }

    static void requireSamePosition(Player p1, Player p2) {
        if (!p1.isAtSamePosition(p2)) {
            throw new PlayerInteractionException(ErrorMessages.NOT_SAME_POSITION);
        }
    }

    static void requireNotInCombat(Player player) {
        if (player.isInCombat()) {
            throw new CombatStateException(ErrorMessages.ALREADY_IN_COMBAT);
        }
    }

    static void requirePositionNotLockedForCombat(GameMap map, Position position) {
        ArgumentValidator.requireNonNull(map,
                ValidationSubjects.MAP + ValidationMessageTemplates.MUST_NOT_BE_NULL);
        ArgumentValidator.requireNonNull(position,
                ValidationSubjects.POSITION + ValidationMessageTemplates.MUST_NOT_BE_NULL);

        if (map.isPositionLockedForCombat(position)) {
            throw new CombatStateException(
                    ErrorMessages.COMBAT_ALREADY_IN_PROGRESS + position
            );
        }
    }

    static void requirePlayerIsDead(Player player) {
        ArgumentValidator.requireNonNull(player,
                ValidationSubjects.PLAYER + ValidationMessageTemplates.MUST_NOT_BE_NULL);

        if (player.isAlive()) {
            throw new PlayerAlreadyAliveException(ErrorMessages.PLAYER_ALREADY_ALIVE);
        }
    }

    static void requirePlayerIsAlive(Player player) {
        ArgumentValidator.requireNonNull(player,
                ValidationSubjects.PLAYER + ValidationMessageTemplates.MUST_NOT_BE_NULL);

        if (!player.isAlive()) {
            throw new PlayerAlreadyAliveException(ErrorMessages.PLAYER_NOT_ALIVE);
        }
    }

}

