package org.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.model.User;

public interface UserService extends IService<User> {
    User login(String username, String password);
    boolean register(User user);
}
