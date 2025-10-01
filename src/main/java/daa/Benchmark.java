package daa;

import daa.metrics.Metrics;
import daa.sort.MergeSort;
import daa.sort.QuickSort;
import daa.sort.Select;
import daa.geometry.Closest;

import java.util.Random;

public class Benchmark {
    public static void main(String[] args) {
        Metrics m = new Metrics();
        Random rnd = new Random();
        int n = 10000;

        // массив для сортировки
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = rnd.nextInt();

        // --- MergeSort ---
        m.reset();
        long start = System.nanoTime();
        MergeSort.sort(arr.clone(), 0, arr.length, m);
        long time = System.nanoTime() - start;
        Metrics.writeCsv("results.csv", "mergesort", n, time, m.getComparisons(), m.getRecursionDepth());

        // --- QuickSort ---
        m.reset();
        start = System.nanoTime();
        QuickSort.sort(arr.clone(), 0, arr.length - 1, m);
        time = System.nanoTime() - start;
        Metrics.writeCsv("results.csv", "quicksort", n, time, m.getComparisons(), m.getRecursionDepth());

        // --- Select (k-th element) ---
        int k = n / 2;
        m.reset();
        start = System.nanoTime();
        int kth = Select.select(arr.clone(), k, m);
        time = System.nanoTime() - start;
        Metrics.writeCsv("results.csv", "select", n, time, m.getComparisons(), m.getRecursionDepth());
        System.out.println("Select result for k=" + k + " -> " + kth);

        // --- Closest Pair of Points ---
        Closest.Point[] points = new Closest.Point[n];
        for (int i = 0; i < n; i++) {
            points[i] = new Closest.Point(rnd.nextDouble(), rnd.nextDouble());
        }
        m.reset();
        start = System.nanoTime();
        double closest = Closest.closestPair(points, m);
        time = System.nanoTime() - start;
        Metrics.writeCsv("results.csv", "closestpair", n, time, m.getComparisons(), m.getRecursionDepth());
        System.out.println("Closest pair distance = " + closest);
    }
}