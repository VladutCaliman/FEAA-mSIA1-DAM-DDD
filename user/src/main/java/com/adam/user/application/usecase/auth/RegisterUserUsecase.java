package com.adam.user.application.usecase.auth;

import com.adam.user.application.command.auth.RegisterUserCommand;
import com.adam.user.application.usecase.base.DefaultUsecase;
import com.adam.user.domain.Account;
import org.springframework.stereotype.Service;

@Service public class RegisterUserUsecase extends DefaultUsecase<Account, RegisterUserCommand> {
   @Override public final Account execute(RegisterUserCommand information) {
        Account account = mapper.toDomain(information);

        account.setPassword(
                encoder.encode(account.getPassword())
        );

        return repository.save(account);
    }
}
