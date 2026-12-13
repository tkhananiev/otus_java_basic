## Задание 2

Написать программу, делающую следующее.

1. Из предварительно отсортированного списка (`List`) сформировать двоичное дерево поиска.
2. Написать рекурсивную функцию поиска в сформированном дереве.

Класс должен имплементировать следующий интерфейс.

```java
public interface SearchTree<T> {

    /**
     * @param element to find
     * @return element if exists, otherwise - null
     */
    T find(T element);

    List<T> getSortedList();
}
```
