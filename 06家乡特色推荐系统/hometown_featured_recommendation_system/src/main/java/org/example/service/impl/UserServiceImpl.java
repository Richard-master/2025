package org.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.mapper.UserMapper;
import org.example.model.User;
import org.example.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User login(String username, String password) {
        User user = baseMapper.selectOne(new QueryWrapper<User>().eq("username", username).eq("password", password));
        return user;
    }

    @Override
    public boolean register(User user) {
        User existingUser = baseMapper.selectOne(new QueryWrapper<User>().eq("username", user.getUsername()));
        if (existingUser == null) {
            return baseMapper.insert(user) > 0;
        }
        return false;
    }
}
