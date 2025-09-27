package org.example;

public class Metrics {
    private static long comparisons = 0;
    private static long allocations = 0;
    private static int currentDepth = 0;
    private static int maxDepth = 0;
    private static long startTime = 0;
    private static long endTime = 0;

    public static void reset() {
        comparisons = 0;
        allocations = 0;
        currentDepth = 0;
        maxDepth = 0;
        startTime = 0;
        endTime = 0;
    }

    public static void start() {
        startTime = System.nanoTime();
    }

    public static void stop() {
        endTime = System.nanoTime();
    }

    public static long getTimeNanos() {
        return endTime - startTime;
    }

    public static void cmp() { comparisons++; }
    public static long getComparisons() { return comparisons; }

    public static void alloc() { allocations++; }
    public static long getAllocations() { return allocations; }

    public static void enterRecursion() {
        currentDepth++;
        if (currentDepth > maxDepth) maxDepth = currentDepth;
    }

    public static void exitRecursion() {
        currentDepth--;
        if (currentDepth < 0) currentDepth = 0;
    }

    public static int getMaxDepth() { return maxDepth; }

    public static String toCSV(String algo, int n) {
        return algo + "," + n + "," + getTimeNanos() + "," +
                getComparisons() + "," + getAllocations() + "," + getMaxDepth();
    }
}
