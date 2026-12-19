package ru.otus.java.basic.homeworks.hw11.hw11_1_sort;

import java.util.HashMap;
import java.util.Map;

public class PersonDataBase {
    private Map<Long, Person> people;

    public PersonDataBase() {
        people = new HashMap<>();
    }

    public Person findById(Long id) {
        return people.get(id);
    }

    public void add(Person person) {
        people.put(person.getId(), person);
    }

    public boolean isManager(Person person) {
        return switch (person.getPosition()) {
            case MANAGER, BRANCH_DIRECTOR, DIRECTOR, SENIOR_MANAGER -> true;
            default -> false;
        };
    }

    public boolean isEmployee(Long id) {
        if (!people.containsKey(id)) {
            return false;
        }
        return !isManager(findById(id));
    }
}
