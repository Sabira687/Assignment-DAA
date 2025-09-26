package daa;

import java.util.Arrays;

public class Select {

    public static int select(int[] arr, int k) {
        return quickSelect(arr, 0, arr.length - 1, k);
    }

    private static int quickSelect(int[] arr, int lo, int hi, int k) {
        if (lo == hi) return arr[lo];
        int p = partition(arr, lo, hi);
        int leftSize = p - lo;
        if (k == leftSize) return arr[p];
        else if (k < leftSize) return quickSelect(arr, lo, p - 1, k);
        else return quickSelect(arr, p + 1, hi, k - leftSize - 1);
    }

    private static int partition(int[] arr, int lo, int hi) {
        int pivot = arr[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
            if (arr[j] <= pivot) {
                swap(arr, i++, j);
            }
        }
        swap(arr, i, hi);
        return i;
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 5, 6, 7, 3};
        int k = arr.length / 2;
        int val = Select.select(Arrays.copyOf(arr, arr.length), k);
        System.out.println("k=" + k + " -> " + val);
    }
}