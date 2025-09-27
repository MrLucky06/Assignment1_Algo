package org.example;
import java.util.Random;

public class QuickSort {
    private static final Random rand = new Random();
    private static final int CUTOFF = 16;

    public static void sort(int[] a) {
        if (a == null || a.length < 2) return;
        sort(a, 0, a.length - 1);
    }

    private static void sort(int[] a, int lo, int hi) {
        while (lo < hi) {
            if (hi - lo + 1 <= CUTOFF) {
                insertionSort(a, lo, hi);
                return;
            }
            int p = partition(a, lo, hi);
            if (p - lo < hi - p) {
                Metrics.enterRecursion();
                try { sort(a, lo, p - 1); } finally { Metrics.exitRecursion(); }
                lo = p + 1;
            } else {
                Metrics.enterRecursion();
                try { sort(a, p + 1, hi); } finally { Metrics.exitRecursion(); }
                hi = p - 1;
            }
        }
    }

    private static int partition(int[] a, int lo, int hi) {
        int pivotIndex = lo + rand.nextInt(hi - lo + 1);
        swap(a, pivotIndex, hi);
        int pivot = a[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
            Metrics.cmp();
            if (a[j] <= pivot) {
                swap(a, i, j);
                i++;
            }
        }
        swap(a, i, hi);
        return i;
    }

    private static void insertionSort(int[] a, int lo, int hi) {
        for (int i = lo + 1; i <= hi; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= lo) {
                Metrics.cmp();
                if (a[j] > key) {
                    a[j + 1] = a[j];
                    j--;
                } else break;
            }
            a[j + 1] = key;
        }
    }

    private static void swap(int[] a, int i, int j) {
        if (i == j) return;
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }
}

