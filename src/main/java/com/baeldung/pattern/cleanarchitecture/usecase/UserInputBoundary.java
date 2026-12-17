package com.baeldung.pattern.cleanarchitecture.usecase;

public interface UserInputBoundary {
    UserResponseModel create(UserRequestModel requestModel);
    UserListResponseModel listAll();
}
