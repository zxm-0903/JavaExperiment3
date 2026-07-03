package com.exp3.addressbook;

import java.util.List;

public class AddressBookEvent {
    private String type;
    private Person person;
    private int rowIndex;
    private List<Person> currentPersons;

    public AddressBookEvent(String type, Person person, int rowIndex, List<Person> currentPersons) {
        this.type = type;
        this.person = person;
        this.rowIndex = rowIndex;
        this.currentPersons = currentPersons;
    }

    public String getType() {
        return type;
    }

    public Person getPerson() {
        return person;
    }

    public int getRowIndex() {
        return rowIndex;
    }

    public List<Person> getCurrentPersons() {
        return currentPersons;
    }
}
