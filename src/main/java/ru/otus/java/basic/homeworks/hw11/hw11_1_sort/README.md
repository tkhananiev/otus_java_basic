# Построение простейшего двоичного дерева и поиск по нему

Домашнее задание к занятию «Построение простейшего двоичного дерева и поиск по нему».

## Цель

Развитие навыков работы со сложными объектами. Практическое применение рекурсии и сортировки, выбора классов для реализации.

## Задание 1

Даны два класса.

```java
public class Person {
    String name;
    Position position;
    Long id;
}

public enum Position {
    MANAGER, DIRECTOR, DRIVER, ENGINEER, SENIOR_MANAGER, DEVELOPER, QA,
    JANITOR, PLUMBER, BRANCH_DIRECTOR, JUNIOR_DEVELOPER
}
```

Написать класс `PersonDataBase`, содержащий список `Person` и имеющий следующие методы, со следующей асимптотической сложностью (методы и конструктор класса `Person` реализовать самостоятельно).

1. `Person findById(Long id)` — найти `Person` по `id`. Сложность `O(1)`.
2. `void add(Person person)` — добавить `Person`. Сложность `O(1)`.
3. `isManager(Person person)`. Сложность `O(1)`. Возвращает `true`, если `Position`: `MANAGER`, `DIRECTOR`, `BRANCH_DIRECTOR` или `SENIOR_MANAGER`.
4. `isEmployee(Long id)`. Сложность `O(1)`. Возвращает `true`, если `Employee` имеет любой другой `Position`.

Написать класс со статическим методом, реализующим сортировку массива.

1. `bubbleSort(int array[])` — методом пузырька.
2. `quickSort(int array[])` — сортировка любым методом со сложностью `O(n * log(n))`.
