package com.adam.user.application.usecase;

import com.adam.user.application.command.ChangeFollowCommand;
import com.adam.user.application.usecase.base.DefaultUsecase;
import org.springframework.stereotype.Service;

@Service public final class FollowUserUsecase extends DefaultUsecase<Void, ChangeFollowCommand> {
    @Override public final Void execute(ChangeFollowCommand userInformation) {
        repository.follow(
                userInformation.username(),
                userInformation.otherUsername());

        return null;
    }
}
