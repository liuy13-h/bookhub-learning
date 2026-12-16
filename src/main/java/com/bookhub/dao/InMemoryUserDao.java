package com.bookhub.dao;

import com.bookhub.model.User;
import java.util.Map;
import java.util.Optional;

public class InMemoryUserDao implements UserDao {
    private final Map<String, User> users = Map.of(
            "reader", new User("reader", "张同学", "123456", true),
            "frozen", new User("frozen", "李同学(已挂失)", "123456", false)
    );

    @Override
    public Optional<User> findByUsername(String username) {
        return Optional.ofNullable(users.get(username));
    }
}