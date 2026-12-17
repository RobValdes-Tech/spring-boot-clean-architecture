package com.baeldung.pattern.cleanarchitecture.interfaceadapters.controller;

import com.baeldung.pattern.cleanarchitecture.usecase.UserInputBoundary;
import com.baeldung.pattern.cleanarchitecture.usecase.UserRequestModel;
import com.baeldung.pattern.cleanarchitecture.usecase.UserResponseModel;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.baeldung.pattern.cleanarchitecture.usecase.UserListResponseModel;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class UserRegisterController {

    final UserInputBoundary userInput;

    public UserRegisterController(UserInputBoundary userInput) {
        this.userInput = userInput;
    }

    @PostMapping("/user")
    UserResponseModel create(@RequestBody UserRequestModel requestModel) {
        return userInput.create(requestModel);
    }

    @GetMapping("/user")
    UserListResponseModel list() {
        return userInput.listAll();
    }

}
