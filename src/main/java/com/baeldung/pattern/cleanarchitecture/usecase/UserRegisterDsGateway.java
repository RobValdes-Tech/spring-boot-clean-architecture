package com.baeldung.pattern.cleanarchitecture.usecase;

import java.util.List;
import java.util.Optional;



public interface UserRegisterDsGateway {
    boolean existsByName(String name);
    void save(UserDsRequestModel requestModel);
    List<UserDsRequestModel> findAllUsers();
    Optional<UserDsRequestModel> findByName(String name);
    void update(UserDsRequestModel requestModel);
    void deleteByName(String name);
}

