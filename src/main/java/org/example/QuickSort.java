package org.example;

import org.example.Metrics;
import org.example.Shuffle;
import org.example.Partition;

import java.util.concurrent.ThreadLocalRandom;

public class QuickSort {
    private static final int CUTOFF = 16;

    public static void sort(int[] a, Metrics m) {
        Shuffle.shuffle(a);
        sort(a, 0, a.length - 1, m);
    }

    private static void sort(int[] a, int lo, int hi, Metrics m) {
        m.enterRecursion();
        try {
            if (lo >= hi) return;
            if (hi - lo + 1 <= CUTOFF) {
                insertion(a, lo, hi, m);
                return;
            }
            int pivotIndex = ThreadLocalRandom.current().nextInt(lo, hi + 1);
            int p = Partition.partition(a, lo, hi, pivotIndex);
            // recurse smaller side first
            if (p - lo < hi - p) {
                sort(a, lo, p - 1, m);
                sort(a, p + 1, hi, m);
            } else {
                sort(a, p + 1, hi, m);
                sort(a, lo, p - 1, m);
            }
        } finally {
            m.exitRecursion();
        }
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
