package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.example.model.Menu;
import org.example.model.Role;
import org.example.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu")
public class MenuController {
    @Autowired
    private MenuService menuService;

    /**
     * 根据id查询菜单
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Menu getMenuById(@PathVariable Integer id) {
        return menuService.getById(id);
    }

    /**
     * 查询所有菜单
     * @return
     */
    @GetMapping
    public List<Menu> getAllMenus(Menu menu) {
        QueryWrapper<Menu> wrapper = new QueryWrapper<>();
        if (menu.getMenuName() != null && !menu.getMenuName().isEmpty()) {
            wrapper.like(" menu_name", menu.getMenuName());
        }
        return menuService.list(wrapper);
    }

    /**
     * 添加菜单
     * @param menu
     * @return
     */
    @PostMapping
    public boolean addMenu(@RequestBody Menu menu) {
        return menuService.save(menu);
    }

    /**
     * 更新菜单
     * @param menu
     * @return
     */
    @PutMapping
    public boolean updateMenu(@RequestBody Menu menu) {
        return menuService.updateById(menu);
    }

    /**
     * 根据id删除菜单
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public boolean deleteMenu(@PathVariable Integer id) {
        return menuService.removeById(id);
    }
}
