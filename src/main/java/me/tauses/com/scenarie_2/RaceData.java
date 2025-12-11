package me.tauses.com.scenarie_2;

public class RaceData {

    private final long startTime;
    private int currentCheckpoint = 0;

    public RaceData(long startTime) {
        this.startTime = startTime;
    }

    public long getStartTime() {
        return startTime;
    }

    public int getCurrentCheckpoint() {
        return currentCheckpoint;
    }

    public void incrementCheckpoint() {
        this.currentCheckpoint++;
    }
}
