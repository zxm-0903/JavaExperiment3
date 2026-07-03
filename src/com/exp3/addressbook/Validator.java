package com.exp3.addressbook;

public interface Validator<T> {
    String validate(T data);
}
