package com.baeldung.pattern.cleanarchitecture.interfaceadapters.dataaccess;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "db_users") // <-- Cambia "user" por "db_users"
public class UserDataMapper {

    @Id
    private String name;
    private String password;
    private LocalDateTime creationTime;

    public UserDataMapper() {}

    public UserDataMapper(String name, String password, LocalDateTime creationTime) {
        this.name = name;
        this.password = password;
        this.creationTime = creationTime;
    }

    public String getName() { return name; }
    public String getPassword() { return password; }
    public LocalDateTime getCreationTime() { return creationTime; }
}
