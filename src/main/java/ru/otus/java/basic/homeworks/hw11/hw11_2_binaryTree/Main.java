package ru.otus.java.basic.homeworks.hw11.hw11_2_binaryTree;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 3, 5, 7, 9, 11, 13);
        BinarySearchTree<Integer> tree = new BinarySearchTree<>(numbers);

        System.out.println("----- find -----");
        System.out.println("5 -> " + tree.find(5));
        System.out.println("1 -> " + tree.find(1));
        System.out.println("13 -> " + tree.find(13));
        System.out.println("8 -> " + tree.find(8));

        System.out.println("----- getSortedList -----");
        System.out.println(tree.getSortedList());
    }
}
