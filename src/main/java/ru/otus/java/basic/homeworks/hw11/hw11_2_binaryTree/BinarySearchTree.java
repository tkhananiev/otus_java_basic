package ru.otus.java.basic.homeworks.hw11.hw11_2_binaryTree;

import java.util.List;
import java.util.Objects;

public class BinarySearchTree<T extends Comparable<T>> implements SearchTree<T> {
    Node<T> root;

    @Override
    public List<T> getSortedList() {

        return null;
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

    public BinarySearchTree(List<T> list) {
        root = buildBinaryTree(list, 0, list.size() - 1);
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

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof BinarySearchTree<?> that)) return false;
        return Objects.equals(root, that.root);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(root);
    }
}
