package com.exp3.addressbook;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class CsvExporter implements Exporter {
    public String getName() {
        return "CSV";
    }

    public String getFileExtension() {
        return ".csv";
    }

    public void export(File file, List<Person> persons) throws IOException {
        CsvUtil.writeCsv(file, persons);
    }
}
