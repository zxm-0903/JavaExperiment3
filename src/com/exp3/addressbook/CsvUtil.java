package com.exp3.addressbook;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CsvUtil {
    public static void writeCsv(File file, List<Person> persons) throws IOException {
        PrintWriter writer = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file), "UTF-8"));
        writer.println("Name,Phone,Email");

        for (int i = 0; i < persons.size(); i++) {
            Person p = persons.get(i);
            writer.println(escape(p.getName()) + "," + escape(p.getPhone()) + "," + escape(p.getEmail()));
        }

        writer.close();
    }

    public static List<Person> readCsv(File file) throws IOException {
        List<Person> list = new ArrayList<Person>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"));

        String line = reader.readLine(); // skip header
        while ((line = reader.readLine()) != null) {
            String[] arr = parseCsvLine(line);
            if (arr.length >= 3) {
                list.add(new Person(arr[0], arr[1], arr[2]));
            }
        }

        reader.close();
        return list;
    }

    private static String escape(String text) {
        if (text == null) {
            return "";
        }
        if (text.indexOf(",") >= 0 || text.indexOf("\"") >= 0 || text.indexOf("\n") >= 0) {
            return "\"" + text.replace("\"", "\"\"") + "\"";
        }
        return text;
    }

    private static String[] parseCsvLine(String line) {
        List<String> result = new ArrayList<String>();
        StringBuilder sb = new StringBuilder();
        boolean inQuote = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == '"') {
                if (inQuote && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    sb.append('"');
                    i++;
                } else {
                    inQuote = !inQuote;
                }
            } else if (c == ',' && !inQuote) {
                result.add(sb.toString());
                sb.setLength(0);
            } else {
                sb.append(c);
            }
        }

        result.add(sb.toString());
        return result.toArray(new String[result.size()]);
    }
}
