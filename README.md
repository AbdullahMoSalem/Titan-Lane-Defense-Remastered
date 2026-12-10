# Titan Lane Defense (Remastered)

A turn-based, lane-based tower-defense game written in Java with a JavaFX interface. Titans march down the lanes toward your walls; you spend resources on weapons for each lane and try to hold out as long as possible. The game ends when every wall has fallen.

> Originally built as a university course project at the German University in Cairo. This repository is a **remastered version** of that project: same game and same rules, with new artwork and a cleaned-up codebase.

| Title screen | Battle (Hard mode) |
|---|---|
| ![Title screen](screenshots/title.jpg) | ![Battle](screenshots/battle.jpg) |
| **Weapon shop** | **Lanes falling** |
| ![Weapon shop](screenshots/weapon_shop.jpg) | ![Lost lanes](screenshots/lost_lanes.jpg) |
| **Early turns** | **Game over** |
| ![Early turns](screenshots/battle_early.jpg) | ![Game over](screenshots/game_over.jpg) |

## What's new in the remaster

The game logic is unchanged: titans, weapons, phases, scoring and difficulty all play exactly as in the original. The remaster changes the presentation and the project around it:

| | Original | Remastered |
|---|---|---|
| **Theme and title** | Themed on a well-known anime, using artwork from it | Its own identity: *Titan Lane Defense* |
| **Title and difficulty screens** | Third-party artwork | New original artwork: a night scene with the wall, torches and titan silhouettes |
| **Titan sprites** | Third-party character images | 4 new original titans, each designed to match how it plays (see below) |
| **Icons and weapon images** | Several JPGs with solid white backgrounds, or a fake transparency pattern baked in | Real transparent PNGs, so they sit cleanly on the lanes and buttons |
| **Image sizes** | Some images up to 2500 px | Resized to what the game displays, so the repo is smaller |
| **File names** | Names like `>  START GAME.png`, and a file referenced with the wrong letter case, which only worked on macOS | Clean names (`start_game.png`, `instructions.png`) that work on every OS |
| **Project contents** | Unused images, IDE settings, course test files | Only what the game needs |

## Features

- **Two difficulty modes**: Easy (3 lanes) and Hard (5 lanes). Each lane has its own wall and is defended independently.
- **Escalating battle phases**: the battle moves from *Early* to *Intense* at turn 15 and to *Grumbling* at turn 30. After that, the number of titans spawned per turn doubles every 5 turns.
- **Smart spawning**: new titans go to the lane with the lowest danger level, so pressure spreads across the board.
- **Resource economy**: defeating titans earns resources, which you spend in the Weapon Shop on lane-specific weapons. Your score is the total resources earned.
- **4 titan types**, each with its own behaviour:

  | Titan | Behaviour | Look |
  |---|---|---|
  | Pure Titan | Standard attacker | Plain, average build |
  | Abnormal Titan | Attacks twice per turn | Tall and lanky |
  | Armored Titan | Takes only a quarter of incoming damage | Bulky, steel-plated |
  | Colossal Titan | Speeds up every time it moves | Huge and burning red |

- **4 weapons**, each with a different targeting strategy:

  | Weapon | Targeting |
  |---|---|
  | Piercing Cannon | Hits the 5 closest titans in the lane |
  | Sniper Cannon | Hits the single closest titan |
  | Volley Spread Cannon | Hits every titan within a distance range |
  | Wall Trap | Hits a titan only once it has reached the wall |

## Design

The engine (`game.engine`) is separate from the UI (`game.gui`), so the game rules don't depend on the interface.

- `Battle` runs each turn: move titans → weapons attack → titans attack walls → spawn new titans → update lane danger levels → advance the phase.
- Lanes are kept in a `PriorityQueue` ordered by danger level; titans in a lane are ordered by distance from the wall.
- Weapons are created through a `WeaponFactory`, which checks resources and throws `InsufficientResourcesException` or `InvalidLaneException` for invalid purchases.
- Titan and weapon stats are loaded from `titans.csv` and `weapons.csv` by a `DataLoader`, so balancing changes need no code changes.
- Shared behaviour is expressed through interfaces (`Attacker`, `Attackee`, `Mobil`).

```
src/
├── game/
│   ├── engine/
│   │   ├── Battle.java, BattlePhase.java
│   │   ├── base/        Wall
│   │   ├── lanes/       Lane
│   │   ├── titans/      Titan + 4 subclasses, TitanRegistry
│   │   ├── weapons/     Weapon + 4 subclasses, WeaponRegistry, factory/
│   │   ├── dataloader/  CSV loading
│   │   ├── interfaces/  Attacker, Attackee, Mobil
│   │   └── exceptions/  custom game exceptions
│   └── gui/
│       └── Main.java    JavaFX scenes: title, mode select, instructions, battle, weapon shop, game over
└── *.png, *.jpg         game artwork
```

## Running it

Requirements: Java 11+ and the [JavaFX SDK](https://gluonhq.com/products/javafx/) matching your Java version and CPU. On Apple Silicon Macs, use the **macOS aarch64** SDK.

From the repository root:

```bash
mkdir -p bin
javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls -d bin $(find src -name "*.java")
cp src/*.png src/*.jpg bin/
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls -cp bin game.gui.Main
```

Run it from the repository root so `titans.csv` and `weapons.csv` are found.

## Tech

Java · JavaFX · object-oriented design (inheritance, polymorphism, interfaces, factory pattern) · custom exceptions · CSV data loading
