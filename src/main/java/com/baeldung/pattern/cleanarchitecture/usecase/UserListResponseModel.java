package com.baeldung.pattern.cleanarchitecture.usecase;

import java.util.List;

public class UserListResponseModel {
    private List<UserResponseModel> users;

    public UserListResponseModel(List<UserResponseModel> users) {
        this.users = users;
    }

    public List<UserResponseModel> getUsers() {
        return users;
    }
}
