package org.example.service;

import org.example.model.User;
import java.util.List;

public interface UserService {
    User findById(Integer id);
    List<User> findAll(User user);
    int insert(User user);
    int update(User user);
    int deleteById(Integer id);

    User findByUsernameAndPassword(String username, String password);
}
