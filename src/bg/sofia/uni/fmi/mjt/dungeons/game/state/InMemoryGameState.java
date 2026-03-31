package bg.sofia.uni.fmi.mjt.dungeons.game.state;

import bg.sofia.uni.fmi.mjt.dungeons.constants.progression.ExperienceConstants;
import bg.sofia.uni.fmi.mjt.dungeons.constants.validation.ValidationMessageTemplates;
import bg.sofia.uni.fmi.mjt.dungeons.constants.validation.ValidationSubjects;
import bg.sofia.uni.fmi.mjt.dungeons.game.entity.Actor;
import bg.sofia.uni.fmi.mjt.dungeons.game.generator.RandomPositionGenerator;
import bg.sofia.uni.fmi.mjt.dungeons.game.generator.TreasureGenerator;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.Item;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.potion.Potion;
import bg.sofia.uni.fmi.mjt.dungeons.game.item.weapon.Weapon;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Direction;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.GameMap;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.Position;
import bg.sofia.uni.fmi.mjt.dungeons.game.minion.Minion;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;
import bg.sofia.uni.fmi.mjt.dungeons.game.minion.MinionSpawner;
import bg.sofia.uni.fmi.mjt.dungeons.game.validator.ArgumentValidator;
import bg.sofia.uni.fmi.mjt.dungeons.game.validator.BoundsValidator;
import bg.sofia.uni.fmi.mjt.dungeons.game.validator.EmptyCellValidator;
import bg.sofia.uni.fmi.mjt.dungeons.game.validator.MoveValidator;
import bg.sofia.uni.fmi.mjt.dungeons.game.validator.OccupiedValidator;
import bg.sofia.uni.fmi.mjt.dungeons.game.validator.WallValidator;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.HashMap;

public class InMemoryGameState {

    private final GameMap map;
    private final Map<Integer, Player> players = new HashMap<>();
    private final List<MoveValidator> moveValidators = List.of(
            new BoundsValidator(),
            new WallValidator()
    );

    private final List<MoveValidator> spawnValidators = List.of(
            new BoundsValidator(),
            new EmptyCellValidator(),
            new OccupiedValidator()
    );

    private final TreasureGenerator treasureGenerator = new TreasureGenerator();
    private final RandomPositionGenerator positionGenerator;
    private final MinionSpawner minionSpawner;

    public InMemoryGameState(GameMap map) {
        this.map = map;

        this.positionGenerator = new RandomPositionGenerator(spawnValidators);
        this.minionSpawner = new MinionSpawner();
    }

    public synchronized GameMap getMap() {
        return map;
    }
    /* =========================
       Player management
       ========================= */

    public synchronized void addPlayer(Player player) {
        InMemoryGameStateGuards.requirePlayerNotExists(players, player);

        Position spawnPos = findFreePosition();

        players.put(player.getId(), player);
        map.placeActor(player, spawnPos);
    }

    private Position findFreePosition() {
        return positionGenerator.generate(map);
    }

    public synchronized void discardPendingItem(Player player) {
        Player p = InMemoryGameStateGuards.requirePlayerExists(players, player);
        p.discardPendingItem();

    }

    public synchronized void tradeItem(Player from, Player to, int backpackIndex) {
        Player p1 = InMemoryGameStateGuards.requirePlayerExists(players, from);
        Player p2 = InMemoryGameStateGuards.requirePlayerExists(players, to);

        InMemoryGameStateGuards.requireSamePosition(p1, p2);

        p1.tradeItemTo(p2, backpackIndex);
    }

    public synchronized void replacePendingItem(Player player, int backpackIndex) {
        Player p = InMemoryGameStateGuards.requirePlayerExists(players, player);
        p.replacePendingItemAt(backpackIndex);

    }

    public synchronized Set<Actor> getActorsInCurrentCell(Player player) {
        InMemoryGameStateGuards.requirePlayerExists(players, player);

        Position pos = player.currentPosition();
        return Set.copyOf(map.getActorsAt(pos));
    }

    public synchronized void move(Player player, String direction) {
        InMemoryGameStateGuards.requirePlayerExists(players, player);

        Position next;
        InMemoryGameStateGuards.requireNotInCombat(player);

        Direction dir = Direction.fromString(direction);
        next = dir.nextPosition(player.currentPosition());

        InMemoryGameStateGuards.requirePositionNotLockedForCombat(map, next);

        validateMove(next);

        map.moveActor(player, next);

        handleCellInteraction(player, next);
    }

    private void validateMove(Position next) {
        for (MoveValidator validator : moveValidators) {
            validator.validate(map, next);
        }
    }

    public synchronized void spawnMinion() {
        Minion minion = minionSpawner.spawn();

        Position pos = positionGenerator.generate(map);

        map.placeActor(minion, pos);
    }

    /* =========================
       Cell interaction
       ========================= */

    private void handleCellInteraction(Player player, Position pos) {
        if (!canInteract(player, pos)) {
            return;
        }

        handleTreasure(player, pos);
        handleMinionCombat(player, pos);
    }

    private boolean canInteract(Player player, Position pos) {
        if (player.isInCombat()) {
            return false;
        }
        return !map.isPositionLockedForCombat(pos);
    }

    private void handleTreasure(Player player, Position pos) {
        if (map.isTreasure(pos)) {
            collectTreasure(player, pos);
        }
    }

    private void handleMinionCombat(Player player, Position pos) {
        Optional<Minion> minionOpt = findMinionAt(pos);
        if (minionOpt.isEmpty()) {
            return;
        }

        if (!map.tryLockPositionForCombat(pos)) {
            return;
        }

        try {
            player.enterCombat();
            startPlayerVsMinionCombat(player, minionOpt.get());
        } finally {
            player.leaveCombat();
            map.unlockPositionFromCombat(pos);
        }
    }

