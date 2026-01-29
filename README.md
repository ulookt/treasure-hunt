# Treasure Hunt Game

A Java Swing adventure game where you explore a mysterious island to find treasure chests while avoiding traps and wild animals.

## Features

- **Gameplay**: Control an explorer using WASD keys to navigate, collect treasures, and avoid hazards
- **Enemies**: Wild animals (bears, snakes, wolves) with AI movement patterns
- **Hazards**: Hidden traps that deal damage when triggered
- **Power-ups**: Health potions, speed boosts, and protective shields
- **Health System**: 100 HP with 3 lives
- **10 Levels**: Procedurally generated with increasing difficulty
- **Database**: SQLite for high scores and save/load game feature
- **UI**: Multiple screens with CardLayout navigation

## Architecture

Based on the Snake game architecture pattern:
- **Database Layer**: Singleton `DatabaseManager` with `ScoreRepository` and `SaveGameRepository`
- **Core Entities**: `Player`, `Treasure`, `Trap`, `Animal`, `PowerUp`, `Level`
- **Utilities**: `LevelLoader`, `GameTimer`, `CollisionDetector`, `InputHandler`
- **UI Screens**: `Game` (main), `HomePage`, `LevelSelectScreen`, `LoadGameScreen`, `LeaderboardScreen`, `GamePanel`

## Requirements

- Java 22 or later
- SQLite JDBC driver (included in `lib/` folder)

## How to Run

### Using Java Command
```bash
# Compile
javac -d build/classes -cp "lib/*" src/treasurehunt/*.java

# Run
java -cp "build/classes:lib/*" treasurehunt.Game
```

### Using Ant
```bash
ant compile  # Compile all sources
ant run      # Run the game
ant jar      # Create executable JAR
```

## Controls

- **W / ↑**: Move up
- **A / ←**: Move left
- **S / ↓**: Move down
- **D / →**: Move right
- **I**: Open inventory

## Game Screens

1. **Home**: New game, load game, level select, leaderboard, exit
2. **Level Select**: Choose from 10 levels (color-coded by difficulty)
3. **Game**: Main gameplay with HUD showing health, lives, treasures, time
4. **Leaderboard**: Top 10 high scores
5. **Load Game**: Saved games that can be loaded or deleted

## Database

The game uses SQLite (`treasurehunt.db`) with two tables:
- **LEADERBOARD**: Stores top scores (player name, treasures collected, time, level)
- **SAVED_GAMES**: Stores game state for save/load feature

## File Structure

```
TreasureHunt/
├── src/treasurehunt/         # Java source files (23 classes)
├── build/classes/            # Compiled .class files
├── lib/                      # SQLite JDBC libraries
├── build.xml                 # Ant build script
├── manifest.mf               # JAR manifest
└── README.md                 # This file
```

## Implementation Notes

- Follows exact architecture pattern from Snake game
- 23 Java classes implementing full game logic
- SQLite database with PreparedStatements for SQL injection prevention
- Swing Timer for game loop (100ms tick rate)
- Procedural level generation with difficulty scaling
- Complete save/load system preserving all game state

## Credits

Architecture based on Snake game solution.
