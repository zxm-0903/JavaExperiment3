package com.exp3.addressbook;

import java.io.*;
import java.util.List;

public class JsonExporter implements Exporter {
    public String getName() {
        return "JSON";
    }

    public String getFileExtension() {
        return ".json";
    }

    public void export(File file, List<Person> persons) throws IOException {
        PrintWriter writer = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file), "UTF-8"));

        writer.println("[");
        for (int i = 0; i < persons.size(); i++) {
            Person p = persons.get(i);
            writer.print("  {");
            writer.print("\"name\":\"" + JsonUtil.escape(p.getName()) + "\", ");
            writer.print("\"phone\":\"" + JsonUtil.escape(p.getPhone()) + "\", ");
            writer.print("\"email\":\"" + JsonUtil.escape(p.getEmail()) + "\"");
            writer.print("}");
            if (i != persons.size() - 1) {
                writer.println(",");
            } else {
                writer.println();
            }
        }
        writer.println("]");

        writer.close();
    }
}
