package org.example.controller;

import org.example.model.RoleMenu;
import org.example.service.RoleMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
        return roleMenuService.getById(id);
    }

    /**
     * 查询所有角色菜单
     * @return
     */
    @GetMapping
    public List<RoleMenu> getAllRoleMenus() {
        return roleMenuService.list();
    }

    /**
     * 添加角色菜单
     * @param roleMenu
     * @return
     */
    @PostMapping
    public boolean addRoleMenu(@RequestBody RoleMenu roleMenu) {
        return roleMenuService.save(roleMenu);
    }

    /**
     * 更新角色菜单
     * @param roleMenu
     * @return
     */
    @PutMapping
    public boolean updateRoleMenu(@RequestBody RoleMenu roleMenu) {
        return roleMenuService.updateById(roleMenu);
    }

    /**
     * 根据id删除角色菜单
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public boolean deleteRoleMenu(@PathVariable Integer id) {
        return roleMenuService.removeById(id);
    }
}
