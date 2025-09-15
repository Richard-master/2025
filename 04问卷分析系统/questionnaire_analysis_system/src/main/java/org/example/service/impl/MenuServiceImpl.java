package org.example.service.impl;

import org.example.mapper.MenuMapper;
import org.example.model.Menu;
import org.example.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuServiceImpl implements MenuService {
    private final MenuMapper menuMapper;

    @Autowired
    public MenuServiceImpl(MenuMapper menuMapper) {
        this.menuMapper = menuMapper;
    }

    @Override
    public Menu findById(Integer id) {
        return menuMapper.findByMenuId(id);
    }

    @Override
    public List<Menu> findAll(Menu menu) {
        return menuMapper.findAllMenu(menu);
    }

    @Override
    public int insert(Menu menu) {
        return menuMapper.insertMenu(menu);
    }

    @Override
    public int update(Menu menu) {
        return menuMapper.updateMenu(menu);
    }

    @Override
    public int deleteById(Integer id) {
        return menuMapper.deleteByMenuId(id);
    }
}
