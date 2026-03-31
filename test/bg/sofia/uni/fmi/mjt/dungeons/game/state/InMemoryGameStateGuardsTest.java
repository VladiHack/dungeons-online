package bg.sofia.uni.fmi.mjt.dungeons.game.state;

import bg.sofia.uni.fmi.mjt.dungeons.game.exception.CombatStateException;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.PlayerAlreadyAliveException;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.PlayerAlreadyExistsException;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.PlayerInteractionException;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.PlayerNotInGameException;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.GameMap;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class InMemoryGameStateGuardsTest {

    @Test
    void requirePlayerExists_shouldReturnPlayer_whenPlayerIsInMap() {
        Player player = mock(Player.class);
        when(player.getId()).thenReturn(1);

        Map<Integer, Player> players = new HashMap<>();
        players.put(1, player);

        Player result = InMemoryGameStateGuards.requirePlayerExists(players, player);

        assertEquals(player, result, "Expected existing player to be returned");
    }

    @Test
    void requirePlayerExists_shouldThrowException_whenPlayerIsNotInMap() {
        Player player = mock(Player.class);
        when(player.getId()).thenReturn(1);

        Map<Integer, Player> players = new HashMap<>();

        assertThrows(
                PlayerNotInGameException.class,
                () -> InMemoryGameStateGuards.requirePlayerExists(players, player),
                "Expected exception when player is not in game"
        );
    }

    @Test
    void requireTargetPlayerExists_shouldReturnPlayer_whenTargetExists() {
        Player player = mock(Player.class);

        Map<Integer, Player> players = new HashMap<>();
        players.put(5, player);

        Player result = InMemoryGameStateGuards.requireTargetPlayerExists(players, 5);

        assertEquals(player, result, "Expected target player to be returned");
    }

    @Test
    void requireTargetPlayerExists_shouldThrowException_whenTargetDoesNotExist() {
        Map<Integer, Player> players = new HashMap<>();

        assertThrows(
                PlayerNotInGameException.class,
                () -> InMemoryGameStateGuards.requireTargetPlayerExists(players, 10),
                "Expected exception when target player does not exist"
        );
    }

    @Test
    void requirePlayerNotExists_shouldThrowException_whenPlayerAlreadyExists() {
        Player player = mock(Player.class);
        when(player.getId()).thenReturn(1);

        Map<Integer, Player> players = new HashMap<>();
        players.put(1, player);

        assertThrows(
                PlayerAlreadyExistsException.class,
                () -> InMemoryGameStateGuards.requirePlayerNotExists(players, player),
                "Expected exception when player already exists"
        );
    }

    @Test
    void requireSamePosition_shouldThrowException_whenPlayersAreNotAtSamePosition() {
        Player p1 = mock(Player.class);
        Player p2 = mock(Player.class);

        when(p1.isAtSamePosition(p2)).thenReturn(false);

        assertThrows(
                PlayerInteractionException.class,
                () -> InMemoryGameStateGuards.requireSamePosition(p1, p2),
                "Expected exception when players are not at same position"
        );
    }

    @Test
    void requireNotInCombat_shouldThrowException_whenPlayerIsInCombat() {
        Player player = mock(Player.class);
        when(player.isInCombat()).thenReturn(true);

        assertThrows(
                CombatStateException.class,
                () -> InMemoryGameStateGuards.requireNotInCombat(player),
                "Expected exception when player is already in combat"
        );
    }

    @Test
    void requirePositionNotLockedForCombat_shouldThrowException_whenPositionIsLocked() {
        GameMap map = mock(GameMap.class);
        Position position = mock(Position.class);

        when(map.isPositionLockedForCombat(position)).thenReturn(true);

        assertThrows(
                CombatStateException.class,
                () -> InMemoryGameStateGuards.requirePositionNotLockedForCombat(map, position),
                "Expected exception when combat is already in progress at position"
        );
    }

    @Test
    void requirePlayerIsAlive_shouldNotThrowException_whenPlayerIsAlive() {
        Player player = mock(Player.class);
        when(player.isAlive()).thenReturn(true);

        InMemoryGameStateGuards.requirePlayerIsAlive(player);
    }

    @Test
    void requirePlayerIsAlive_shouldThrowException_whenPlayerIsDead() {
        Player player = mock(Player.class);
        when(player.isAlive()).thenReturn(false);

        assertThrows(
                PlayerAlreadyAliveException.class,
                () -> InMemoryGameStateGuards.requirePlayerIsAlive(player),
                "Expected exception when player is not alive"
        );
    }
}
