package ru.otus.java.basic.homeworks.hw11.hw11_2_binaryTree;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class BinarySearchTree<T extends Comparable<T>> implements SearchTree<T> {
    Node<T> root;

    public BinarySearchTree(List<T> list) {
        root = buildBinaryTree(list, 0, list.size() - 1);
    }

    @Override
    public List<T> getSortedList() {
        List<T> result = new ArrayList<>();
        getSortedList(root, result);
        return result;
    }

    private void getSortedList(Node<T> node, List<T> result) {
        if (node == null) return;
        getSortedList(node.getLeftChild(), result);
        result.add(node.getValue());
        getSortedList(node.getRightChild(), result);
    }

    @Override
    public T find(T element) {
        return find(root, element);
    }

    private T find(Node<T> node, T element) {
        if (Objects.isNull(node)) {
            return null;
        }
        if (element.compareTo(node.getValue()) == 0) {
            return node.getValue();
        } else if (element.compareTo(node.getValue()) < 0) {
            return find(node.getLeftChild(), element);
        } else {
            return find(node.getRightChild(), element);
        }
    }


    private Node<T> buildBinaryTree(List<T> list, int left, int right) {
        if (left > right) {
            return null;
        }
        int mid = (left + right) / 2;
        Node<T> leftNode = buildBinaryTree(list, left, mid - 1);
        Node<T> rightNode = buildBinaryTree(list, mid + 1, right);
        return new Node<T>(list.get(mid), leftNode, rightNode);

    }
}
