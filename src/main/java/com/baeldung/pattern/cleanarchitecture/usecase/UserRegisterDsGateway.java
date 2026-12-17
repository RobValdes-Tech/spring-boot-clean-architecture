package com.baeldung.pattern.cleanarchitecture.usecase;

import java.util.List;

public interface UserRegisterDsGateway {
    boolean existsByName(String name);
    void save(UserDsRequestModel requestModel);
    List<UserDsRequestModel> findAllUsers();
}
