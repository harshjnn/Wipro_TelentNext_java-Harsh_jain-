package com.example.racemine;

public class Race {
    private final int finishDistance;
    private volatile boolean raceOver = false;
    private String winner = null;

    public Race(int finishDistance) {
        this.finishDistance = finishDistance;
    }

    public int getFinishDistance() {
        return finishDistance;
    }

    public boolean isRaceOver() {
        return raceOver;
    }

    /**
     * Declare the winner if race not already over.
     * Returns true if this call successfully set the winner (i.e., this runner won).
     */
    public synchronized boolean declareWinner(String runnerName) {
        if (!raceOver) {
            raceOver = true;
            winner = runnerName;
            System.out.println("\n=== " + runnerName + " WINS THE RACE! ===\n");
            return true;
        }
        return false;
    }

    public String getWinner() {
        return winner;
    }
}
