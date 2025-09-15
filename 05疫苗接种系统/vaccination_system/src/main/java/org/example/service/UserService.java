package org.example.service;

import org.example.model.User;
import java.util.List;

public interface UserService {
    User findById(Long id);
    List<User> findAll(User user);
    int insert(User user);
    int update(User user);
    int deleteById(Integer id);
}
