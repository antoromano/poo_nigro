package poo.util2;

import java.util.Arrays;

public class AlgoOrdi {
    public static <T extends Comparable<? super T>> void BubbleSortIte(T[] v) {

    }// bubblesort iterativo

    public static <T extends Comparable<? super T>> void BubbleSortRic(T[] v) {
        {
            for (int index = 0; index < n - 1; index++) {
                if (arr[index] > arr[index + 1]) {
                    swap(arr, index, index + 1);
                }
            }
            if (n - 1 > 1) {
                bubbleSort(arr, n - 1);
            }
        }
    }// bubblesort ricorsivo

    public static <T extends Comparable<? super T>> void SelectionSortIte(T[] v) {
        T h, min;
        int n;
        for (int i = 0; i < v.length; i++) {
            n = i;
            h = v[i];
            min = v[i];
            for (int j = i; j < v.length; j++) {
                if (v[j].compareTo(min) < 0) {
                    min = v[j];
                    n = j;
                }
            }
            v[i] = min;
            v[n] = h;
        }
    }// selectionsort iterativo FATTO

    public static <T extends Comparable<? super T>> void SelectionSortRic(T[] v) {
        SelectionSort(v, 0);
    }// selectionsort ricorsivo //FATTO

    private static <T extends Comparable<? super T>> void SelectionSort(T[] v, int i) {
        if (i >= v.length) {
            return;
        }
        T h = v[i];
        int n = i;
        T min = v[i];
        for (int j = i; j < v.length; j++) {
            if (v[j].compareTo(min) < 0) {
                min = v[j];
                n = j;
            }
        }
        v[i] = min;
        v[n] = h;
        SelectionSort(v, i + 1);
    }

    public static <T extends Comparable<? super T>> void InsertionSortIte(T[] v) {
        T key;
        for (int i = 1; i < v.length; i++) {
            key = v[i];
            int j = i - 1;
            while (j >= 0 && key.compareTo(v[j]) <= 0) {
                v[j + 1] = v[j];
                j--;
            }
            v[j + 1] = key;
        }
    }// InsertionSortIte

    public static <T extends Comparable<? super T>> void InsertionSortRic(T[] v) {
        InsertionSort(v, 1);
    }// InsertionSortRic

    private static <T extends Comparable<? super T>> void InsertionSort(T[] v, int i) {
        if (i >= v.length) {
            return;
        }
        T key = v[i];
        int j = i - 1;
        while (j >= 0 && key.compareTo(v[j]) <= 0) {
            v[j + 1] = v[j];
            j--;
        }
        v[j + 1] = key;
        InsertionSort(v, i + 1);
    }

    public static <T extends Comparable<? super T>> void MergeSortIte(T[] v) {

    }// InsertionSortRic

    public static <T extends Comparable<? super T>> void MergeSortRic(T[] v) {

    }// InsertionSortRic

    public static <T extends Comparable<? super T>> void QuickSortIte(T[] v) {

    }// InsertionSortRic

    public static <T extends Comparable<? super T>> void QuickSortRic(T[] v) {

    }// InsertionSortRic

    public static <T extends Comparable<? super T>> void HeapSortIte(T[] v) {

    }// InsertionSortRic

    public static <T extends Comparable<? super T>> void HeapSortRic(T[] v) {

    }// InsertionSortRic

    public static void main(String[] args) {
        Integer[] v = { 3, 4, 5, 6, 7, 8, 9, 2, 4, 1, 2, 4, 6, 2, 1 };
        System.out.println(Arrays.toString(v));
        InsertionSortRic(v);
        System.out.println(Arrays.toString(v));
    }
}
