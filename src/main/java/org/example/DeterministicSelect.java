package org.example;

import org.example.Metrics;
import org.example.Partition;

import java.util.Arrays;

public class DeterministicSelect {
    public static int select(int[] a, int k, Metrics m) {
        return select(a, 0, a.length - 1, k, m);
    }

    private static int select(int[] a, int lo, int hi, int k, Metrics m) {
        m.enterRecursion();
        try {
            while (true) {
                if (lo == hi) return a[lo];
                int pivotIndex = medianOfMedians(a, lo, hi, m);
                pivotIndex = Partition.partition(a, lo, hi, pivotIndex);
                int rank = pivotIndex - lo;
                if (k == rank) return a[pivotIndex];
                else if (k < rank) hi = pivotIndex - 1;
                else {
                    k = k - rank - 1;
                    lo = pivotIndex + 1;
                }
            }
        } finally {
            m.exitRecursion();
        }
    }

    private static int medianOfMedians(int[] a, int lo, int hi, Metrics m) {
        int n = hi - lo + 1;
        if (n <= 5) {
            Arrays.sort(a, lo, hi + 1);
            return lo + n / 2;
        }
        int numMeds = (n + 4) / 5;
        for (int i = 0; i < numMeds; i++) {
            int subLo = lo + i * 5;
            int subHi = Math.min(subLo + 4, hi);
            Arrays.sort(a, subLo, subHi + 1);
            int medianIdx = subLo + (subHi - subLo) / 2;
            swap(a, lo + i, medianIdx);
            m.incSwaps(1);
        }
        return medianOfMedians(a, lo, lo + numMeds - 1, m);
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }
}
