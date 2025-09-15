package org.example.controller;

import org.example.model.RoleMenu;
import org.example.service.RoleMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Classname RoleMenuController
 * @Description 角色菜单控制器，接口层
 */
@RestController
@RequestMapping("/rolemenu")
public class RoleMenuController {
    @Autowired
    private RoleMenuService roleMenuService;

    /**
     * 根据id查询角色菜单
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public RoleMenu getRoleMenuById(@PathVariable Integer id) {
        return roleMenuService.findById(id);
    }

    /**
     * 查询所有角色菜单
     * @return
     */
    @GetMapping
    public List<RoleMenu> getAllRoleMenus() {
        return roleMenuService.findAll();
    }

    /**
     * 添加角色菜单
     * @param roleMenu
     * @return
     */
    @PostMapping
    public Integer addRoleMenu(@RequestBody RoleMenu roleMenu) {
        return roleMenuService.insert(roleMenu);
    }

    /**
     * 更新角色菜单
     * @param roleMenu
     * @return
     */
    @PutMapping
    public Integer updateRoleMenu(@RequestBody RoleMenu roleMenu) {
        return roleMenuService.update(roleMenu);
    }

    /**
     * 根据id删除角色菜单
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteRoleMenu(@PathVariable Integer id) {
        return roleMenuService.deleteById(id);
    }
}
