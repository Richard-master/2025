package org.example.service.impl;

import org.example.mapper.UserMapper;
import org.example.model.User;
import org.example.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserMapper userMapper;

    @Autowired
    public AuthServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public String register(User user) {
        // 检查用户是否已存在
        if (userMapper.findByUserId(user.getId()) != null) {
            return "用户已存在";
        }
        // 插入新用户
        userMapper.insertUser(user);
        return "注册成功";
    }

    @Override
    public User login(User user) {
        List<User> allUser = userMapper.findAllUser(user);
        User foundUser = allUser.get(0);
        if (foundUser != null && foundUser.getPassword().equals(user.getPassword())) {
            return foundUser;
        }
        return null;
    }
} 