package com.baeldung.pattern.cleanarchitecture.interfaceadapters.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.baeldung.pattern.cleanarchitecture.usecase.UserInputBoundary;
import com.baeldung.pattern.cleanarchitecture.usecase.UserListResponseModel;
import com.baeldung.pattern.cleanarchitecture.usecase.UserRequestModel;
import com.baeldung.pattern.cleanarchitecture.usecase.UserResponseModel;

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

        @GetMapping("/user/{login}")
    UserResponseModel getByLogin(@PathVariable String login) {
        return userInput.getByName(login);
    }
    @PutMapping("/user/{login}")
    UserResponseModel update(@PathVariable String login, @RequestBody UserRequestModel requestModel) {
        return userInput.update(login, requestModel);
    }
    @DeleteMapping("/user/{login}")
    UserResponseModel delete(@PathVariable String login) {
        return userInput.deleteByName(login);
    }

}
