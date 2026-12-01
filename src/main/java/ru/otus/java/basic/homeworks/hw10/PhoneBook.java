package ru.otus.java.basic.homeworks.hw10;

import java.util.*;

public class PhoneBook {
    private Map<String, Set<String>> phoneBook = new TreeMap<>();

    public PhoneBook() {

    }

    public void add(String fullName, String phoneNumber) {
        if (phoneBook.containsKey(fullName)) {
            phoneBook.get(fullName).add(phoneNumber);
        } else {
            phoneBook.put(fullName, new HashSet<>());
            phoneBook.get(fullName).add(phoneNumber);
        }
    }

    public Set<String> find(String fullName) {
        return phoneBook.getOrDefault(fullName, null);
    }

    public boolean containsPhoneNumber(String phoneNumber) {
        for (Map.Entry<String, Set<String>> entry : phoneBook.entrySet()) {
            if (entry.getValue().contains(phoneNumber)) {
                return true;
            }
        }
        return false;
    }

    public void printPhoneBook() {
        System.out.println("Phone Book:" + phoneBook);
    }
}
