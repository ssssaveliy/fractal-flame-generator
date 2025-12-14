package fractal.util;

public final class ExecutionTimer {

    private long startNanos;

    public ExecutionTimer() {
        this.startNanos = 0L;
    }

    public void start() {
        this.startNanos = System.nanoTime();
    }

    public long elapsedMillis() {
        long now = System.nanoTime();
        long elapsedNanos = now - startNanos;
        return elapsedNanos / 1_000_000L;
    }
}
