package ru.otus.java.basic.homeworks.hw11.hw11_2_binaryTree;

import java.util.List;

public interface SearchTree<T> {

    /**
     * @param element to find
     * @return element if exists, otherwise - null
     */
    T find(T element);

    List<T> getSortedList();
}