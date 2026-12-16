// LoginService.java
package com.bookhub.service;

import com.bookhub.dao.UserDao;
import com.bookhub.model.User;
import java.util.Optional;

public class LoginService {
    private final UserDao userDao;

    public LoginService(UserDao userDao) {
        this.userDao = userDao;
    }

    public LoginResult login(String username, String password) {
        Optional<User> opt = userDao.findByUsername(username);
        if (opt.isEmpty()) {
            return LoginResult.failure("借阅证号或密码错误");
        }
        User user = opt.get();
        if (!user.isActive()) {
            return LoginResult.failure("该借阅证已被冻结，请联系图书馆");
        }
        if (!user.getPassword().equals(password)) {
            return LoginResult.failure("借阅证号或密码错误");
        }
        return LoginResult.success(user);
    }
}