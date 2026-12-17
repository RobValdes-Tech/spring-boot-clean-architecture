package com.baeldung.pattern.cleanarchitecture.usecase;
import java.util.List;
import java.util.stream.Collectors;

import com.baeldung.pattern.cleanarchitecture.entity.User;
import com.baeldung.pattern.cleanarchitecture.entity.UserFactory;

import java.time.LocalDateTime;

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
}
