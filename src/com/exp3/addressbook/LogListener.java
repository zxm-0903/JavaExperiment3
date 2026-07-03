package com.exp3.addressbook;

import javax.swing.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LogListener implements AddressBookListener {
    private JTextArea logArea;

    public LogListener(JTextArea logArea) {
        this.logArea = logArea;
    }

    public void onEvent(AddressBookEvent event) {
        String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
        logArea.append("[" + time + "] " + event.getType());

        if (event.getPerson() != null) {
            logArea.append(" -> " + event.getPerson().getName());
        }

        logArea.append("\n");
    }
}
