package org.example.service.impl;

import org.example.mapper.UserRoleMapper;
import org.example.model.UserRole;
import org.example.service.UserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * UserRoleServiceImpl 用户角色实现类
 */
@Service
public class UserRoleServiceImpl implements UserRoleService {
    private final UserRoleMapper userRoleMapper;

    @Autowired
    public UserRoleServiceImpl(UserRoleMapper userRoleMapper) {
        this.userRoleMapper = userRoleMapper;
    }

    /**
    * 根据ID查询用户角色
    * @param id
    */
    @Override
    public UserRole findById(Integer id) {
        return userRoleMapper.findById(id);
    }

    /**
    * 查询所有用户角色
    */
    @Override
    public List<UserRole> findAll() {
        return userRoleMapper.findAll();
    }

    /**
    * 新增用户角色
    * @param userRole
    */
    @Override
    public int insert(UserRole userRole) {
        return userRoleMapper.insert(userRole);
    }

    /**
    * 修改用户角色
    * @param userRole
    */
    @Override
    public int update(UserRole userRole) {
        return userRoleMapper.update(userRole);
    }

    /**
    * 根据ID删除用户角色
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return userRoleMapper.deleteById(id);
    }
}
