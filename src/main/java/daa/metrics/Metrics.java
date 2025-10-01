package daa.metrics;

import java.io.FileWriter;
import java.io.IOException;

public class Metrics {
    private long comparisons = 0;
    private long recursionDepth = 0;
    private long currentDepth = 0;

    public void incComparisons() { comparisons++; }

    public void enterRecursion() {
        currentDepth++;
        recursionDepth = Math.max(recursionDepth, currentDepth);
    }

    public void exitRecursion() {
        currentDepth--;
    }

    public long getComparisons() { return comparisons; }
    public long getRecursionDepth() { return recursionDepth; }

    public void reset() {
        comparisons = 0;
        recursionDepth = 0;
        currentDepth = 0;
    }

    public static void writeCsv(String filename, String algo, int n, long time, long comparisons, long depth) {
        try (FileWriter writer = new FileWriter(filename, true)) {
            writer.write(algo + "," + n + "," + time + "," + comparisons + "," + depth + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
