package ru.otus.java.basic.homeworks.hw11.hw11_1_sort;

public class SortArray {
    public static void bubbleSort(int[] arr) {
        int limiter = arr.length - 1;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < limiter - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }

    public static void quickSort(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }

    private static void quickSort(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }
        int part = arrayPartitioning(arr, start, end);
        quickSort(arr, start, part - 1);
        quickSort(arr, part + 1, end);
    }

    private static int arrayPartitioning(int[] arr, int start, int end) {

        int pivot = arr[end];
        int boundary = start;
        int i = start;
        while (i < end) {
            if (arr[i] < pivot) {
                swap(arr, i, boundary);
                boundary++;
            }
            i++;
        }
        swap(arr, boundary, end);
        return boundary;
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

    }

}
