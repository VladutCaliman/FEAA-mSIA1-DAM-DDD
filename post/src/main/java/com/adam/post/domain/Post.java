package com.adam.post.domain;

import com.adam.post.domain.enums.PostStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter @Setter
public class Post {
    private final UUID id;
    private final String username;
    private String content;
    private PostStatus status;

    public Post(UUID id,
                String username,
                String content) {

        if (content == null || content.isBlank())
            throw new IllegalArgumentException("Post content cannot be null or blank");
        if (content.length() < 5 || content.length() > 255)
            throw new IllegalArgumentException("Post content must be between 5 and 255 characters");

        this.id = id != null ? id : UUID.randomUUID();
        this.username = username;
        this.content = content;
        this.status = PostStatus.ORIGINAL;
    }

    public void edit(String content) {
        if (content == null || content.isBlank())
            throw new IllegalArgumentException("Post content cannot be null or blank");
        if (content.length() < 5 || content.length() > 255)
            throw new IllegalArgumentException("Post content must be between 5 and 255 characters");

        this.content = content;
        this.status = PostStatus.EDITED;
    }
}
