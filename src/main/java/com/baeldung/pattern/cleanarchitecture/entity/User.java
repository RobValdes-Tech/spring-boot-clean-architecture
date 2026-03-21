package com.baeldung.pattern.cleanarchitecture.entity;

public interface User {
    boolean passwordIsValid();
    String getName();
    String getPassword();
}
