package org.example;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

public class AlgorithmsTest {

    private int[] randomArray(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = (int) (Math.random() * 10000);
        return arr;
    }

    @Test
    void testMergeSortCorrectness() {
        for (int n : new int[]{10, 100, 1000}) {
            int[] arr = randomArray(n);
            int[] copy = arr.clone();
            MergeSort.sort(arr);
            Arrays.sort(copy);
            assertArrayEquals(copy, arr);
        }
    }

    @Test
    void testQuickSortCorrectnessAndDepth() {
        for (int n : new int[]{10, 100, 1000}) {
            Metrics.reset();
            int[] arr = randomArray(n);
            int[] copy = arr.clone();
            QuickSort.sort(arr);
            Arrays.sort(copy);
            assertArrayEquals(copy, arr);
            assertTrue(Metrics.getMaxDepth() <= 2 * (int) (Math.log(n) / Math.log(2)) + 10);
        }
    }

    @Test
    void testDeterministicSelect() {
        for (int n : new int[]{10, 50, 100}) {
            int[] arr = randomArray(n);
            int k = n / 2;
            int expected = Arrays.stream(arr).sorted().toArray()[k];
            int result = DeterministicSelect.select(arr.clone(), k);
            assertEquals(expected, result);
        }
    }

    @Test
    void testClosestPair() {
        for (int n : new int[]{5, 10, 20}) {
            ClosestPair.Point[] points = new ClosestPair.Point[n];
            for (int i = 0; i < n; i++)
                points[i] = new ClosestPair.Point(Math.random(), Math.random());

            ClosestPair.Result fast = ClosestPair.findClosest(points);

            double minDist = Double.POSITIVE_INFINITY;
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    double dx = points[i].x - points[j].x;
                    double dy = points[i].y - points[j].y;
                    double d = Math.hypot(dx, dy);
                    if (d < minDist) minDist = d;
                }
            }
            assertEquals(minDist, fast.dist, 1e-9);
        }
    }
}
