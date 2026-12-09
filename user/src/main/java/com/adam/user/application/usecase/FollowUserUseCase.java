package com.adam.user.application.usecase;

import com.adam.user.application.command.FollowUserCommand;
import com.adam.user.application.usecase.base.DefaultUseCase;
import org.springframework.stereotype.Service;

@Service public class FollowUserUseCase extends DefaultUseCase<Void, FollowUserCommand> {
    @Override public Void execute(FollowUserCommand userInformation) {
        repository.follow(
                userInformation.username(),
                userInformation.toFollow());

        return null;
    }
}
