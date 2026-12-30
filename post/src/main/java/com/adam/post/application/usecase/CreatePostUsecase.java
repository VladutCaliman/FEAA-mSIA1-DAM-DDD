package com.adam.post.application.usecase;

import com.adam.post.application.command.CreatePostCommand;
import com.adam.post.application.usecase.base.DefaultUseCase;
import com.adam.post.domain.Post;
import org.springframework.stereotype.Service;

@Service public final class CreatePostUsecase extends DefaultUseCase<Post, CreatePostCommand> {
    @Override public final Post execute(CreatePostCommand information) {
        Post post = mapper.toDomain(information);
        return repository.save(post);
    }
}
