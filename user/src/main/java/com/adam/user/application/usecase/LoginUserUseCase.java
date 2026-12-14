package com.adam.user.application.usecase;

import com.adam.common.cookie.exception.InvalidCredentialsException;
import com.adam.user.application.command.LoginUserCommand;
import com.adam.user.application.usecase.base.DefaultUseCase;
import com.adam.user.domain.Account;
import org.springframework.stereotype.Service;

@Service public final class LoginUserUseCase extends DefaultUseCase<Account, LoginUserCommand> {
    @Override public final Account execute(LoginUserCommand userInformation) {
        Account retrievedAccount =
                repository.findByUsername(userInformation.username());

        if(!encoder.matches(
                userInformation.password(),
                retrievedAccount.getPassword())
        ) throw new InvalidCredentialsException("Incorrect username or password. Please try again.");

        return retrievedAccount;
    }
}
