package com.adam.post.presentation;

import com.adam.common.context.AdamContext;
import com.adam.common.token.TokenData;
import com.adam.post.application.usecase.CreatePostUsecase;
import com.adam.post.application.usecase.EditPostUsecase;
import com.adam.post.application.usecase.RetrievePostsUsecase;
import com.adam.post.domain.Post;
import com.adam.post.presentation.dto.internal.RetrievePostsDTO;
import com.adam.post.presentation.dto.request.CreatePostDTO;
import com.adam.post.presentation.dto.request.EditPostDTO;
import com.adam.post.presentation.dto.response.CreatedPostDTO;
import com.adam.post.presentation.dto.response.RetrievedPostsDTO;
import com.adam.post.presentation.mapper.PresentationMapper;
import jakarta.annotation.Nullable;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/posts/")
@RestController public final class PostController {
    @Autowired private AdamContext context;
    @Autowired private PresentationMapper mapper;

    @Autowired private CreatePostUsecase createPost;
    @PostMapping public final ResponseEntity<CreatedPostDTO> create(HttpServletRequest request,
            @NotNull @Valid @RequestBody CreatePostDTO postInformation) {

        TokenData tokenData = context.expendToTokenData(request);

        Post createdPost = createPost.execute(
                mapper.toCommand(postInformation, tokenData.username()));

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(mapper.toDTO(createdPost));
    }

    @Autowired private RetrievePostsUsecase retrievePosts;
    @GetMapping public final ResponseEntity<List<RetrievedPostsDTO>> retrieve(HttpServletRequest request,
            @Nullable @Valid @RequestBody RetrievePostsDTO accountInformation) {

        TokenData tokenData = context.expendToTokenData(request);

        if(accountInformation == null)
            accountInformation = new RetrievePostsDTO(tokenData.username());

        List<Post> posts = retrievePosts.execute(
                mapper.toCommand(accountInformation));

        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(mapper.toDTO(posts));
    }

    @Autowired private EditPostUsecase editPost;
    @PatchMapping public final ResponseEntity<Void> edit(HttpServletRequest request,
            @NotNull @Valid @RequestBody EditPostDTO postInformation) {

        TokenData tokenData = context.expendToTokenData(request);

        editPost.execute(
                mapper.toCommand(
                        postInformation,
                        tokenData.username()
                )
        );

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(null);
    }
}
