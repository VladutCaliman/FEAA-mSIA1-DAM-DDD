package com.adam.post.application.mapper;

import com.adam.post.application.command.CreatePostCommand;
import com.adam.post.domain.Post;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ApplicationMapper {
    public Post toDomain(CreatePostCommand command);
}
