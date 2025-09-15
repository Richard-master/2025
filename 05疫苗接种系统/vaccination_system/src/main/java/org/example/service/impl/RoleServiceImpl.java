package org.example.service.impl;

import org.example.mapper.RoleMapper;
import org.example.mapper.MenuMapper;
import org.example.model.Role;
import org.example.model.Menu;
import org.example.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {
    private final RoleMapper roleMapper;
    private final MenuMapper menuMapper;

    @Autowired
    public RoleServiceImpl(RoleMapper roleMapper, MenuMapper menuMapper) {
        this.roleMapper = roleMapper;
        this.menuMapper = menuMapper;
    }

    @Override
    public Role findById(Integer id) {
        return roleMapper.findByRoleId(id);
    }

    @Override
    public List<Role> findAll() {
        return roleMapper.findAllRole();
    }

    @Override
    public int insert(Role role) {
        return roleMapper.insertRole(role);
    }

    @Override
    public int update(Role role) {
        return roleMapper.updateRole(role);
    }

    @Override
    public int deleteById(Integer id) {
        return roleMapper.deleteByRoleId(id);
    }

}
