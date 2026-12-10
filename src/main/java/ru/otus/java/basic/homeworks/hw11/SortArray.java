package ru.otus.java.basic.homeworks.hw11;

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
}
