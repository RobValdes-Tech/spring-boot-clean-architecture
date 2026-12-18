package com.baeldung.pattern.cleanarchitecture.usecase;

public interface UserInputBoundary {
    UserResponseModel create(UserRequestModel requestModel);
    UserListResponseModel listAll();
    UserResponseModel getByName(String name);
    UserResponseModel update(String name, UserRequestModel requestModel);
     UserResponseModel deleteByName(String name);
     
}