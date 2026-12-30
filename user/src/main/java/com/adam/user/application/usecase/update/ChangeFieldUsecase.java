package com.adam.user.application.usecase.update;

import com.adam.user.application.command.update.ChangeFieldCommand;
import com.adam.user.application.usecase.base.DefaultUsecase;
import com.adam.user.domain.Account;
import com.adam.user.domain.enums.FieldType;
import org.springframework.stereotype.Service;

@Service public final class ChangeFieldUsecase extends DefaultUsecase<Void, ChangeFieldCommand> {
    @Override public final Void execute(ChangeFieldCommand information) {
        Account retrievedAccount = repository.get(information.username());

        switch (information.changeField()) {
            case FieldType.EMAIL -> retrievedAccount.changeEmail(information.field());
            case FieldType.PASSWORD -> retrievedAccount.changePassword(encoder.encode(information.field()));
            case FieldType.NAME -> retrievedAccount.getProfile().changeName(information.field());
            case FieldType.BIO -> retrievedAccount.getProfile().changeBio(information.field());
        }

        repository.save(retrievedAccount);

        return null;
    }
}
