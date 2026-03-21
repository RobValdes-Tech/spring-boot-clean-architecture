package com.baeldung.pattern.cleanarchitecture;

import com.baeldung.pattern.cleanarchitecture.interfaceadapters.dataaccess.JpaUser;
import com.baeldung.pattern.cleanarchitecture.interfaceadapters.dataaccess.JpaUserRepository;
import com.baeldung.pattern.cleanarchitecture.interfaceadapters.presenter.UserResponseFormatter;
import com.baeldung.pattern.cleanarchitecture.entity.CommonUserFactory;
import com.baeldung.pattern.cleanarchitecture.entity.UserFactory;
import com.baeldung.pattern.cleanarchitecture.usecase.UserInputBoundary;
import com.baeldung.pattern.cleanarchitecture.usecase.UserPresenter;
import com.baeldung.pattern.cleanarchitecture.usecase.UserRegisterDsGateway;
import com.baeldung.pattern.cleanarchitecture.usecase.UserRegisterInteractor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CleanArchitectureApplication {

    public static void main(String[] args) {
        SpringApplication.run(CleanArchitectureApplication.class, args);
    }

    @Bean
    public UserFactory userFactory() {
        return new CommonUserFactory();
    }

    @Bean
    public UserPresenter userPresenter() {
        return new UserResponseFormatter();
    }

    @Bean
    public UserRegisterDsGateway userRegisterDsGateway(JpaUserRepository repository) {
        return new JpaUser(repository);
    }

    @Bean
    public UserInputBoundary userInputBoundary(UserRegisterDsGateway gateway,
                                               UserPresenter presenter,
                                               UserFactory factory) {
        return new UserRegisterInteractor(gateway, presenter, factory);
    }
}
