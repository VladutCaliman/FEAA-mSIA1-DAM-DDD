package com.adam.post.infrastructure.persistence.adapter;

import com.adam.common.cookie.exception.InvalidCredentialsException;
import com.adam.post.domain.Post;
import com.adam.post.domain.repository.PostRepository;
import com.adam.post.infrastructure.persistence.entity.PostEntity;
import com.adam.post.infrastructure.persistence.mapper.PersistenceMapper;
import com.adam.post.infrastructure.persistence.repository.JpaPostRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

//do not make final
@Repository public class PostRepositoryAdapter implements PostRepository {
    @Autowired private JpaPostRepository jpaRepository;
    @Autowired private PersistenceMapper mapper;

    @Transactional @Override public Post save(Post post) {
        PostEntity postEntity = mapper.toEntity(post);
        jpaRepository.save(postEntity);
        return post;
    }

    @Transactional @Override public List<Post> retrieve(String username) {
        List<PostEntity> postEntities = jpaRepository.getPostsByUsername(username);
        return mapper.toDomain(postEntities);
    }

    @Transactional @Override public Post retrieve(String username, UUID id) {
        PostEntity retrievedEntity = jpaRepository
                .getPostByUsernameAndId(username, id)
                .orElseThrow(() -> new InvalidCredentialsException("No post found."));;

        return mapper.toDomain(retrievedEntity);
    }
}
