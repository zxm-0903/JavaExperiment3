package com.exp3.addressbook;

public class NameValidator implements Validator<Person> {
    public String validate(Person p) {
        if (p.getName() == null || p.getName().trim().length() == 0) {
            return "Name cannot be empty.";
        }
        if (p.getName().length() > 20) {
            return "Name cannot be longer than 20 characters.";
        }
        return null;
    }
}
