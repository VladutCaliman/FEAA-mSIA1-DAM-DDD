package com.adam.user.application.usecase;

import com.adam.user.application.command.PromoteUserCommand;
import com.adam.user.domain.Account;
import com.adam.user.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service public class PromoteUserUseCase {
    @Autowired private UserRepository repository;

    public void execute(PromoteUserCommand userInformation) {
        Account retrievedAccount =
                repository.findByUsername(userInformation.username());

        retrievedAccount.promote();

        repository.update(retrievedAccount);
    }
}
