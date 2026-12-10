package ru.otus.java.basic.homeworks.hw11;

import java.util.HashMap;
import java.util.Map;

public class PersonDataBase {
    private Map<Long, Person> people;

    public PersonDataBase() {
        people = new HashMap<>();
    }

    public Person findById(Long id) {
        return people.getOrDefault(id, null);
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
        return !isManager(findById(id));
    }

//    public void personToMap(List<Person> people) {
//        Map<Long, Person> peopleToMap = new HashMap<>();
//        for (Person person : people) {
//            peopleToMap.put(person.getId(), person);
//        }
//        //return peopleToMap;
//    }
}
