package com.adam.user.application.usecase.auth;

import com.adam.common.cookie.exception.InvalidCredentialsException;
import com.adam.user.application.command.auth.LoginUserCommand;
import com.adam.user.application.usecase.base.DefaultUsecase;
import com.adam.user.domain.Account;
import org.springframework.stereotype.Service;

@Service public class LoginUserUsecase extends DefaultUsecase<Account, LoginUserCommand> {
    @Override public final Account execute(LoginUserCommand information) {
        Account account = repository.get(information.username());

        if(!encoder.matches(information.password(), account.getPassword()))
            throw new InvalidCredentialsException("Incorrect username or password. Please try again.");

        return account;
    }
}
