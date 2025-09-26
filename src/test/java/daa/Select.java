package daa;

import java.util.Arrays;

public class Select {

    public static int select(int[] arr, int k) {
        return deterministicSelect(arr, 0, arr.length - 1, k);
    }

    private static int deterministicSelect(int[] arr, int lo, int hi, int k) {
        while (true) {
            if (lo == hi) return arr[lo];

            int pivotValue = medianOfMedians(arr, lo, hi);
            int p = partitionInPlace(arr, lo, hi, pivotValue);
            int leftSize = p - lo;

            if (k == leftSize) return arr[p];

            int leftLen = leftSize;
            int rightLen = hi - p;

            if (k < leftLen) {
                if (leftLen <= rightLen) {
                    return deterministicSelect(arr, lo, p - 1, k);
                } else {
                    hi = p - 1;
                    continue;
                }
            } else {
                k = k - leftLen - 1;
                if (rightLen < leftLen) {
                    return deterministicSelect(arr, p + 1, hi, k);
                } else {
                    lo = p + 1;
                    continue;
                }
            }
        }
    }

    private static int partitionInPlace(int[] arr, int lo, int hi, int pivotValue) {
        int pi = lo;
        while (pi <= hi && arr[pi] != pivotValue) pi++;
        if (pi > hi) pi = hi;
        swap(arr, pi, hi);

        int pivot = arr[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
            if (arr[j] <= pivot) swap(arr, i++, j);
        }
        swap(arr, i, hi);
        return i;
    }

    private static int medianOfMedians(int[] arr, int lo, int hi) {
        int write = lo;
        for (int i = lo; i <= hi; i += 5) {
            int subHi = Math.min(i + 4, hi);
            insertionSort(arr, i, subHi);
            int medianIdx = i + (subHi - i) / 2;
            swap(arr, write++, medianIdx);
        }
        int mCount = write - lo;
        return deterministicSelect(arr, lo, lo + mCount - 1, mCount / 2);
    }

    private static void insertionSort(int[] arr, int lo, int hi) {
        for (int i = lo + 1; i <= hi; i++) {
            int key = arr[i], j = i - 1;
            while (j >= lo && arr[j] > key) { arr[j + 1] = arr[j]; j--; }
            arr[j + 1] = key;
        }
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 5, 6, 7, 3};
        int k = arr.length / 2;
        int val = Select.select(Arrays.copyOf(arr, arr.length), k);
        System.out.println("k = " + k + " -> " + val);
    }
}