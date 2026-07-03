package com.exp3.addressbook;

public class UndoListener implements AddressBookListener {
    private Person lastDeletedPerson;
    private int lastDeletedIndex = -1;

    public void onEvent(AddressBookEvent event) {
        if ("DELETE".equals(event.getType())) {
            lastDeletedPerson = event.getPerson();
            lastDeletedIndex = event.getRowIndex();
        } else if ("UNDO".equals(event.getType()) || "LOAD".equals(event.getType())) {
            lastDeletedPerson = null;
            lastDeletedIndex = -1;
        }
    }

    public boolean canUndo() {
        return lastDeletedPerson != null;
    }

    public Person getLastDeletedPerson() {
        return lastDeletedPerson;
    }

    public int getLastDeletedIndex() {
        return lastDeletedIndex;
    }
}
