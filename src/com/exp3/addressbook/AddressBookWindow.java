package com.exp3.addressbook;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class AddressBookWindow extends JFrame implements ActionListener {
    private JTable table;
    private PersonTableModel model;

    private JButton addButton;
    private JButton deleteButton;
    private JButton undoButton;
    private JButton saveButton;
    private JButton loadButton;
    private JButton exportButton;

    private JComboBox<String> formatBox;
    private JTextArea logArea;

    private PersonRepository repository;
    private List<Exporter> exporters;
    private List<Validator<Person>> validators;
    private List<Theme> themes;

    private SimpleEventBus eventBus;
    private UndoListener undoListener;
    private File autoSaveFile = new File("address_book_autosave.csv");

    private JCheckBoxMenuItem nameColumnItem;
    private JCheckBoxMenuItem phoneColumnItem;
    private JCheckBoxMenuItem emailColumnItem;

    public AddressBookWindow() {
        setTitle("Address Book - MVC Full Extension");
        setSize(950, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initExtensionObjects();
        initView();
        initEventBus();
    }

    private void initExtensionObjects() {
        repository = new CsvPersonRepository();

        exporters = new ArrayList<Exporter>();
        exporters.add(new CsvExporter());
        exporters.add(new JsonExporter());
        exporters.add(new XmlExporter());

        validators = new ArrayList<Validator<Person>>();
        validators.add(new NameValidator());
        validators.add(new PhoneValidator());
        validators.add(new EmailValidator());

        themes = new ArrayList<Theme>();
        themes.add(new MetalTheme());
        themes.add(new NimbusTheme());
        themes.add(new SystemTheme());

        eventBus = new SimpleEventBus();
        undoListener = new UndoListener();
    }

    private void initView() {
        model = new PersonTableModel();
        table = new JTable(model);
        table.setRowHeight(28);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        addButton = new JButton("Add");
        deleteButton = new JButton("Delete");
        undoButton = new JButton("Undo Delete");
        saveButton = new JButton("Save");
        loadButton = new JButton("Load");
        exportButton = new JButton("Export");

        formatBox = new JComboBox<String>();
        for (int i = 0; i < exporters.size(); i++) {
            formatBox.addItem(exporters.get(i).getName());
        }

        addButton.addActionListener(this);
        deleteButton.addActionListener(this);
        undoButton.addActionListener(this);
        saveButton.addActionListener(this);
        loadButton.addActionListener(this);
        exportButton.addActionListener(this);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(undoButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);
        buttonPanel.add(new JLabel("Export Format:"));
        buttonPanel.add(formatBox);
        buttonPanel.add(exportButton);

        logArea = new JTextArea(8, 80);
        logArea.setEditable(false);

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        splitPane.setTopComponent(new JScrollPane(table));
        splitPane.setBottomComponent(new JScrollPane(logArea));
        splitPane.setResizeWeight(0.75);

        setJMenuBar(createMenuBar());

        add(splitPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JMenuBar createMenuBar() {
        JMenuBar bar = new JMenuBar();

        JMenu themeMenu = new JMenu("Theme");
        for (int i = 0; i < themes.size(); i++) {
            JMenuItem item = new JMenuItem(themes.get(i).getName());
            item.setActionCommand("THEME:" + themes.get(i).getName());
            item.addActionListener(this);
            themeMenu.add(item);
        }

        JMenu columnMenu = new JMenu("Columns");
        nameColumnItem = new JCheckBoxMenuItem("Name", true);
        phoneColumnItem = new JCheckBoxMenuItem("Phone", true);
        emailColumnItem = new JCheckBoxMenuItem("Email", true);

        nameColumnItem.setActionCommand("COLUMN:name");
        phoneColumnItem.setActionCommand("COLUMN:phone");
        emailColumnItem.setActionCommand("COLUMN:email");

        nameColumnItem.addActionListener(this);
        phoneColumnItem.addActionListener(this);
        emailColumnItem.addActionListener(this);

        columnMenu.add(nameColumnItem);
        columnMenu.add(phoneColumnItem);
        columnMenu.add(emailColumnItem);

        JMenu operationMenu = new JMenu("Operation");
        JMenuItem undoItem = new JMenuItem("Undo Last Delete");
        undoItem.setActionCommand("UNDO_MENU");
        undoItem.addActionListener(this);
        operationMenu.add(undoItem);

        bar.add(themeMenu);
        bar.add(columnMenu);
        bar.add(operationMenu);
        return bar;
    }

    private void initEventBus() {
        eventBus.register(new LogListener(logArea));
        eventBus.register(new AutoSaveListener(repository, autoSaveFile));
        eventBus.register(undoListener);
        eventBus.publish(new AddressBookEvent("START", null, -1, model.getPersons()));
    }

    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        String command = e.getActionCommand();

        if (source == addButton) {
            addPerson();
        } else if (source == deleteButton) {
            deletePerson();
        } else if (source == undoButton || "UNDO_MENU".equals(command)) {
            undoDelete();
        } else if (source == saveButton) {
            saveData();
        } else if (source == loadButton) {
            loadData();
        } else if (source == exportButton) {
            exportData();
        } else if (command != null && command.startsWith("COLUMN:")) {
            changeColumn(command.substring("COLUMN:".length()));
        } else if (command != null && command.startsWith("THEME:")) {
            changeTheme(command.substring("THEME:".length()));
        }
    }

    private void addPerson() {
        AddPersonDialog dialog = new AddPersonDialog(this);
        dialog.setVisible(true);

        if (!dialog.isOk()) {
            return;
        }

        Person p = dialog.getPerson();
        String error = validatePerson(p);

        if (error != null) {
            JOptionPane.showMessageDialog(this, error);
            return;
        }

        model.addPerson(p);
        eventBus.publish(new AddressBookEvent("ADD", p, model.getRowCount() - 1, model.getPersons()));
    }

    private String validatePerson(Person p) {
        for (int i = 0; i < validators.size(); i++) {
            String error = validators.get(i).validate(p);
            if (error != null) {
                return error;
            }
        }
        return null;
    }

    private void deletePerson() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row.");
            return;
        }

        int modelRow = table.convertRowIndexToModel(row);
        Person deleted = model.getPersonAt(modelRow);

        model.removePerson(modelRow);
        eventBus.publish(new AddressBookEvent("DELETE", deleted, modelRow, model.getPersons()));
    }

    private void undoDelete() {
        if (!undoListener.canUndo()) {
            JOptionPane.showMessageDialog(this, "No delete operation can be undone.");
            return;
        }

        Person p = undoListener.getLastDeletedPerson();
        int index = undoListener.getLastDeletedIndex();

        model.insertPerson(index, p);
        eventBus.publish(new AddressBookEvent("UNDO", p, index, model.getPersons()));
    }

    private void saveData() {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("address_book.csv"));

        int result = chooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                repository.save(chooser.getSelectedFile(), model.getPersons());
                JOptionPane.showMessageDialog(this, "Save success.");
                eventBus.publish(new AddressBookEvent("SAVE", null, -1, model.getPersons()));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Save failed: " + ex.getMessage());
            }
        }
    }

    private void loadData() {
        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                List<Person> list = repository.load(chooser.getSelectedFile());
                model.setPersons(list);
                JOptionPane.showMessageDialog(this, "Load success.");
                eventBus.publish(new AddressBookEvent("LOAD", null, -1, model.getPersons()));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Load failed: " + ex.getMessage());
            }
        }
    }

    private void exportData() {
        Exporter exporter = findExporter((String) formatBox.getSelectedItem());

        if (exporter == null) {
            JOptionPane.showMessageDialog(this, "Exporter not found.");
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("address_book" + exporter.getFileExtension()));

        int result = chooser.showSaveDialog(this);
        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try {
            exporter.export(chooser.getSelectedFile(), model.getPersons());
            JOptionPane.showMessageDialog(this, "Export success.");
            eventBus.publish(new AddressBookEvent("EXPORT_" + exporter.getName(), null, -1, model.getPersons()));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Export failed: " + ex.getMessage());
        }
    }

    private Exporter findExporter(String name) {
        for (int i = 0; i < exporters.size(); i++) {
            if (exporters.get(i).getName().equals(name)) {
                return exporters.get(i);
            }
        }
        return null;
    }

    private void changeColumn(String columnKey) {
        boolean visible;
        if ("name".equals(columnKey)) {
            visible = nameColumnItem.isSelected();
        } else if ("phone".equals(columnKey)) {
            visible = phoneColumnItem.isSelected();
        } else {
            visible = emailColumnItem.isSelected();
        }

        int count = 0;
        if (nameColumnItem.isSelected()) {
            count++;
        }
        if (phoneColumnItem.isSelected()) {
            count++;
        }
        if (emailColumnItem.isSelected()) {
            count++;
        }

        if (count == 0) {
            JOptionPane.showMessageDialog(this, "At least one column must be visible.");
            if ("name".equals(columnKey)) {
                nameColumnItem.setSelected(true);
            } else if ("phone".equals(columnKey)) {
                phoneColumnItem.setSelected(true);
            } else {
                emailColumnItem.setSelected(true);
            }
            return;
        }

        model.setColumnVisible(columnKey, visible);
        eventBus.publish(new AddressBookEvent("COLUMN_CHANGE", null, -1, model.getPersons()));
    }

    private void changeTheme(String themeName) {
        for (int i = 0; i < themes.size(); i++) {
            Theme theme = themes.get(i);
            if (theme.getName().equals(themeName)) {
                try {
                    theme.apply();
                    SwingUtilities.updateComponentTreeUI(this);
                    eventBus.publish(new AddressBookEvent("THEME_CHANGE_" + themeName, null, -1, model.getPersons()));
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Theme change failed: " + ex.getMessage());
                }
                return;
            }
        }
    }
}
