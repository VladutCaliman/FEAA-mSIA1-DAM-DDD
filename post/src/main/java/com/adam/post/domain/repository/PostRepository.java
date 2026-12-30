package com.adam.post.domain.repository;

import com.adam.post.domain.Post;

import java.util.List;
import java.util.UUID;

public interface PostRepository {
    public Post save(Post post);
    public List<Post> retrieve(String username);
    public Post retrieve(String username, UUID id);
}
