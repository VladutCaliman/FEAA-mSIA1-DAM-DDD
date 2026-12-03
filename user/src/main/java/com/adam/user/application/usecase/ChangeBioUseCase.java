package com.adam.user.application.usecase;

import com.adam.user.application.command.ChangeBioCommand;
import com.adam.user.domain.Account;
import com.adam.user.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service public class ChangeBioUseCase {
    @Autowired private UserRepository repository;

    public void execute(ChangeBioCommand userInformation) {
        Account retrievedAccount =
                repository.findByUsername(userInformation.username());

        retrievedAccount.getProfile().changeBio(
                userInformation.bio()
        );

        repository.update(retrievedAccount);
    }
}
