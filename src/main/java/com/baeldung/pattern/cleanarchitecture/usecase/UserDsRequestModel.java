package com.baeldung.pattern.cleanarchitecture.usecase;

import java.time.LocalDateTime;

public class UserDsRequestModel {

    private String name;
    private String password;
    private LocalDateTime creationTime;

    public UserDsRequestModel(String name, String password, LocalDateTime creationTime) {
        this.name = name;
        this.password = password;
        this.creationTime = creationTime;
    }

    public String getName() { return name; }
    public String getPassword() { return password; }
    public LocalDateTime getCreationTime() { return creationTime; }
}
