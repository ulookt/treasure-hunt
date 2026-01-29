/*
 * GameTimer.java
 * 
 * Purpose: Tracks elapsed game time.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

/**
 * Manages game time tracking with pause/resume support.
 */
public class GameTimer {

    private long startTime;
    private long pausedTime;
    private boolean running;
    private boolean paused;

    /**
     * Creates a new GameTimer.
     */
    public GameTimer() {
        this.startTime = 0;
        this.pausedTime = 0;
        this.running = false;
        this.paused = false;
    }

    /**
     * Starts the timer.
     */
    public void start() {
        startTime = System.currentTimeMillis();
        running = true;
        paused = false;
        pausedTime = 0;
    }

    /**
     * Stops the timer.
     */
    public void stop() {
        running = false;
        paused = false;
    }

    /**
     * Pauses the timer.
     */
    public void pause() {
        if (running && !paused) {
            pausedTime = System.currentTimeMillis();
            paused = true;
        }
    }

    /**
     * Resumes the timer after pause.
     */
    public void resume() {
        if (paused) {
            long pauseDuration = System.currentTimeMillis() - pausedTime;
            startTime += pauseDuration;
            paused = false;
        }
    }

    /**
     * Gets elapsed seconds.
     * 
     * @return Seconds elapsed
     */
    public int getElapsedSeconds() {
        if (!running) {
            return 0;
        }

        long currentTime = paused ? pausedTime : System.currentTimeMillis();
        long elapsed = currentTime - startTime;
        return (int) (elapsed / 1000);
    }

    /**
     * Gets formatted time string (MM:SS).
     * 
     * @return Formatted time
     */
    public String getFormattedTime() {
        int totalSeconds = getElapsedSeconds();
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    /**
     * Checks if timer is running.
     * 
     * @return true if running
     */
    public boolean isRunning() {
        return running;
    }

    /**
     * Checks if timer is paused.
     * 
     * @return true if paused
     */
    public boolean isPaused() {
        return paused;
    }
}
