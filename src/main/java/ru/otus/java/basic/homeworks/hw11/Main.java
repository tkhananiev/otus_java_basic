package ru.otus.java.basic.homeworks.hw11;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] arr = new int[]{9, 1, 10, 4, 89, 6, 5, 8, 7, 3};
        SortArray.bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
