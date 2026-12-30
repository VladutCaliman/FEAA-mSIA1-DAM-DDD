package com.adam.post.application.usecase;

import com.adam.post.application.command.EditPostCommand;
import com.adam.post.application.usecase.base.DefaultUseCase;
import com.adam.post.domain.Post;
import org.springframework.stereotype.Service;

@Service public class EditPostUsecase extends DefaultUseCase<Void, EditPostCommand> {
    @Override public Void execute(EditPostCommand information) {
        Post retrievedPost = repository
                .retrieve(information.username(), information.id());

        retrievedPost.edit(information.content());

        repository.save(retrievedPost);

        return null;
    }
}
