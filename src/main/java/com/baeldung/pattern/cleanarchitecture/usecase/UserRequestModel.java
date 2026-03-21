package com.baeldung.pattern.cleanarchitecture.usecase;

public class UserRequestModel {

    private String login;
    private String password;

    public UserRequestModel(String login, String password) {
        this.login = login;
        this.password = password;
    }

    public String getName() {
        return login;
    }

    public void setName(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
