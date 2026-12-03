package com.adam.user.application.usecase;

import com.adam.user.application.command.ChangeUsernameCommand;
import com.adam.user.domain.Account;
import com.adam.user.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service public class ChangeUsernameUseCase {
    @Autowired private UserRepository repository;

    public void execute(ChangeUsernameCommand userInformation) {
        Account retrievedAccount =
                repository.findByUsername(userInformation.username());

        retrievedAccount.getProfile().changeName(
                userInformation.name()
        );

        repository.update(retrievedAccount);
    }
}
