package org.example.controller;

import org.example.model.Menu;
import org.example.service.MenuService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menus")
public class MenuController {
    @Autowired
    private MenuService menuService;

    @GetMapping("/{id}")
    public Menu getMenuById(@PathVariable Integer id) {
        return menuService.findById(id);
    }

    @GetMapping
    public List<Menu> getAllMenus(Menu menu) {
        return menuService.findAll(menu);
    }

    @PostMapping
    public Integer addMenu(@RequestBody Menu menu) {
        return menuService.insert(menu);
    }

    @PutMapping
    public Integer updateMenu(@RequestBody Menu menu) {
        return menuService.update(menu);
    }

    @DeleteMapping("/{id}")
    public Integer deleteMenu(@PathVariable Integer id) {
        return menuService.deleteById(id);
    }
}
