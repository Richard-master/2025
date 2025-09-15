package org.example.service;

import org.example.model.Role;

import java.util.List;

public interface RoleService {
    Role findById(Integer id);
    List<Role> findAll(Role role);
    int insert(Role role);
    int update(Role role);
    int deleteById(Integer id);
}
