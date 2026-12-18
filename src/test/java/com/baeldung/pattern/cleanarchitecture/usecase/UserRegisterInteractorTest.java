package com.baeldung.pattern.cleanarchitecture.usecase;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;

import com.baeldung.pattern.cleanarchitecture.entity.CommonUser;
import com.baeldung.pattern.cleanarchitecture.entity.User;
import com.baeldung.pattern.cleanarchitecture.entity.UserFactory;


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
    @Test
    void givenExistingUser_whenGetByName_thenReturnUserResponseModel() {
        LocalDateTime now = LocalDateTime.now();
        UserDsRequestModel mockUser = new UserDsRequestModel("roberto", "123456", now);
        when(userDsGateway.findByName("roberto")).thenReturn(Optional.of(mockUser));

        UserResponseModel result = interactor.getByName("roberto");

        assertNotNull(result);
        assertEquals("roberto", result.getLogin());
        verify(userDsGateway, times(1)).findByName("roberto");
    }

    @Test
    void givenNonExistingUser_whenGetByName_thenPrepareFailView() {
        when(userDsGateway.findByName("no_existe")).thenReturn(Optional.empty());

        interactor.getByName("no_existe");

        verify(userPresenter, times(1)).prepareFailView("User not found.");
    }

    @Test
    void givenExistingUserAndValidPassword_whenUpdate_thenUpdateAndReturnResponseModel() {
        LocalDateTime now = LocalDateTime.now();
        UserDsRequestModel existingUser = new UserDsRequestModel("roberto", "oldPass123", now);
        UserRequestModel updateRequest = new UserRequestModel("roberto", "newPass123");

        when(userDsGateway.findByName("roberto")).thenReturn(Optional.of(existingUser));
        when(userFactory.create("roberto", "newPass123")).thenReturn(new CommonUser("roberto", "newPass123"));

        UserResponseModel result = interactor.update("roberto", updateRequest);

        assertNotNull(result);
        assertEquals("roberto", result.getLogin());
        verify(userDsGateway, times(1)).update(any(UserDsRequestModel.class));
    }

    @Test
    void givenExistingUserAndShortPassword_whenUpdate_thenPrepareFailView() {
        LocalDateTime now = LocalDateTime.now();
        UserDsRequestModel existingUser = new UserDsRequestModel("roberto", "oldPass123", now);
        UserRequestModel updateRequest = new UserRequestModel("roberto", "123");

        when(userDsGateway.findByName("roberto")).thenReturn(Optional.of(existingUser));
        when(userFactory.create("roberto", "123")).thenReturn(new CommonUser("roberto", "123"));

        interactor.update("roberto", updateRequest);

        verify(userPresenter, times(1)).prepareFailView("User password must have more than 5 characters.");
        verify(userDsGateway, never()).update(any());
    }

    @Test
    void givenExistingUser_whenDeleteByName_thenDeleteAndReturnResponseModel() {
        LocalDateTime now = LocalDateTime.now();
        UserDsRequestModel existingUser = new UserDsRequestModel("roberto", "123456", now);
        when(userDsGateway.findByName("roberto")).thenReturn(Optional.of(existingUser));

        UserResponseModel result = interactor.deleteByName("roberto");

        assertNotNull(result);
        assertEquals("roberto", result.getLogin());
        verify(userDsGateway, times(1)).deleteByName("roberto");
    }

}
