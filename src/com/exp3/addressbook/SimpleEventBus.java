package com.exp3.addressbook;

import java.util.ArrayList;
import java.util.List;

public class SimpleEventBus {
    private List<AddressBookListener> listeners = new ArrayList<AddressBookListener>();

    public void register(AddressBookListener listener) {
        listeners.add(listener);
    }

    public void publish(AddressBookEvent event) {
        for (int i = 0; i < listeners.size(); i++) {
            listeners.get(i).onEvent(event);
        }
    }
}
