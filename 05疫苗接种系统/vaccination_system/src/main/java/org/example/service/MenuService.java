package org.example.service;

import org.example.model.Menu;

import java.util.List;

public interface MenuService {
    Menu findById(Integer id);
    List<Menu> findAll();
    int insert(Menu menu);
    int update(Menu menu);
    int deleteById(Integer id);
}
