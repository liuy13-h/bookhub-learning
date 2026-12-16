// LoginService.java
package com.bookhub.service;

import com.bookhub.aop.MonitorTime;
import com.bookhub.dao.UserDao;
import com.bookhub.model.User;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class LoginService {
    private final UserDao userDao;

    public LoginService(UserDao userDao) {
        this.userDao = userDao;
    }
    @MonitorTime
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