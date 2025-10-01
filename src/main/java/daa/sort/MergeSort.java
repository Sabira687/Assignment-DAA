package daa.sort;

import daa.metrics.Metrics;

public class MergeSort {

    private static final int CUTOFF = 32;

    public static void sort(int[] arr, int lo, int hi, Metrics m) {
        int[] aux = new int[arr.length];
        sort(arr, aux, lo, hi - 1, m);
    }

    private static void sort(int[] arr, int[] aux, int lo, int hi, Metrics m) {
        m.enterRecursion();

        if (hi - lo + 1 <= CUTOFF) {
            insertionSort(arr, lo, hi, m);
            m.exitRecursion();
            return;
        }

        int mid = lo + (hi - lo) / 2;
        sort(arr, aux, lo, mid, m);
        sort(arr, aux, mid + 1, hi, m);

        m.incComparisons(); // сравнение arr[mid] <= arr[mid+1]
        if (arr[mid] <= arr[mid + 1]) {
            m.exitRecursion();
            return;
        }

        merge(arr, aux, lo, mid, hi, m);
        m.exitRecursion();
    }

    private static void merge(int[] arr, int[] aux, int lo, int mid, int hi, Metrics m) {
        System.arraycopy(arr, lo, aux, lo, hi - lo + 1);

        int i = lo, j = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if (i > mid) arr[k] = aux[j++];
            else if (j > hi) arr[k] = aux[i++];
            else {
                m.incComparisons();
                if (aux[j] < aux[i]) arr[k] = aux[j++];
                else arr[k] = aux[i++];
            }
        }
    }

    private static void insertionSort(int[] arr, int lo, int hi, Metrics m) {
        for (int i = lo + 1; i <= hi; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= lo) {
                m.incComparisons();
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = key;
        }
    }
}