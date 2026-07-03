package com.exp3.addressbook;

public class PhoneValidator implements Validator<Person> {
    public String validate(Person p) {
        if (p.getPhone() == null || p.getPhone().trim().length() == 0) {
            return "Phone cannot be empty.";
        }
        if (!p.getPhone().matches("\\d{11}")) {
            return "Phone must be 11 digits.";
        }
        return null;
    }
}
