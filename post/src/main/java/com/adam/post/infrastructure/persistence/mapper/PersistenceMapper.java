package com.adam.post.infrastructure.persistence.mapper;

import com.adam.post.domain.Post;
import com.adam.post.infrastructure.persistence.entity.PostEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersistenceMapper {
    public PostEntity toEntity(Post domainComponent);
    public List<Post> toDomain(List<PostEntity> postEntities);

    public Post toDomain(PostEntity postEntity);
}
