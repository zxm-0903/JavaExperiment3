package com.exp3.addressbook;

import javax.swing.*;

public class SystemTheme implements Theme {
    public String getName() {
        return "System";
    }

    public void apply() throws Exception {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
    }
}
