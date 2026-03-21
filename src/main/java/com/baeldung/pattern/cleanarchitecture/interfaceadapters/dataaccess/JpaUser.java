package com.baeldung.pattern.cleanarchitecture.interfaceadapters.dataaccess;

import com.baeldung.pattern.cleanarchitecture.usecase.UserDsRequestModel;
import com.baeldung.pattern.cleanarchitecture.usecase.UserRegisterDsGateway;

public class JpaUser implements UserRegisterDsGateway {

    final JpaUserRepository repository;

    public JpaUser(JpaUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean existsByName(String name) {
        return repository.existsById(name);
    }

    @Override
    public void save(UserDsRequestModel requestModel) {
        UserDataMapper accountDataMapper = new UserDataMapper(
                requestModel.getName(),
                requestModel.getPassword(),
                requestModel.getCreationTime());
        repository.save(accountDataMapper);
    }
}
