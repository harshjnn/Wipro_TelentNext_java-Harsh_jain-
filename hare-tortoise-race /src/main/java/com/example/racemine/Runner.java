package com.example.racemine;

/**
 * Abstract runner that contains common behaviour.
 */
public abstract class Runner implements Runnable {
    protected final String name;
    protected final Race race;
    protected int position = 0; // meters covered
    protected final int stepSize; // meters per iteration
    protected final int stepDelayMillis; // delay per step in ms

    public Runner(String name, Race race, int stepSize, int stepDelayMillis) {
        this.name = name;
        this.race = race;
        this.stepSize = stepSize;
        this.stepDelayMillis = stepDelayMillis;
    }

    @Override
    public void run() {
        while (!race.isRaceOver() && position < race.getFinishDistance()) {
            // advance
            position += stepSize;
            if (position > race.getFinishDistance()) position = race.getFinishDistance();

            System.out.printf("%s ran to %d meters.\n", name, position);

            // check for winner
            if (position >= race.getFinishDistance()) {
                boolean declared = race.declareWinner(name);
                if (declared) {
                    // winner declared; stop
                    break;
                }
            }

            // sleep to simulate time taken to move
            try {
                Thread.sleep(stepDelayMillis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        // final status
        if (!race.isRaceOver()) {
            // if loop exits without declaring (e.g., interrupted), try to declare
            race.declareWinner(name);
        } else {
            System.out.printf("%s stops at %d meters.\n", name, position);
        }
    }
}
