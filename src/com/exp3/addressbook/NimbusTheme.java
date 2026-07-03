package com.exp3.addressbook;

import javax.swing.*;

public class NimbusTheme implements Theme {
    public String getName() {
        return "Nimbus";
    }

    public void apply() throws Exception {
        UIManager.LookAndFeelInfo[] infos = UIManager.getInstalledLookAndFeels();
        for (int i = 0; i < infos.length; i++) {
            if ("Nimbus".equals(infos[i].getName())) {
                UIManager.setLookAndFeel(infos[i].getClassName());
                return;
            }
        }
        throw new Exception("Nimbus theme is not available.");
    }
}
