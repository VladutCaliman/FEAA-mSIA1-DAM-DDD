package com.adam.post.application.usecase;

import com.adam.post.application.command.RetrievePostsCommand;
import com.adam.post.application.usecase.base.DefaultUseCase;
import com.adam.post.domain.Post;
import org.springframework.stereotype.Service;

import java.util.List;

@Service public class RetrievePostsUsecase extends DefaultUseCase<List<Post>, RetrievePostsCommand> {
    @Override public final List<Post> execute(RetrievePostsCommand information) {
        return repository.retrieve(information.username());
    }
}
