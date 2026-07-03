package com.exp3.addressbook;

import java.io.File;
import java.io.IOException;

public class AutoSaveListener implements AddressBookListener {
    private PersonRepository repository;
    private File file;

    public AutoSaveListener(PersonRepository repository, File file) {
        this.repository = repository;
        this.file = file;
    }

    public void onEvent(AddressBookEvent event) {
        if ("ADD".equals(event.getType()) || "DELETE".equals(event.getType()) || "UNDO".equals(event.getType())) {
            try {
                repository.save(file, event.getCurrentPersons());
            } catch (IOException ex) {
                System.out.println("Auto save failed: " + ex.getMessage());
            }
        }
    }
}
