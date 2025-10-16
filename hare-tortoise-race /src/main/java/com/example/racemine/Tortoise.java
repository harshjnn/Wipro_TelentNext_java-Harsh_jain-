package com.example.racemine;

/**
 * Tortoise is steady and slow.
 */
public class Tortoise extends Runner {
    public Tortoise(String name, Race race) {
        // Tortoise runs 1 meter per step and is steady (longer delay)
        super(name, race, 1, 120);
    }

    @Override
    public void run() {
        super.run();
    }
}
