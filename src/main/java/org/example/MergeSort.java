package org.example;

public class MergeSort {
    private static final int CUTOFF = 16;

    public static void sort(int[] a) {
        if (a == null || a.length < 2) return;
        int[] aux = new int[a.length];
        Metrics.alloc();
        sort(a, aux, 0, a.length - 1);
    }

    private static void sort(int[] a, int[] aux, int lo, int hi) {
        if (hi - lo <= CUTOFF) {
            insertionSort(a, lo, hi);
            return;
        }
        int mid = (lo + hi) / 2;
        Metrics.enterRecursion();
        try { sort(a, aux, lo, mid); } finally { Metrics.exitRecursion(); }
        Metrics.enterRecursion();
        try { sort(a, aux, mid + 1, hi); } finally { Metrics.exitRecursion(); }
        merge(a, aux, lo, mid, hi);
    }

    private static void merge(int[] a, int[] aux, int lo, int mid, int hi) {
        for (int k = lo; k <= hi; k++) aux[k] = a[k];
        int i = lo, j = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if (i > mid) a[k] = aux[j++];
            else if (j > hi) a[k] = aux[i++];
            else {
                Metrics.cmp();
                if (aux[j] < aux[i]) a[k] = aux[j++];
                else a[k] = aux[i++];
            }
        }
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
}




