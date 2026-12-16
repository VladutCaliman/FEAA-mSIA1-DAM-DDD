package com.adam.user.infrastructure.persistence.adapter;

import com.adam.common.cookie.exception.InvalidCredentialsException;
import com.adam.user.domain.Account;
import com.adam.user.domain.enums.AccountStatus;
import com.adam.user.domain.repository.UserRepository;
import com.adam.user.domain.view.FollowingView;
import com.adam.user.infrastructure.persistence.entity.AccountEntity;
import com.adam.user.infrastructure.persistence.mapper.EntityMapper;
import com.adam.user.infrastructure.persistence.repository.JpaUserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository public class UserRepositoryAdapter implements UserRepository {
    @Autowired private EntityMapper mapper;
    @Autowired private JpaUserRepository repository;

    @Transactional @Override public Account save(Account account) {
        AccountEntity accEnty = mapper.toEntity(account);

        repository.save(accEnty);

        return account;
    }

    @Transactional @Override public Account findByUsername(String username) {
        AccountEntity retrievedAccount =
                repository.findByUsernameAndStatus(username, AccountStatus.ACTIVE)
                        .orElseThrow(() -> new InvalidCredentialsException("No account found."));

        return mapper.toDomain(retrievedAccount);
    }

    @Transactional @Override public void update(Account account) {
        AccountEntity updatedEntity = mapper.toEntity(account);

        repository.save(updatedEntity);
    }

    @Transactional @Override public void follow(String username, String otherUsername) {
        repository.follow(username, otherUsername);
    }

    @Transactional @Override public void unfollow(String username, String otherUsername) {
        repository.unfollow(username, otherUsername);
    }

    @Transactional @Override public List<FollowingView> getFollowing(String username) {
        return repository.following(username);
    }
}
