package com.adam.post.presentation.mapper;

import com.adam.post.application.command.CreatePostCommand;
import com.adam.post.application.command.EditPostCommand;
import com.adam.post.application.command.RetrievePostsCommand;
import com.adam.post.domain.Post;
import com.adam.post.presentation.dto.internal.RetrievePostsDTO;
import com.adam.post.presentation.dto.request.CreatePostDTO;
import com.adam.post.presentation.dto.request.EditPostDTO;
import com.adam.post.presentation.dto.response.CreatedPostDTO;
import com.adam.post.presentation.dto.response.RetrievedPostsDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PresentationMapper {
    public CreatePostCommand toCommand(CreatePostDTO payload, String username);
    public CreatedPostDTO toDTO(Post createdPost);

    public RetrievePostsCommand toCommand(RetrievePostsDTO payload);
    public List<RetrievedPostsDTO> toDTO(List<Post> retrievedPosts);

    public EditPostCommand toCommand(EditPostDTO payload, String username);
}
