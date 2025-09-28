package metrics;

public class Metrics {
    private static final ThreadLocal<Metrics> INSTANCE = ThreadLocal.withInitial(Metrics::new);

    private int comparisons;
    private int allocations;
    private int recursionDepth;
    private int maxRecursionDepth;
    private long startTime;
    private long endTime;

    public static Metrics get() {
        return INSTANCE.get();
    }

    public static void reset() {
        INSTANCE.set(new Metrics());
    }

    public void startTimer() {
        startTime = System.nanoTime();
    }

    public void stopTimer() {
        endTime = System.nanoTime();
    }

    public long getElapsedTime() {
        return endTime - startTime;
    }

    public void recordComparison() { comparisons++; }
    public void recordAllocation() { allocations++; }

    public void enterRecursion() {
        recursionDepth++;
        maxRecursionDepth = Math.max(maxRecursionDepth, recursionDepth);
    }

    public void exitRecursion() {
        recursionDepth--;
    }

    // Getters
    public int getComparisons() { return comparisons; }
    public int getAllocations() { return allocations; }
    public int getMaxRecursionDepth() { return maxRecursionDepth; }
    public int getCurrentRecursionDepth() { return recursionDepth; }
}