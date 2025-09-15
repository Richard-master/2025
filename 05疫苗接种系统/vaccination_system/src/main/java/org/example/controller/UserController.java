package org.example.controller;

import org.example.model.Role;
import org.example.model.User;
import org.example.model.UserRole;
import org.example.service.UserRoleService;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @Autowired
    private UserRoleService userRoleService;

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.findById(id);
    }

    @GetMapping
    public List<User> getAllUsers(User user) {
        return userService.findAll(user);
    }

    @PostMapping
    public Integer addUser(@RequestBody User user) {
        int insert = userService.insert(user);
        for (Role role : user.getRoles()) {
            UserRole userRole = new UserRole();
            userRole.setRoleId(role.getRoleId());
            userRole.setUserId(user.getId());
            userRoleService.insert(userRole);
        }

        return insert;
    }

    @PutMapping
    public Integer updateUser(@RequestBody User user) {
        int update = userService.update(user);
        userRoleService.deleteById(Math.toIntExact(user.getId()));
        if (user.getRoles() == null) return update;
        for (Role role : user.getRoles()) {
            UserRole userRole = new UserRole();
            userRole.setRoleId(role.getRoleId());
            userRole.setUserId(user.getId());
            userRoleService.insert(userRole);
        }
        return update;
    }

    @DeleteMapping("/{id}")
    public Integer deleteUser(@PathVariable Integer id) {
        return userService.deleteById(id);
    }
}
