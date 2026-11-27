# Mario From Hell

A small 2D side-scrolling platformer running on its own game engine, built from scratch in Java Swing (game loop, tile map, camera, physics and collision; no libraries). See History for what I wrote and what was added later with AI assistance.

![Mario From Hell](docs/screenshot.png)

## Controls
- **A / D** or **← / →**: walk
- **Space**, **W** or **↑**: jump

Fall into a gap and you respawn at the start.

## How it works
| Class | Job |
|---|---|
| `GameScene` | Fixed-timestep game loop (60 updates per second), the camera, and drawing |
| `TileManager` | Loads the level from `Maps/tileLayOut.txt` (one digit per tile) and draws only the tiles the camera can see |
| `CollisionChecker` | Moves an entity and resolves collisions with solid tiles one axis at a time, so it slides along walls and floors |
| `Player` | Input, gravity, jumping, respawn and the walk/jump animation |
| `KeyHandler` | Tracks which movement keys are held |
| `Entity`, `Tile`, `Assets` | Shared data: position and velocity, tile image and solidity, image loading |

## Run
In IntelliJ IDEA: open the folder, mark `src` as the sources root, and run `Main`.

From the command line (Java 17 or newer):
```
javac -d out src/*.java
java -cp "out;src" Main
```
(On macOS or Linux use `out:src`.) `src` is on the classpath because the images and the level file are loaded from there.

## History
Written in 2022 as a learning project: the game loop, tile map, camera and sprite animation. Finished and refactored in 2026 with AI assistance (Claude Code): tile collision, gravity and jumping, full level loading, a new level layout and cleaner code.
