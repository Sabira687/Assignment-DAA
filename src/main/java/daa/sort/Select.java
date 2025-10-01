package daa.sort;

import daa.metrics.Metrics;

public class Select {

    public static int select(int[] arr, int k, Metrics m) {
        return deterministicSelect(arr, 0, arr.length - 1, k, m);
    }

    private static int deterministicSelect(int[] arr, int lo, int hi, int k, Metrics m) {
        m.enterRecursion();

        while (true) {
            if (lo == hi) {
                m.exitRecursion();
                return arr[lo];
            }

            int pivotValue = medianOfMedians(arr, lo, hi, m);
            int p = partitionInPlace(arr, lo, hi, pivotValue, m);
            int leftSize = p - lo;

            if (k == leftSize) {
                m.exitRecursion();
                return arr[p];
            }

            int leftLen = leftSize;
            int rightLen = hi - p;

            if (k < leftLen) {
                if (leftLen <= rightLen) {
                    int res = deterministicSelect(arr, lo, p - 1, k, m);
                    m.exitRecursion();
                    return res;
                } else {
                    hi = p - 1;
                    continue;
                }
            } else {
                k = k - leftLen - 1;
                if (rightLen < leftLen) {
                    int res = deterministicSelect(arr, p + 1, hi, k, m);
                    m.exitRecursion();
                    return res;
                } else {
                    lo = p + 1;
                    continue;
                }
            }
        }
    }

    private static int partitionInPlace(int[] arr, int lo, int hi, int pivotValue, Metrics m) {
        int pi = lo;
        while (pi <= hi && arr[pi] != pivotValue) pi++;
        if (pi > hi) pi = hi;
        swap(arr, pi, hi);

        int pivot = arr[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
            m.incComparisons();
            if (arr[j] <= pivot) {
                swap(arr, i++, j);
            }
        }
        swap(arr, i, hi);
        return i;
    }

    private static int medianOfMedians(int[] arr, int lo, int hi, Metrics m) {
        int write = lo;
        for (int i = lo; i <= hi; i += 5) {
            int subHi = Math.min(i + 4, hi);
            insertionSort(arr, i, subHi, m);
            int medianIdx = i + (subHi - i) / 2;
            swap(arr, write++, medianIdx);
        }
        int mCount = write - lo;
        return deterministicSelect(arr, lo, lo + mCount - 1, mCount / 2, m);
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
                } else break;
            }
            arr[j + 1] = key;
        }
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}