package org.example;

import org.example.Metrics;
import org.example.CSVWriter;
import org.example.MergeSort;
import org.example.QuickSort;
import org.example.DeterministicSelect;

import java.util.concurrent.ThreadLocalRandom;

public class Main {
    public static void main(String[] args) throws Exception {
        // Создаем CSV writer (файл появится в корне проекта)
        CSVWriter csv = new CSVWriter("results.csv");

        // Размеры массивов для тестов
        int[] sizes = new int[]{1000, 5000, 10000, 20000, 50000};
        int repeats = 3; // сколько раз повторить каждый тест

        for (int n : sizes) {
            for (int r = 0; r < repeats; r++) {
                int[] base = randomArray(n);

                // MergeSort
                Metrics m = new Metrics();
                int[] arr = base.clone();
                long t0 = System.nanoTime();
                MergeSort.sort(arr, m);
                long t1 = System.nanoTime();
                csv.write("mergesort", n, (t1 - t0) / 1_000_000, m);

                // QuickSort
                m = new Metrics();
                arr = base.clone();
                t0 = System.nanoTime();
                QuickSort.sort(arr, m);
                t1 = System.nanoTime();
                csv.write("quicksort", n, (t1 - t0) / 1_000_000, m);

                // Deterministic Select (ищем медиану)
                m = new Metrics();
                arr = base.clone();
                t0 = System.nanoTime();
                int median = DeterministicSelect.select(arr, arr.length / 2, m);
                t1 = System.nanoTime();
                csv.write("select-mom5", n, (t1 - t0) / 1_000_000, m);

                // Просто чтобы не было warning про "unused variable"
                if (median == Integer.MIN_VALUE) {
                    System.out.println("Impossible :)");
                }
            }
        }

        System.out.println("✅ Тесты завершены. Результаты в results.csv");
    }

    // Генерация случайного массива
    private static int[] randomArray(int n) {
        int[] a = new int[n];
        ThreadLocalRandom rnd = ThreadLocalRandom.current();
        for (int i = 0; i < n; i++) {
            a[i] = rnd.nextInt();
        }
        return a;
    }
}
