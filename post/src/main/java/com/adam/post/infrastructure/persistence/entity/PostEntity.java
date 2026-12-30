package com.adam.post.infrastructure.persistence.entity;

import com.adam.post.domain.enums.PostStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor @Getter
@Table(name = "post")
@Entity public class PostEntity {
    @Column(name = "id", nullable = false, unique = true)
    @Id private UUID id;

    @Column(name = "username", nullable = false, unique = false)
    private String username;

    @Column(name = "content", nullable = false, unique = false)
    private String content;

    @Column(name = "status", nullable = false, unique = false)
    @Enumerated(EnumType.STRING) private PostStatus status;
}