    private Optional<Minion> findMinionAt(Position pos) {
        return map.getActorsAt(pos).stream()
                .filter(Minion.class::isInstance)
                .map(Minion.class::cast)
                .findFirst();
    }

    private void collectTreasure(Player player, Position pos) {

        Item item = treasureGenerator.generate(player.getLevel());

        player.receiveItem(item);
        map.removeTreasure(pos);
        player.gainExperience(ExperienceConstants.TREASURE_EXPERIENCE_REWARD);
    }

    public synchronized Weapon equip(Player player, int backpackIndex) {
        InMemoryGameStateGuards.requirePlayerExists(players, player);
        return player.equipWeaponAt(backpackIndex);
    }

    public synchronized Potion usePotion(Player player, int backpackIndex) {
        InMemoryGameStateGuards.requirePlayerExists(players, player);
        return player.usePotionAt(backpackIndex);
    }

    public synchronized void attack(Player attacker, int targetPlayerId) {
        InMemoryGameStateGuards.requirePlayerExists(players, attacker);

        Player target = InMemoryGameStateGuards.requireTargetPlayerExists(players, targetPlayerId);

        validatePlayersCanFight(attacker, target);

        executePlayerCombat(attacker, target);
    }

    private void validatePlayersCanFight(Player attacker, Player target) {
        InMemoryGameStateGuards.requirePlayerIsAlive(attacker);
        InMemoryGameStateGuards.requirePlayerIsAlive(target);

        InMemoryGameStateGuards.requireNotInCombat(attacker);
        InMemoryGameStateGuards.requireNotInCombat(target);

        InMemoryGameStateGuards.requireSamePosition(attacker, target);
    }

    private void executePlayerCombat(Player attacker, Player target) {
        Position position = attacker.currentPosition();

        InMemoryGameStateGuards.requirePositionNotLockedForCombat(map, position);

        try {
            map.tryLockPositionForCombat(position);

            attacker.enterCombat();
            target.enterCombat();

            startPlayerVsPlayerCombat(attacker, target);

        } finally {
            attacker.leaveCombat();
            target.leaveCombat();
            map.unlockPositionFromCombat(position);
        }
    }

    private void startPlayerVsPlayerCombat(Player attacker, Player defender) {

        attacker.castStrongestSpell().ifPresent(spell -> defender.takeDamage(spell.damage()));

        if (!defender.isAlive()) {
            onPlayerKilledByPlayer(defender, attacker);
            return;
        }

        defender.castStrongestSpell().ifPresent(spell -> attacker.takeDamage(spell.damage()));

        if (!attacker.isAlive()) {
            onPlayerKilledByPlayer(attacker, defender);
            return;
        }

        executeMeleeCombat(attacker, defender);

        if (attacker.isAlive()) {
            onPlayerKilledByPlayer(defender, attacker);
        } else {
            onPlayerKilledByPlayer(attacker, defender);
        }
    }

    private void startPlayerVsMinionCombat(Player player, Minion minion) {

        player.castStrongestSpell().ifPresent(spell -> minion.takeDamage(spell.damage()));

        if (!minion.isAlive()) {
            onMinionDeath(player, minion);
            return;
        }

        executeMeleeCombat(player, minion);

        if (player.isAlive()) {
            onMinionDeath(player, minion);
        } else {
            onPlayerKilledByMinion(player);
        }
    }

    private void executeMeleeCombat(Actor attacker, Actor defender) {
        while (attacker.isAlive() && defender.isAlive()) {
            defender.takeDamage(attacker.getTotalAttack());
            if (!defender.isAlive()) {
                break;
            }
            attacker.takeDamage(defender.getTotalAttack());
        }
    }

    private void onMinionDeath(Player player, Minion minion) {
        map.removeActor(minion);
        player.gainExperience(minion.getExperienceReward());

        Minion strongerMinion = minionSpawner.spawnStrongerThan(minion);
        Position spawnPos = positionGenerator.generate(map);
        map.placeActor(strongerMinion, spawnPos);
    }

    private void onPlayerKilledByPlayer(Player dead, Player killer) {
        map.removeActor(dead);
        dead.markKilledByPlayer(killer);

        dead.dropRandomItem().ifPresent(killer::receiveItem);

        int stolenXp = dead.getExperience();
        killer.gainExperience(ExperienceConstants.PLAYER_KILL_BASE_EXPERIENCE + stolenXp);
        dead.resetExperience();
    }

    private void onPlayerKilledByMinion(Player dead) {
        map.removeActor(dead);
        dead.markKilledByMinion();

        dead.dropRandomItem();
        dead.resetExperience();
    }

    public synchronized void respawn(Player player) {
        Player p = InMemoryGameStateGuards.requirePlayerExists(players, player);
        InMemoryGameStateGuards.requirePlayerIsDead(p);

        p.restore();
        Position respawnPos = positionGenerator.generate(map);
        map.placeActor(p, respawnPos);
    }

    public synchronized Player getPlayerById(int id) {
        return InMemoryGameStateGuards.requireTargetPlayerExists(players, id);
    }

    public synchronized Set<Actor> inspectInDirection(Player player, String direction) {
        InMemoryGameStateGuards.requirePlayerExists(players, player);
        InMemoryGameStateGuards.requireNotInCombat(player);

        ArgumentValidator.requireNonNull(direction,
                ValidationSubjects.DIRECTION + ValidationMessageTemplates.MUST_NOT_BE_NULL);

        Direction dir = Direction.fromString(direction);
        Position target = dir.nextPosition(player.currentPosition());

        validateMove(target);

        return Set.copyOf(map.getActorsAt(target));
    }

}
