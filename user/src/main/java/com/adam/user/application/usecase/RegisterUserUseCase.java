package com.adam.user.application.usecase;

import com.adam.user.application.command.RegisterUserCommand;
import com.adam.user.application.usecase.base.DefaultUseCase;
import com.adam.user.domain.Account;
import org.springframework.stereotype.Service;

@Service public final class RegisterUserUseCase extends DefaultUseCase<Account, RegisterUserCommand> {
    @Override public final Account execute(RegisterUserCommand userInformation) {
        Account toBeRegisterdAccount =
                mapper.toDomain(userInformation);

        toBeRegisterdAccount.setPassword(
                encoder.encode(toBeRegisterdAccount.getPassword())
        );

        return repository.save(toBeRegisterdAccount);
    }
}
