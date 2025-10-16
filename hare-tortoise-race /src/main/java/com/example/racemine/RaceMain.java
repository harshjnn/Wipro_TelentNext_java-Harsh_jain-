package com.example.racemine;

public class RaceMain {
    public static void main(String[] args) {
        String mode = "normal";
        if (args.length > 0) mode = args[0].toLowerCase();

        System.out.println("Starting Hare & Tortoise Race - mode: " + mode);
        Race race = new Race(100);

        Runner hare = new Hare("Hare", race, mode.equals("sleep"));
        Runner tortoise = new Tortoise("Tortoise", race);

        Thread hareThread = new Thread(hare, "Hare-Thread");
        Thread tortoiseThread = new Thread(tortoise, "Tortoise-Thread");

        if (mode.equals("priority")) {
            hareThread.setPriority(Thread.MAX_PRIORITY);
            tortoiseThread.setPriority(Thread.MIN_PRIORITY);
            System.out.println("Set Hare priority HIGH and Tortoise priority LOW.");
        }

        hareThread.start();
        tortoiseThread.start();

        try {
            hareThread.join();
            tortoiseThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Main interrupted.");
        }

        System.out.println("Race finished.");
    }
}
