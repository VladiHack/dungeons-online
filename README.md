# Dungeons Online

A multiplayer dungeon crawler built in Java, implemented as a client-server application over TCP sockets. Players connect to a shared server, explore a map, collect treasure, fight minions, and battle each other in real time.

## Running the project

The project is built and run from IntelliJ IDEA (or any Java 25+ environment).

**Start the server** — run `Server.main()`

**Start a client** — run `Client.main()` (repeat in separate terminals for multiple players)

The server listens on `localhost:4444` by default. Up to 9 players can join simultaneously.

## How to play

After connecting, type `join <id>` to enter the game with a player ID from 1 to 9.

| Command | Description |
|---|---|
| `join <id>` | Join the game as player 1–9 |
| `move <direction>` | Move up / down / left / right |
| `attack <playerId>` | Attack another player on the same cell |
| `map` | Print the current map |
| `here` | List all actors on your current cell |
| `inspect <direction>` | Peek at the adjacent cell in a direction |
| `stats` | Show your current stats and level |
| `backpack` | List items in your backpack |
| `equip <index>` | Equip a weapon from your backpack |
| `use <index>` | Drink a potion from your backpack |
| `pending` | View the item pending pickup |
| `replace <index>` | Swap the pending item with one in your backpack |
| `discard` | Discard the pending item |
| `trade <playerId> <index>` | Send a backpack item to a player on the same cell |
| `respawn` | Re-enter the map after dying |
| `help` | Print all available commands |

## Architecture

```
┌──────────────┐        TCP        ┌────────────────────────────────────────────┐
│    Client    │ ◄───────────────► │                   Server                   │
│  Client.java │                   │                                            │
└──────────────┘                   │  ServerSocket.accept()  (main thread)      │
                                   │         │                                  │
                                   │         ▼                                  │
                                   │  clientExecutor (fixed thread pool, 10)    │
                                   │    ├── Thread-1: ClientRequestHandler      │
                                   │    ├── Thread-2: ClientRequestHandler      │
                                   │    └── ...                                 │
                                   │         │                                  │
                                   │         ▼                                  │
                                   │    CommandExecutor                         │
                                   │         │                                  │
                                   │         ▼                                  │
                                   │    InMemoryGameState  (synchronized)       │
                                   │         │                                  │
                                   │         ▼                                  │
                                   │    GameMap + Players + Minions             │
                                   └────────────────────────────────────────────┘
```

### Concurrency model

Each accepted client connection is handed off to a `ClientRequestHandler` running on a dedicated thread from a fixed thread pool (`ExecutorService`). All game state mutations go through `InMemoryGameState`, whose public methods are fully `synchronized` — ensuring that map updates, combat resolution, and inventory changes are always atomic and race-free.

`GameMap` itself is not synchronized. It is only ever accessed from within `InMemoryGameState`'s synchronized methods, so the lock on `InMemoryGameState` covers it implicitly.

Combat positions are also tracked with an explicit lock set (`positionsLockedForCombat`) to prevent two separate combats from starting on the same cell simultaneously.

### Package structure

```
dungeons/
├── client/              — TCP client, reads stdin and prints server responses
├── server/              — ServerSocket accept loop, ClientRequestHandler (Runnable)
├── command/             — Command record, parsing (CommandCreator), dispatch (CommandExecutor)
├── game/
│   ├── entity/          — Actor, LivingEntity, Combatant interfaces; ActorVisitor
│   ├── player/          — Player, Backpack, PlayerStats, PlayerInventory, PlayerCombat, PlayerProgression
│   ├── minion/          — Minion, MinionSpawner
│   ├── map/             — GameMap, MapFactory, Position (record), Direction (enum), CellType (enum)
│   ├── item/            — Item interface; Weapon (record), Spell (record), Potion hierarchy
│   ├── stats/           — Stats (record), StatAttribute, StatsFactory
│   ├── generator/       — TreasureGenerator, WeaponGenerator, SpellGenerator, PotionGenerator
│   ├── validator/       — ArgumentValidator, BackpackValidator, MoveValidator chain
│   ├── exception/       — GameException hierarchy (one exception type per domain error)
│   ├── state/           — InMemoryGameState, InMemoryGameStateGuards
│   └── view/            — Renderer classes (map, player, backpack, actors)
├── constants/           — All string literals and numeric constants, grouped by domain
└── logger/              — ErrorLogger (writes stack traces and context to logs/server-errors.log)
```

### Design patterns applied

| Pattern | Where |
|---|---|
| Visitor | `ActorVisitor` — polymorphic rendering without instanceof chains |
| Chain of Responsibility | `MoveValidator` — composable movement validation (bounds, walls, occupied cells) |
| Factory | `MapFactory`, `StatsFactory`, `TreasureGenerator` |
| Value Objects (Records) | `Command`, `CommandResult`, `Stats`, `Weapon`, `Spell`, `Position` |

### Error handling

- Every domain error has its own exception extending `GameException` (e.g. `InvalidMoveException`, `BackpackValidationException`, `CombatStateException`)
- User-facing messages are kept separate from technical details — the client never sees a stack trace
- All server-side exceptions are written to `logs/server-errors.log` with timestamp, player context, and full stack trace

## Tech stack

- Java 25
- JUnit Jupiter (179 tests across 20 test classes)
- No external dependencies — plain Java sockets, `ExecutorService`, and `synchronized`
