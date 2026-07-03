package com.exp3.addressbook;

public class ColumnConfig {
    private String key;
    private String title;
    private boolean visible;

    public ColumnConfig(String key, String title, boolean visible) {
        this.key = key;
        this.title = title;
        this.visible = visible;
    }

    public String getKey() {
        return key;
    }

    public String getTitle() {
        return title;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }
}
