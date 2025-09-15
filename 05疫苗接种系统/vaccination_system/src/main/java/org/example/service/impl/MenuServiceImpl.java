package org.example.service.impl;

import org.example.mapper.MenuMapper;
import org.example.model.Menu;
import org.example.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * MenuServiceImpl 菜单实现类
 */
@Service
public class MenuServiceImpl implements MenuService {
    private final MenuMapper menuMapper;

    @Autowired
    public MenuServiceImpl(MenuMapper menuMapper) {
        this.menuMapper = menuMapper;
    }

    /**
    * 根据ID查询菜单
    * @param id
    */
    @Override
    public Menu findById(Integer id) {
        return menuMapper.findByMenuId(id);
    }

    /**
    * 查询所有菜单
    */
    @Override
    public List<Menu> findAll() {
        return menuMapper.findAllMenu();
    }

    /**
    * 新增菜单
    * @param menu
    */
    @Override
    public int insert(Menu menu) {
        return menuMapper.insertMenu(menu);
    }

    /**
    * 修改菜单
    * @param menu
    */
    @Override
    public int update(Menu menu) {
        return menuMapper.updateMenu(menu);
    }

    /**
    * 根据ID删除菜单
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return menuMapper.deleteByMenuId(id);
    }
}
