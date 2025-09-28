package org.example;



import org.example.Metrics;

public class MergeSort {
    private static final int CUTOFF = 32;

    public static void sort(int[] a, Metrics m) {
        int[] aux = new int[a.length];
        sort(a, aux, 0, a.length - 1, m);
    }

    private static void sort(int[] a, int[] aux, int lo, int hi, Metrics m) {
        m.enterRecursion();
        try {
            if (hi - lo + 1 <= CUTOFF) {
                insertion(a, lo, hi, m);
                return;
            }
            int mid = lo + (hi - lo) / 2;
            sort(a, aux, lo, mid, m);
            sort(a, aux, mid + 1, hi, m);
            if (a[mid] <= a[mid + 1]) return; // already ordered
            merge(a, aux, lo, mid, hi, m);
        } finally {
            m.exitRecursion();
        }
    }

    private static void merge(int[] a, int[] aux, int lo, int mid, int hi, Metrics m) {
        System.arraycopy(a, lo, aux, lo, hi - lo + 1);
        m.incAllocations(hi - lo + 1); // logical allocation cost
        int i = lo, j = mid + 1, k = lo;
        while (i <= mid && j <= hi) {
            m.incComparisons(1);
            if (aux[i] <= aux[j]) a[k++] = aux[i++];
            else a[k++] = aux[j++];
            m.incSwaps(1);
        }
        while (i <= mid) { a[k++] = aux[i++]; m.incSwaps(1); }
        while (j <= hi) { a[k++] = aux[j++]; m.incSwaps(1); }
    }

    private static void insertion(int[] a, int lo, int hi, Metrics m) {
        for (int i = lo + 1; i <= hi; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= lo && a[j] > key) {
                m.incComparisons(1);
                a[j + 1] = a[j];
                j--;
                m.incSwaps(1);
            }
            a[j + 1] = key;
        }
    }
}
