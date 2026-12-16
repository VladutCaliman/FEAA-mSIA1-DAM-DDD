package com.adam.user.infrastructure.persistence.repository;

import com.adam.user.domain.enums.AccountStatus;
import com.adam.user.domain.view.FollowingView;
import com.adam.user.infrastructure.persistence.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface JpaUserRepository extends JpaRepository<AccountEntity, UUID> {
    public Optional<AccountEntity> findByUsernameAndStatus(String username, AccountStatus status);

    @Procedure(procedureName = "sp_follow")
    public void follow(String username, String otherUsername);

    @Procedure(procedureName = "sp_unfollow")
    public void unfollow(String username, String otherUsername);

    @Procedure(procedureName = "sp_following")
    public List<FollowingView> following(String username);
}
