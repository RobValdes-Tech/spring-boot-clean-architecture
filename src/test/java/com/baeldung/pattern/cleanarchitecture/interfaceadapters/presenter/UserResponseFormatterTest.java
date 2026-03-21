package com.baeldung.pattern.cleanarchitecture.interfaceadapters.presenter;

import com.baeldung.pattern.cleanarchitecture.usecase.UserResponseModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UserResponseFormatterTest {

    UserResponseFormatter userResponseFormatter;

    @BeforeEach
    void setUp() {
        userResponseFormatter = new UserResponseFormatter();
    }

    @Test
    void givenDateAnd3HourTime_whenPrepareSuccessView_thenReturnOnly3HourTime() {
        UserResponseModel modelResponse = new UserResponseModel("baeldung", "2020-12-20T03:00:00.000");
        UserResponseModel formattedResponse = userResponseFormatter.prepareSuccessView(modelResponse);
        assertThat(formattedResponse.getCreationTime()).isEqualTo("03:00:00");
    }
}
