package com.exp3.addressbook;

public class EmailValidator implements Validator<Person> {
    public String validate(Person p) {
        if (p.getEmail() == null || p.getEmail().trim().length() == 0) {
            return "Email cannot be empty.";
        }
        if (!p.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            return "Email format is wrong.";
        }
        return null;
    }
}
