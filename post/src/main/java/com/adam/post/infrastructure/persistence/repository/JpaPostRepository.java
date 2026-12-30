package com.adam.post.infrastructure.persistence.repository;

import com.adam.post.infrastructure.persistence.entity.PostEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface JpaPostRepository extends JpaRepository<PostEntity, UUID> {
    public List<PostEntity> getPostsByUsername(String username);
    public Optional<PostEntity> getPostByUsernameAndId(String username, UUID id);
}
