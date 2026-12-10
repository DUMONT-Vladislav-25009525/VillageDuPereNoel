package village;

/**
 * Daemon background thread ticking periodically during the simulation.
 */
public class VillageClockThread extends Thread {
    private final long intervalMs;
    private final Runnable onTick;
    private volatile boolean running;

    /** Creates a new VillageClockThread instance. */
    public VillageClockThread(long intervalMs, Runnable onTick) {
        super("VillageClockThread");
        if (intervalMs <= 0 || onTick == null) {
            throw new SimulationException("Invalid clock thread configuration");
        }
        this.intervalMs = intervalMs;
        this.onTick = onTick;
        setDaemon(true);
    }

    @Override
    /** Executes run. */
    public void run() {
        running = true;
        try {
            while (running && !isInterrupted()) {
                try {
                    Thread.sleep(intervalMs);
                    if (running) {
                        onTick.run();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        } finally {
            running = false;
        }
    }

    /** Executes stopClock. */
    public void stopClock() {
        running = false;
        interrupt();
    }

    /** Executes isRunning. */
    public boolean isRunning() {
        return running;
    }
}
