package daa;

import daa.metrics.Metrics;
import daa.sort.MergeSort;
import daa.sort.QuickSort;
import daa.sort.Select;
import daa.geometry.Closest;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class AlgoTests {

    @Test
    public void testMergeSortCorrectness() {
        int[] arr = {5, 3, 8, 1, 2};
        Metrics m = new Metrics();
        MergeSort.sort(arr, 0, arr.length, m);
        assertTrue(isSorted(arr));
    }

    @Test
    public void testQuickSortCorrectness() {
        int[] arr = {9, -1, 4, 7, 2};
        Metrics m = new Metrics();
        QuickSort.sort(arr, 0, arr.length, m);
        assertTrue(isSorted(arr));
    }

    @Test
    public void testSelectCorrectness() {
        Random rnd = new Random();
        for (int t = 0; t < 100; t++) {
            int[] arr = rnd.ints(50, 0, 100).toArray();
            int k = rnd.nextInt(arr.length);
            int expected = Arrays.stream(arr).sorted().toArray()[k];
            Metrics m = new Metrics();
            int actual = Select.select(arr.clone(), k, m);
            assertEquals(expected, actual);
        }
    }

    @Test
    public void testClosestPairSmallN() {
        Closest.Point[] points = {
                new Closest.Point(0, 0),
                new Closest.Point(1, 1),
                new Closest.Point(2, 2),
                new Closest.Point(5, 5)
        };

        double expected = Math.sqrt(2);
        Metrics m = new Metrics();
        double result = Closest.closestPair(points, m);
        assertEquals(expected, result, 1e-6);
    }

    private boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++)
            if (arr[i-1] > arr[i]) return false;
        return true;
    }
}