package com.adam.user.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.UUID;

@NoArgsConstructor(access = AccessLevel.PROTECTED) @AllArgsConstructor @Getter @Setter
@Table(name = "profile")
@Entity public class ProfileEntity {

    @Column(name = "account_id", nullable = false, unique = true)
    @Id private UUID accountId;

    @Column(name = "name", nullable = false, unique = false)
    private String name;

    @Column(name = "bio", nullable = false, unique = false)
    private String bio;
}
