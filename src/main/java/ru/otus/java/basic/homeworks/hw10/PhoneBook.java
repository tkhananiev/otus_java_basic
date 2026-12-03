package ru.otus.java.basic.homeworks.hw10;

import java.util.*;

public class PhoneBook {
    private Map<String, Set<String>> phoneBook = new TreeMap<>();

    public void add(String fullName, String phoneNumber) {
        phoneBook.computeIfAbsent(fullName, k -> new HashSet<>()).add(phoneNumber);
    }

    public Set<String> find(String fullName) {
        Set<String> phoneNumbers = new HashSet<>();  //= phoneBook.get(fullName);
        if (phoneBook.containsKey(fullName)) {
            phoneNumbers.addAll(phoneBook.get(fullName));
        }
        return phoneNumbers;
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
