package ru.otus.java.basic.homeworks.hw11.hw11_1_sort;

public class Person {
    private final String name;
    private Position position;
    private final Long id;

    public Person(Long id, Position position, String name) {
        this.id = id;
        this.position = position;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Position getPosition() {
        return position;
    }

    public Long getId() {
        return id;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}
