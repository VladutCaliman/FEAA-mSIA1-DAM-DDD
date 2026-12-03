package com.adam.user.application.usecase;

import com.adam.user.application.command.ChangeFieldCommand;
import com.adam.user.domain.Account;
import com.adam.user.domain.enums.FieldType;
import com.adam.user.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service public class ChangeFieldUseCase {
    @Autowired private UserRepository repository;
    @Autowired private PasswordEncoder encoder;

    public void execute(ChangeFieldCommand changeInformation) {
        Account retrievedAccount =
                repository.findByUsername(changeInformation.username());

        switch (changeInformation.changeField()) {
            case FieldType.EMAIL -> retrievedAccount.changeEmail(changeInformation.field());
            case FieldType.PASSWORD -> retrievedAccount.changePassword(encoder.encode(changeInformation.field()));
            case FieldType.NAME -> retrievedAccount.getProfile().changeName(changeInformation.field());
            case FieldType.BIO -> retrievedAccount.getProfile().changeBio(changeInformation.field());
        }

        repository.update(retrievedAccount);
    }
}
