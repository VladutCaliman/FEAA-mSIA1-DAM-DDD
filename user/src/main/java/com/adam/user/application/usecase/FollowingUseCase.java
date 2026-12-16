package com.adam.user.application.usecase;

import com.adam.user.application.command.SendOnlyUsernameCommand;
import com.adam.user.application.usecase.base.DefaultUseCase;
import com.adam.user.domain.view.FollowingView;
import org.springframework.stereotype.Service;

import java.util.List;

@Service public class FollowingUseCase extends DefaultUseCase<List<FollowingView>, SendOnlyUsernameCommand> {
    @Override public List<FollowingView> execute(SendOnlyUsernameCommand userInformation) {
       return repository.getFollowing(userInformation.username());
    }
}
