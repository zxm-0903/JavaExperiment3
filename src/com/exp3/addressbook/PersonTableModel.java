package com.exp3.addressbook;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class PersonTableModel extends AbstractTableModel {
    private List<Person> persons = new ArrayList<Person>();
    private List<ColumnConfig> columns = new ArrayList<ColumnConfig>();

    public PersonTableModel() {
        columns.add(new ColumnConfig("name", "Name", true));
        columns.add(new ColumnConfig("phone", "Phone", true));
        columns.add(new ColumnConfig("email", "Email", true));

        persons.add(new Person("Zhang San", "13800138000", "zhangsan@example.com"));
        persons.add(new Person("Li Si", "13900139000", "lisi@example.com"));
        persons.add(new Person("Wang Wu", "13700137000", "wangwu@example.com"));
    }

    public void addPerson(Person p) {
        persons.add(p);
        fireTableDataChanged();
    }

    public void insertPerson(int index, Person p) {
        if (index < 0 || index > persons.size()) {
            index = persons.size();
        }
        persons.add(index, p);
        fireTableDataChanged();
    }

    public void removePerson(int row) {
        if (row >= 0 && row < persons.size()) {
            persons.remove(row);
            fireTableDataChanged();
        }
    }

    public Person getPersonAt(int row) {
        return persons.get(row);
    }

    public List<Person> getPersons() {
        return new ArrayList<Person>(persons);
    }

    public void setPersons(List<Person> list) {
        persons.clear();
        persons.addAll(list);
        fireTableDataChanged();
    }

    public int getRowCount() {
        return persons.size();
    }

    public int getColumnCount() {
        return getVisibleColumns().size();
    }

    public String getColumnName(int column) {
        return getVisibleColumns().get(column).getTitle();
    }

    public Object getValueAt(int row, int column) {
        Person p = persons.get(row);
        String key = getVisibleColumns().get(column).getKey();

        if ("name".equals(key)) {
            return p.getName();
        } else if ("phone".equals(key)) {
            return p.getPhone();
        } else {
            return p.getEmail();
        }
    }

    public void setColumnVisible(String key, boolean visible) {
        for (int i = 0; i < columns.size(); i++) {
            if (columns.get(i).getKey().equals(key)) {
                columns.get(i).setVisible(visible);
                break;
            }
        }
        fireTableStructureChanged();
    }

    public int getVisibleColumnCount() {
        return getVisibleColumns().size();
    }

    private List<ColumnConfig> getVisibleColumns() {
        List<ColumnConfig> visible = new ArrayList<ColumnConfig>();
        for (int i = 0; i < columns.size(); i++) {
            if (columns.get(i).isVisible()) {
                visible.add(columns.get(i));
            }
        }
        return visible;
    }
}
