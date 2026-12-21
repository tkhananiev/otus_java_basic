package ru.otus.java.basic.homeworks.hw11.hw11_1_sort;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        PersonDataBase dataBase = new PersonDataBase();
        Person director = new Person(1L, Position.DIRECTOR, "Anna Petrova");
        Person developer = new Person(2L, Position.DEVELOPER, "Ivan Sokolov");
        Person seniorManager = new Person(3L, Position.SENIOR_MANAGER, "Maria Volkova");
        Person driver = new Person(4L, Position.DRIVER, "Petr Orlov");

        dataBase.add(director);
        dataBase.add(developer);
        dataBase.add(seniorManager);
        dataBase.add(driver);

        System.out.println("----- findById -----");
        System.out.println(dataBase.findById(2L).getName());
        System.out.println(dataBase.findById(99L));

        System.out.println("----- isManager -----");
        System.out.println(director.getName() + ": " + dataBase.isManager(director));
        System.out.println(developer.getName() + ": " + dataBase.isManager(developer));
        System.out.println(seniorManager.getName() + ": " + dataBase.isManager(seniorManager));
        System.out.println(driver.getName() + ": " + dataBase.isManager(driver));

        System.out.println("----- isEmployee -----");
        System.out.println("id 2: " + dataBase.isEmployee(2L));
        System.out.println("id 1: " + dataBase.isEmployee(1L));
        System.out.println("id 4: " + dataBase.isEmployee(4L));
        System.out.println("id 99: " + dataBase.isEmployee(99L));

        System.out.println("----- bubbleSort -----");
        int[] bubble = {1, 7, 4, 9, 2, 5};
        System.out.println(Arrays.toString(bubble));
        SortArray.bubbleSort(bubble);
        System.out.println(Arrays.toString(bubble));

        System.out.println("----- quickSort -----");
        int[] quick = {5, 4, 3, 2, 1};
        System.out.println(Arrays.toString(quick));
        SortArray.quickSort(quick);
        System.out.println(Arrays.toString(quick));
    }
}
