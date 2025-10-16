package com.example.racemine;

/**
 * Hare is fast but may sleep.
 */
public class Hare extends Runner {
    private final boolean willSleepAfterSixty;

    public Hare(String name, Race race, boolean willSleepAfterSixty) {
        // Hare runs 5 meters per step and is quick (short delay)
        super(name, race, 5, 50);
        this.willSleepAfterSixty = willSleepAfterSixty;
    }

    @Override
    public void run() {
        while (!race.isRaceOver() && position < race.getFinishDistance()) {
            position += stepSize;
            if (position > race.getFinishDistance()) position = race.getFinishDistance();

            System.out.printf("%s ran to %d meters.\n", name, position);

            // if configured, sleep for 1000ms once after passing 60m
            if (willSleepAfterSixty && position >= 60 && position - stepSize < 60) {
                System.out.printf("%s is feeling sleepy at %d meters — going to sleep for 1000ms.\n", name, position);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }

            if (position >= race.getFinishDistance()) {
                boolean declared = race.declareWinner(name);
                if (declared) break;
            }

            try {
                Thread.sleep(stepDelayMillis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        if (!race.isRaceOver()) {
            race.declareWinner(name);
        } else {
            System.out.printf("%s stops at %d meters.\n", name, position);
        }
    }
}
