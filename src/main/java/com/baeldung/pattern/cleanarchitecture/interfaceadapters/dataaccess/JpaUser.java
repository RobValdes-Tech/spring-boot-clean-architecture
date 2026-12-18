package com.baeldung.pattern.cleanarchitecture.interfaceadapters.dataaccess;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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

    @Override
    public List<UserDsRequestModel> findAllUsers() {
        return repository.findAll().stream()
                .map(mapper -> new UserDsRequestModel(mapper.getName(), mapper.getPassword(), mapper.getCreationTime()))
                .collect(Collectors.toList());
    }

        @Override
    public Optional<UserDsRequestModel> findByName(String name) {
        return repository.findById(name)
                .map(mapper -> new UserDsRequestModel(mapper.getName(), mapper.getPassword(), mapper.getCreationTime()));
    }
    @Override
    public void update(UserDsRequestModel requestModel) {
        UserDataMapper accountDataMapper = new UserDataMapper(
                requestModel.getName(),
                requestModel.getPassword(),
                requestModel.getCreationTime()
        );
        repository.save(accountDataMapper);
    }
    @Override
    public void deleteByName(String name) {
        repository.deleteById(name);
    }

}
