package com.adam.user.application.usecase;

import com.adam.user.application.command.ChangePasswordCommand;
import com.adam.user.domain.Account;
import com.adam.user.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service public class ChangePasswordUseCase {
    @Autowired private UserRepository repository;

    public void execute(ChangePasswordCommand userInformation) {
        Account retrievedAccount =
                repository.findByUsername(userInformation.username());

        retrievedAccount.changePassword(
                userInformation.password());

        repository.update(retrievedAccount);
    }
}
