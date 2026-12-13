package ru.otus.java.basic.homeworks.hw11;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 7, 4, 9, 2, 5};

        SortArray.quickSort(arr);
        System.out.println(Arrays.toString(arr));

    }
}
