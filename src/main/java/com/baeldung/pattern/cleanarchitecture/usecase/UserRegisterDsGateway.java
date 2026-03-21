package com.baeldung.pattern.cleanarchitecture.usecase;

public interface UserRegisterDsGateway {
    boolean existsByName(String name);
    void save(UserDsRequestModel requestModel);
}
