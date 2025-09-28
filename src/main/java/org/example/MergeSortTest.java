package org.example;

import org.junit.jupiter.api.Test;
import org.example.Metrics;
import org.example.MergeSort;
import static org.junit.jupiter.api.Assertions.*;

public class MergeSortTest {
    @Test
    void sortsCorrectly() {
        int[] a = {5,2,9,1,5,6};
        Metrics m = new Metrics();
        MergeSort.sort(a, m);
        assertArrayEquals(new int[]{1,2,5,5,6,9}, a);
    }
}
