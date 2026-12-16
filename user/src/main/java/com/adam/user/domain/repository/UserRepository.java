package com.adam.user.domain.repository;

import com.adam.user.domain.Account;
import com.adam.user.domain.view.FollowingView;

import java.util.List;

public interface UserRepository {
    public Account save(Account account);
    public Account findByUsername(String username);
    public void update(Account account);
    public void follow(String username, String otherUsername);
    public void unfollow(String username, String otherUsername);
    public List<FollowingView> getFollowing(String username);
}
