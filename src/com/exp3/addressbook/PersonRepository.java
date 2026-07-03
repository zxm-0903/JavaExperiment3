package com.exp3.addressbook;

import java.io.File;
import java.io.IOException;
import java.util.List;

//数据持久化接口，规定所有持久化方式都必须有保存和加载功能。
public interface PersonRepository {
    void save(File file, List<Person> persons) throws IOException;

    List<Person> load(File file) throws IOException;
}
