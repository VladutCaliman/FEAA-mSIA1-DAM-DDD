package com.adam.user.infrastructure.persistence.adapter;

import com.adam.common.cookie.exception.InvalidCredentialsException;
import com.adam.user.domain.Account;
import com.adam.user.domain.enums.AccountStatus;
import com.adam.user.domain.repository.UserRepository;
import com.adam.user.infrastructure.persistence.entity.AccountEntity;
import com.adam.user.infrastructure.persistence.mapper.PersistenceMapper;
import com.adam.user.infrastructure.persistence.repository.JpaUserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

//do not make methods final -> mapper is null for whatever reason
@Repository public class UserRepositoryAdapter implements UserRepository {
    @Autowired private PersistenceMapper mapper;
    @Autowired private JpaUserRepository jpaRepository;

    @Transactional @Override public Account save(Account account) {
        AccountEntity accountEntity = mapper.toEntity(account);
        jpaRepository.save(accountEntity);
        return account;
    }

    @Transactional @Override public Account get(String username) {
        AccountEntity accountEntity = getAccountByUsername(username);

        return mapper.toDomain(accountEntity);
    }

    @Transactional @Override public void follow(String username, String otherUsername) {
        jpaRepository.follow(username, otherUsername);
    }

    @Transactional @Override public void unfollow(String username, String otherUsername) {
        jpaRepository.unfollow(username, otherUsername);
    }

    @Transactional private AccountEntity getAccountByUsername(String username) {
        return jpaRepository
                .getAccountByUsernameAndStatus(username, AccountStatus.ACTIVE)
                .orElseThrow(() -> new InvalidCredentialsException("No account found."));
    }
}
