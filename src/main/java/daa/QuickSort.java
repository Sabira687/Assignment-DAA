package daa;

import java.util.Arrays;
import java.util.Random;

public class QuickSort {
    private static final Random rand = new Random();

    public static void sort(int[] arr) {
        sort(arr, 0, arr.length - 1);
    }

    private static void sort(int[] arr, int lo, int hi) {
        while (lo < hi) {
            int p = randomizedPartition(arr, lo, hi);
            if (p - lo < hi - p) {
                sort(arr, lo, p - 1);
                lo = p + 1;
            } else {
                sort(arr, p + 1, hi);
                hi = p - 1;
            }
        }
    }

    private static int randomizedPartition(int[] arr, int lo, int hi) {
        int pivotIndex = lo + rand.nextInt(hi - lo + 1);
        swap(arr, pivotIndex, hi);
        return partition(arr, lo, hi);
    }

    private static int partition(int[] arr, int lo, int hi) {
        int pivot = arr[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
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

    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 5, 6, 7, 3};
        QuickSort.sort(arr);
        System.out.println(Arrays.toString(arr));
    }
}