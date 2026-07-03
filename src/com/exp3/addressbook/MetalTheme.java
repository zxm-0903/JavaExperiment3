package com.exp3.addressbook;

import javax.swing.*;

public class MetalTheme implements Theme {
    public String getName() {
        return "Metal";
    }

    public void apply() throws Exception {
        UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
    }
}
