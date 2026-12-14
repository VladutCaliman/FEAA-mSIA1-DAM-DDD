package com.adam.user.application.usecase;

import com.adam.user.application.command.ChangeFieldCommand;
import com.adam.user.application.usecase.base.DefaultUseCase;
import com.adam.user.domain.Account;
import com.adam.user.domain.enums.FieldType;
import org.springframework.stereotype.Service;

@Service public final class ChangeFieldUseCase extends DefaultUseCase<Void, ChangeFieldCommand> {
    @Override public final Void execute(ChangeFieldCommand changeInformation) {
        Account retrievedAccount =
                repository.findByUsername(changeInformation.username());

        switch (changeInformation.changeField()) {
            case FieldType.EMAIL -> retrievedAccount.changeEmail(changeInformation.field());
            case FieldType.PASSWORD -> retrievedAccount.changePassword(encoder.encode(changeInformation.field()));
            case FieldType.NAME -> retrievedAccount.getProfile().changeName(changeInformation.field());
            case FieldType.BIO -> retrievedAccount.getProfile().changeBio(changeInformation.field());
        }

        repository.update(retrievedAccount);

        return null;
    }
}
