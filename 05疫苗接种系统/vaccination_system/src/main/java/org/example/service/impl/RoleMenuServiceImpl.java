package org.example.service.impl;

import org.example.mapper.RoleMenuMapper;
import org.example.model.RoleMenu;
import org.example.service.RoleMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * RoleMenuServiceImpl 角色菜单实现类
 */
@Service
public class RoleMenuServiceImpl implements RoleMenuService {
    private final RoleMenuMapper roleMenuMapper;

    @Autowired
    public RoleMenuServiceImpl(RoleMenuMapper roleMenuMapper) {
        this.roleMenuMapper = roleMenuMapper;
    }

    /**
    * 根据ID查询角色菜单
    * @param id
    */
    @Override
    public RoleMenu findById(Integer id) {
        return roleMenuMapper.findById(id);
    }

    /**
    * 查询所有角色菜单
    */
    @Override
    public List<RoleMenu> findAll() {
        return roleMenuMapper.findAll();
    }

    /**
    * 新增角色菜单
    * @param roleMenu
    */
    @Override
    public int insert(RoleMenu roleMenu) {
        return roleMenuMapper.insert(roleMenu);
    }

    /**
    * 修改角色菜单
    * @param roleMenu
    */
    @Override
    public int update(RoleMenu roleMenu) {
        return roleMenuMapper.update(roleMenu);
    }

    /**
    * 根据ID删除角色菜单
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return roleMenuMapper.deleteById(id);
    }
}
