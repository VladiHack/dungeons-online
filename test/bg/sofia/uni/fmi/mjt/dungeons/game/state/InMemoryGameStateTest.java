package bg.sofia.uni.fmi.mjt.dungeons.game.state;

import bg.sofia.uni.fmi.mjt.dungeons.game.exception.PlayerAlreadyAliveException;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.CellType;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.GameMap;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;
import bg.sofia.uni.fmi.mjt.dungeons.game.entity.Actor;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.PlayerAlreadyExistsException;
import bg.sofia.uni.fmi.mjt.dungeons.game.exception.PlayerNotInGameException;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.potion.Potion;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.weapon.Weapon;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class InMemoryGameStateTest {

    private InMemoryGameState state;
    private GameMap map;

    @BeforeEach
    void setUp() {
        map = new GameMap(new CellType[][]{
                { CellType.EMPTY, CellType.EMPTY },
                { CellType.EMPTY, CellType.EMPTY }
        });

        state = new InMemoryGameState(map);
    }

    @Test
    void addPlayer_shouldPlacePlayerAndAllowRetrieval_whenPlayerIsValid() {
        Player player = mock(Player.class);
        when(player.getId()).thenReturn(1);

        state.addPlayer(player);

        assertEquals(
                player,
                state.getPlayerById(1),
                "Expected player to be added to game state"
        );
    }

    @Test
    void addPlayer_shouldThrowException_whenPlayerAlreadyExists() {
        Player player = mock(Player.class);
        when(player.getId()).thenReturn(1);

        state.addPlayer(player);

        assertThrows(
                PlayerAlreadyExistsException.class,
                () -> state.addPlayer(player),
                "Expected exception when adding already existing player"
        );
    }

    @Test
    void equip_shouldDelegateToPlayer_whenPlayerExists() {
        Player player = mock(Player.class);
        Weapon weapon = mock(Weapon.class);

        when(player.getId()).thenReturn(1);
        when(player.equipWeaponAt(0)).thenReturn(weapon);

        state.addPlayer(player);

        Weapon result = state.equip(player, 0);

        assertEquals(
                weapon,
                result,
                "Expected equip to return weapon equipped by player"
        );
    }

    @Test
    void usePotion_shouldDelegateToPlayer_whenPlayerExists() {
        Player player = mock(Player.class);
        Potion potion = mock(Potion.class);

        when(player.getId()).thenReturn(1);
        when(player.usePotionAt(1)).thenReturn(potion);

        state.addPlayer(player);

        Potion result = state.usePotion(player, 1);

        assertEquals(
                potion,
                result,
                "Expected usePotion to return potion used by player"
        );
    }


    @Test
    void getActorsInCurrentCell_shouldReturnActorsFromMap() {
        Player player = new Player(1);
        Actor actor = mock(Actor.class);

        Position position = new Position(0, 0);

        state.addPlayer(player);

        map.moveActor(player, position);
        map.placeActor(actor, position);

        Set<Actor> result = state.getActorsInCurrentCell(player);

        assertEquals(
                2,
                result.size(),
                "Expected all actors in player's current cell to be returned"
        );
    }

    @Test
    void inspectInDirection_shouldReturnActorsInTargetCell_whenMoveIsValid() {
        Player player = new Player(1);
        Actor actor = mock(Actor.class);

        Position current = new Position(0, 0);
        Position target = new Position(0, 1);

        state.addPlayer(player);

        map.moveActor(player, current);
        map.placeActor(actor, target);

        Set<Actor> result = state.inspectInDirection(player, "right");

        assertEquals(
                1,
                result.size(),
                "Expected actors in inspected direction to be returned"
        );
    }

    @Test
    void inspectInDirection_shouldThrowException_whenPlayerNotInGame() {
        Player player = mock(Player.class);

        assertThrows(
                PlayerNotInGameException.class,
                () -> state.inspectInDirection(player, "right")
        );
    }

    @Test
    void getPlayerById_shouldReturnPlayer_whenPlayerExists() {
        Player player = mock(Player.class);
        when(player.getId()).thenReturn(1);

        state.addPlayer(player);

        Player result = state.getPlayerById(1);

        assertEquals(
                player,
                result,
                "Expected getPlayerById to return the existing player"
        );
    }

    @Test
    void getPlayerById_shouldThrowException_whenPlayerDoesNotExist() {
        assertThrows(
                PlayerNotInGameException.class,
                () -> state.getPlayerById(42),
                "Expected exception when player does not exist"
        );
    }

    @Test
    void discardPendingItem_shouldDelegateToPlayer_whenPlayerExists() {
        Player player = mock(Player.class);
        when(player.getId()).thenReturn(1);

        state.addPlayer(player);

        state.discardPendingItem(player);

        verify(player).discardPendingItem();
    }

    @Test
    void replacePendingItem_shouldDelegateToPlayer_whenPlayerExists() {
        Player player = mock(Player.class);
        when(player.getId()).thenReturn(1);

        state.addPlayer(player);

        state.replacePendingItem(player, 2);

        verify(player).replacePendingItemAt(2);
    }

    @Test
    void tradeItem_shouldDelegateToPlayer_whenPlayersAreAtSamePosition() {
        Player from = mock(Player.class);
        Player to = mock(Player.class);

        when(from.getId()).thenReturn(1);
        when(to.getId()).thenReturn(2);
        when(from.isAtSamePosition(to)).thenReturn(true);

        state.addPlayer(from);
        state.addPlayer(to);

        state.tradeItem(from, to, 0);

        verify(from).tradeItemTo(to, 0);
    }

    @Test
    void tradeItem_shouldThrowException_whenPlayersAreNotAtSamePosition() {
        Player from = mock(Player.class);
        Player to = mock(Player.class);

        when(from.getId()).thenReturn(1);
        when(to.getId()).thenReturn(2);
        when(from.isAtSamePosition(to)).thenReturn(false);

        state.addPlayer(from);
        state.addPlayer(to);

        assertThrows(
                RuntimeException.class,
                () -> state.tradeItem(from, to, 0)
        );
    }

    @Test
    void move_shouldMovePlayer_whenDirectionIsValid() {
        Player player = new Player(1);
        state.addPlayer(player);

        Position controlledStart = new Position(0, 0);
        map.moveActor(player, controlledStart);

        state.move(player, "right");

        Position expected = new Position(0, 1);

        assertEquals(
                expected,
                player.currentPosition(),
                "Expected player to move one cell to the right from controlled position"
        );
    }

    @Test
    void move_shouldThrowException_whenPlayerNotInGame() {
        Player player = mock(Player.class);

        assertThrows(
                PlayerNotInGameException.class,
                () -> state.move(player, "right"),
                "Expected exception when moving player not in game"
        );
    }

    @Test
    void attack_shouldThrowException_whenAttackerNotInGame() {
        Player attacker = mock(Player.class);

        assertThrows(
                PlayerNotInGameException.class,
                () -> state.attack(attacker, 1),
                "Expected exception when attacker is not in game"
        );
    }

    @Test
    void attack_shouldThrowException_whenTargetNotInGame() {
        Player attacker = mock(Player.class);
        when(attacker.getId()).thenReturn(1);

        state.addPlayer(attacker);

        Position pos = new Position(0, 0);
        map.moveActor(attacker, pos);

        assertThrows(
                PlayerNotInGameException.class,
                () -> state.attack(attacker, 99),
                "Expected exception when target player does not exist"
        );
    }

    @Test
    void discardPendingItem_shouldThrowException_whenPlayerNotInGame() {
        Player player = mock(Player.class);

        assertThrows(
                PlayerNotInGameException.class,
                () -> state.discardPendingItem(player),
                "Expected exception when discarding pending item for player not in game"
        );
    }

    @Test
    void replacePendingItem_shouldThrowException_whenPlayerNotInGame() {
        Player player = mock(Player.class);

        assertThrows(
                PlayerNotInGameException.class,
                () -> state.replacePendingItem(player, 0),
                "Expected exception when replacing pending item for player not in game"
        );
    }

    @Test
    void equip_shouldThrowException_whenPlayerNotInGame() {
        Player player = mock(Player.class);

        assertThrows(
                PlayerNotInGameException.class,
                () -> state.equip(player, 0),
                "Expected exception when equipping weapon for player not in game"
        );
    }

    @Test
    void usePotion_shouldThrowException_whenPlayerNotInGame() {
        Player player = mock(Player.class);

        assertThrows(
                PlayerNotInGameException.class,
                () -> state.usePotion(player, 0),
                "Expected exception when using potion for player not in game"
        );
    }

    @Test
    void respawn_shouldThrowException_whenPlayerNotInGame() {
        Player player = mock(Player.class);

        assertThrows(
                PlayerNotInGameException.class,
                () -> state.respawn(player),
                "Expected exception when respawning player not in game"
        );
    }

    @Test
    void respawn_shouldThrowException_whenPlayerIsNotDead() {
        Player player = new Player(1);
        state.addPlayer(player);

        assertThrows(
                PlayerAlreadyAliveException.class,
                () -> state.respawn(player),
                "Expected exception when respawning a living player"
        );
    }

    @Test
    void respawn_shouldRestorePlayer_whenPlayerIsDead() {
        Player player = new Player(1);
        state.addPlayer(player);

        player.takeDamage(Integer.MAX_VALUE);

        state.respawn(player);

        assertFalse(
                player.isDead(),
                "Expected player to be alive after respawn"
        );
    }

    @Test
    void respawn_shouldPlacePlayerOnMap_whenPlayerIsDead() {
        Player player = new Player(1);
        state.addPlayer(player);

        player.takeDamage(Integer.MAX_VALUE);

        state.respawn(player);

        assertFalse(
                state.getActorsInCurrentCell(player).isEmpty(),
                "Expected respawned player to be placed on the map"
        );
    }


}
