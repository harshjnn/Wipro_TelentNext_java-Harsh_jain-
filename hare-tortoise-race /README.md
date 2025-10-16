# Hare and Tortoise Race - Java Multi-threading Mini Project

This project demonstrates basic multi-threading concepts in Java using a simple "race" simulation between two threads: Hare and Tortoise.

## Features
- Two threads representing the Hare and the Tortoise run a 100-meter race.
- Different modes:
  1. `normal` - both run without special priority or sleep.
  2. `priority` - Hare is given higher priority.
  3. `sleep` - Hare sleeps for 1000ms after running 60 meters.
- The first thread to reach 100 meters wins and the race stops.

## How to build
Requires Java 17 and Maven.

```bash
mvn -v
mvn clean package
```

## How to run
From project root run:

```bash
# normal mode
java -cp target/hare-tortoise-race-1.0-SNAPSHOT.jar com.example.racemine.RaceMain normal

# priority mode (Hare has higher priority)
java -cp target/hare-tortoise-race-1.0-SNAPSHOT.jar com.example.racemine.RaceMain priority

# sleep mode (Hare sleeps after 60m)
java -cp target/hare-tortoise-race-1.0-SNAPSHOT.jar com.example.racemine.RaceMain sleep
```

You can also run from your IDE by importing this as a Maven project and running `RaceMain` with program arguments.

