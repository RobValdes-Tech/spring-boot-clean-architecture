package com.baeldung.pattern.cleanarchitecture.usecase;

import com.baeldung.pattern.cleanarchitecture.entity.CommonUser;
import com.baeldung.pattern.cleanarchitecture.entity.User;
import com.baeldung.pattern.cleanarchitecture.entity.UserFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;


import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class UserRegisterInteractorTest {

    @Mock
    UserRegisterDsGateway userDsGateway;
    @Mock
    UserPresenter userPresenter;
    @Mock
    UserFactory userFactory;

    UserRegisterInteractor interactor;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        interactor = new UserRegisterInteractor(userDsGateway, userPresenter, userFactory);
    }

    @Test
    void givenBaeldungUserAnd123456Password_whenCreate_thenSaveItAndPrepareSuccessView() {
        User user = new CommonUser("baeldung", "123456");
        UserRequestModel userRequestModel = new UserRequestModel(user.getName(), user.getPassword());
        when(userFactory.create(anyString(), anyString()))
                .thenReturn(new CommonUser(user.getName(), user.getPassword()));
        when(userPresenter.prepareSuccessView(any())).thenReturn(any());

        interactor.create(userRequestModel);

        verify(userDsGateway, times(1)).save(any(UserDsRequestModel.class));
        verify(userPresenter, times(1)).prepareSuccessView(any(UserResponseModel.class));
    }

    @Test
    void givenExistingUser_whenCreate_thenPrepareFailView() {
        UserRequestModel userRequestModel = new UserRequestModel("existingUser", "123456");
        when(userDsGateway.existsByName("existingUser")).thenReturn(true);

        interactor.create(userRequestModel);

        verify(userPresenter, times(1)).prepareFailView("User already exists.");
        verify(userDsGateway, never()).save(any());
    }
    @Test
    void givenSavedUsers_whenListAll_thenReturnUserListResponseModel() {
        LocalDateTime now = LocalDateTime.now();
        List<UserDsRequestModel> mockUsers = Arrays.asList(
                new UserDsRequestModel("baeldung", "123456", now),
                new UserDsRequestModel("roberto", "roberto123", now)
        );
        when(userDsGateway.findAllUsers()).thenReturn(mockUsers);

        UserListResponseModel result = interactor.listAll();

        assertNotNull(result);
        assertEquals(2, result.getUsers().size());
        assertEquals("baeldung", result.getUsers().get(0).getLogin());
        assertEquals("roberto", result.getUsers().get(1).getLogin());
        verify(userDsGateway, times(1)).findAllUsers();
    }

}
