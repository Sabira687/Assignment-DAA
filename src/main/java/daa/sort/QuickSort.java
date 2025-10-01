package daa.sort;

import daa.metrics.Metrics;
import java.util.Random;

public class QuickSort {
    private static final Random rand = new Random();

    public static void sort(int[] arr, int lo, int hi, Metrics m) {
        while (lo < hi) {
            m.enterRecursion();

            int p = randomizedPartition(arr, lo, hi, m);

            // рекурсия всегда в меньшую часть
            if (p - lo < hi - p) {
                sort(arr, lo, p - 1, m);
                lo = p + 1;
            } else {
                sort(arr, p + 1, hi, m);
                hi = p - 1;
            }

            m.exitRecursion();
        }
    }

    private static int randomizedPartition(int[] arr, int lo, int hi, Metrics m) {
        int pivotIndex = lo + rand.nextInt(hi - lo + 1);
        swap(arr, pivotIndex, hi);
        return partition(arr, lo, hi, m);
    }

    private static int partition(int[] arr, int lo, int hi, Metrics m) {
        int pivot = arr[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
            m.incComparisons();
            if (arr[j] <= pivot) {
                swap(arr, i, j);
                i++;
            }
        }
        swap(arr, i, hi);
        return i;
    }

    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }
}