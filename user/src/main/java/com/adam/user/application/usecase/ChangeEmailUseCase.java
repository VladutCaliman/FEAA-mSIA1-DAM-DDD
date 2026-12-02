package com.adam.user.application.usecase;

import com.adam.user.application.command.ChangeEmailCommand;
import com.adam.user.domain.Account;
import com.adam.user.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service public class ChangeEmailUseCase {
    @Autowired private UserRepository repository;

    public void execute(ChangeEmailCommand userInformation) {
        Account retrievedAccount =
                repository.findByUsername(userInformation.username());

        retrievedAccount.changeEmail(
                userInformation.email());

        repository.update(retrievedAccount);
    }
}
