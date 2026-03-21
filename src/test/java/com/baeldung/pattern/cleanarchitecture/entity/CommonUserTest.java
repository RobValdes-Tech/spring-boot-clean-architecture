package com.baeldung.pattern.cleanarchitecture.entity;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class CommonUserTest {

    @Test
    void given123Password_whenPasswordIsNotValid_thenIsFalse() {
        User user = new CommonUser("Baeldung", "123");
        assertThat(user.passwordIsValid()).isFalse();
    }

    @Test
    void given123456Password_whenPasswordIsValid_thenIsTrue() {
        User user = new CommonUser("Baeldung", "123456");
        assertThat(user.passwordIsValid()).isTrue();
    }
}
