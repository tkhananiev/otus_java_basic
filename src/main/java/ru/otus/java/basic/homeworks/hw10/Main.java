package ru.otus.java.basic.homeworks.hw10;

public class Main {
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();

        phoneBook.add("Иванов Иван Иванович", "+7-900-111-22-33");
        phoneBook.add("Иванов Иван Иванович", "+7-900-999-88-77");
        phoneBook.add("Петрова Анна Сергеевна", "+7-901-222-33-44");
        phoneBook.add("Сидоров Алексей Петрович", "+7-902-333-44-55");
        phoneBook.add("Кузнецова Мария Андреевна", "+7-903-444-55-66");
        phoneBook.add("Смирнов Дмитрий Николаевич", "+7-904-555-66-77");
        phoneBook.add("Васильева Елена Викторовна", "+7-905-666-77-88");
        phoneBook.add("Попов Андрей Олегович", "+7-906-777-88-99");
        phoneBook.add("Соколова Наталья Игоревна", "+7-907-888-99-00");
        phoneBook.add("Михайлов Сергей Александрович", "+7-908-111-00-22");
        phoneBook.add("Фёдорова Ольга Дмитриевна", "+7-909-222-11-33");

        System.out.println("----- Phone book -----");
        phoneBook.printPhoneBook();

        System.out.println("----- Find: Иванов Иван Иванович -----");
        System.out.println(phoneBook.find("Иванов Иван Иванович"));

        System.out.println("----- Find: Петрова Анна Сергеевна -----");
        System.out.println(phoneBook.find("Петрова Анна Сергеевна"));

        System.out.println("----- Find: missing -----");
        System.out.println(phoneBook.find("Нет Такого Человека"));

        System.out.println("----- Contains existing -----");
        System.out.println(phoneBook.containsPhoneNumber("+7-900-111-22-33"));

        System.out.println("----- Contains missing -----");
        System.out.println(phoneBook.containsPhoneNumber("+7-000-000-00-00"));
    }
}
