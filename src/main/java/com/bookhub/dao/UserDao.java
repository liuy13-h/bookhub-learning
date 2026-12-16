package com.bookhub.dao;

import com.bookhub.model.User;
import java.util.Optional;

public interface UserDao {
    Optional<User> findByUsername(String username);
}