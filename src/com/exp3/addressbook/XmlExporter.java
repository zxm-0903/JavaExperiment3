package com.exp3.addressbook;

import java.io.*;
import java.util.List;

public class XmlExporter implements Exporter {
    public String getName() {
        return "XML";
    }

    public String getFileExtension() {
        return ".xml";
    }

    public void export(File file, List<Person> persons) throws IOException {
        PrintWriter writer = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file), "UTF-8"));

        writer.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        writer.println("<persons>");
        for (int i = 0; i < persons.size(); i++) {
            Person p = persons.get(i);
            writer.println("  <person>");
            writer.println("    <name>" + XmlUtil.escape(p.getName()) + "</name>");
            writer.println("    <phone>" + XmlUtil.escape(p.getPhone()) + "</phone>");
            writer.println("    <email>" + XmlUtil.escape(p.getEmail()) + "</email>");
            writer.println("  </person>");
        }
        writer.println("</persons>");

        writer.close();
    }
}
