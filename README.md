# Soccer League Manager

A console-based Java application for managing a soccer league. It allows you to manage teams, players, simulate matches, and track league standings — all persisted to CSV files.

## Features

- **Team management** — add and remove teams (name + coach)
- **Player management** — add and remove players (name, jersey number, position)
- **Match simulation** — play a match between two teams with randomly generated goals
- **League standings** — view all match results and a ranked table (3 pts for win, 1 for draw, 0 for loss)
- **CSV persistence** — all data is stored in `data/teams.csv`, `data/players.csv`, and `data/league.csv`

## Requirements

- Java 17+

## Running the application

Compile all source files and run `Main`:

```bash
javac -d out $(find src -name "*.java")
java -cp out business.Main
```

## Project structure

```
src/
  business/       # Domain models (Player, Team, Match) and League logic
  controller/     # Menu loop and user input handling
  Persistence/    # CSV read/write operations
data/
  teams.csv       # Stored teams
  players.csv     # Stored players
  league.csv      # Match results
```
