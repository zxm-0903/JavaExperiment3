package com.exp3.addressbook;

import java.io.File;
import java.io.IOException;
import java.util.List;

public interface Exporter {
    String getName();

    String getFileExtension();

    void export(File file, List<Person> persons) throws IOException;
}
