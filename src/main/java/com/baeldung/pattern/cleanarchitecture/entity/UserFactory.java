package com.baeldung.pattern.cleanarchitecture.entity;

public interface UserFactory {
    User create(String name, String password);
}
