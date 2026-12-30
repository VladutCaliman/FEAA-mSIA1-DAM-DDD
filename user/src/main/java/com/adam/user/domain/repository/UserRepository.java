package com.adam.user.domain.repository;

import com.adam.user.domain.Account;

public interface UserRepository {
    public Account save(Account account);
    public Account get(String username);
    public void follow(String username, String otherUsername);
    public void unfollow(String username, String otherUsername);
}
