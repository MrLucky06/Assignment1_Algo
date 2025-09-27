package org.example;
import java.util.Arrays;

public class DeterministicSelect {
    public static int select(int[] a, int k) {
        if (a == null || k < 0 || k >= a.length) throw new IllegalArgumentException();
        Metrics.enterRecursion();
        try { return selectIter(a, 0, a.length - 1, k); }
        finally { Metrics.exitRecursion(); }
    }

    private static int selectIter(int[] a, int lo, int hi, int k) {
        while (true) {
            if (lo == hi) return a[lo];
            int pivot = medianOfMedians(a, lo, hi);
            int pivotIndex = partition(a, lo, hi, pivot);
            if (k == pivotIndex) return a[k];
            else if (k < pivotIndex) hi = pivotIndex - 1;
            else lo = pivotIndex + 1;
        }
    }

    private static int partition(int[] a, int lo, int hi, int pivot) {
        int pivotIdx = lo;
        for (int i = lo; i <= hi; i++) {
            Metrics.cmp();
            if (a[i] == pivot) { pivotIdx = i; break; }
        }
        swap(a, pivotIdx, hi);
        int store = lo;
        for (int i = lo; i < hi; i++) {
            Metrics.cmp();
            if (a[i] < pivot) {
                swap(a, store, i);
                store++;
            }
        }
        swap(a, store, hi);
        return store;
    }

    private static int medianOfMedians(int[] a, int lo, int hi) {
        int n = hi - lo + 1;
        if (n <= 5) {
            Arrays.sort(a, lo, hi + 1);
            return a[lo + n / 2];
        }
        int numMedians = (n + 4) / 5;
        int[] medians = new int[numMedians];
        Metrics.alloc();
        for (int i = 0; i < numMedians; i++) {
            int subLo = lo + i * 5;
            int subHi = Math.min(subLo + 4, hi);
            Arrays.sort(a, subLo, subHi + 1);
            medians[i] = a[subLo + (subHi - subLo) / 2];
        }
        Metrics.enterRecursion();
        try { return medianOfMedians(medians, 0, numMedians - 1); }
        finally { Metrics.exitRecursion(); }
    }

    private static void swap(int[] a, int i, int j) {
        if (i == j) return;
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }
}
