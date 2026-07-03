package com.exp3.addressbook;

import java.io.File;
import java.io.IOException;
import java.util.List;

//CsvPersonRepository 实现 PersonRepository，当前用 CSV 文件保存和加载联系人。
public class CsvPersonRepository implements PersonRepository {
    public void save(File file, List<Person> persons) throws IOException {
        CsvUtil.writeCsv(file, persons);
    }

    public List<Person> load(File file) throws IOException {
        return CsvUtil.readCsv(file);
    }
}
