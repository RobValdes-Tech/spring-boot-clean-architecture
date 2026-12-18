package com.baeldung.pattern.cleanarchitecture.usecase;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.baeldung.pattern.cleanarchitecture.entity.User;
import com.baeldung.pattern.cleanarchitecture.entity.UserFactory;

public class UserRegisterInteractor implements UserInputBoundary {

    final UserRegisterDsGateway userDsGateway;
    final UserPresenter userPresenter;
    final UserFactory userFactory;

    public UserRegisterInteractor(UserRegisterDsGateway userDsGateway,
                                  UserPresenter userPresenter,
                                  UserFactory userFactory) {
        this.userDsGateway = userDsGateway;
        this.userPresenter = userPresenter;
        this.userFactory = userFactory;
    }

    @Override
    public UserResponseModel create(UserRequestModel requestModel) {
        if (userDsGateway.existsByName(requestModel.getName())) {
            return userPresenter.prepareFailView("User already exists.");
        }
        User user = userFactory.create(requestModel.getName(), requestModel.getPassword());
        if (!user.passwordIsValid()) {
            return userPresenter.prepareFailView("User password must have more than 5 characters.");
        }
        LocalDateTime now = LocalDateTime.now();
        UserDsRequestModel userDsModel = new UserDsRequestModel(user.getName(), user.getPassword(), now);
        userDsGateway.save(userDsModel);
        UserResponseModel accountResponseModel = new UserResponseModel(user.getName(), now.toString());
        return userPresenter.prepareSuccessView(accountResponseModel);
    }

@Override
    public UserListResponseModel listAll() {
        List<UserDsRequestModel> usersData = userDsGateway.findAllUsers();
        List<UserResponseModel> responseModels = usersData.stream()
                .map(user -> new UserResponseModel(user.getName(), user.getCreationTime().toString()))
                .collect(Collectors.toList());
        return new UserListResponseModel(responseModels);
    }
    @Override
    public UserResponseModel getByName(String name) {
        Optional<UserDsRequestModel> userOpt = userDsGateway.findByName(name);
        if (userOpt.isEmpty()) {
            return userPresenter.prepareFailView("User not found.");
        }
        UserDsRequestModel user = userOpt.get();
        return new UserResponseModel(user.getName(), user.getCreationTime().toString());
    }
    @Override
    public UserResponseModel update(String name, UserRequestModel requestModel) {
        Optional<UserDsRequestModel> existingUserOpt = userDsGateway.findByName(name);
        if (existingUserOpt.isEmpty()) {
            return userPresenter.prepareFailView("User not found.");
        }

        User user = userFactory.create(name, requestModel.getPassword());
        if (!user.passwordIsValid()) {
            return userPresenter.prepareFailView("User password must have more than 5 characters.");
        }

        UserDsRequestModel updatedDsModel = new UserDsRequestModel(
                user.getName(),
                user.getPassword(),
                existingUserOpt.get().getCreationTime()
        );
        userDsGateway.update(updatedDsModel);

        return new UserResponseModel(user.getName(), updatedDsModel.getCreationTime().toString());
    }

    @Override
    public UserResponseModel deleteByName(String name) {
        Optional<UserDsRequestModel> existingUserOpt = userDsGateway.findByName(name);
        if (existingUserOpt.isEmpty()) {
            return userPresenter.prepareFailView("User not found.");
        }
        userDsGateway.deleteByName(name);
        UserDsRequestModel deletedUser = existingUserOpt.get();
        return new UserResponseModel(deletedUser.getName(), deletedUser.getCreationTime().toString());
    }

}
