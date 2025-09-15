package org.example.controller;

import org.example.model.Menu;
import org.example.model.Role;
import org.example.model.RoleMenu;
import org.example.model.UserRole;
import org.example.service.RoleMenuService;
import org.example.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Classname RoleController
 * @Description 角色控制器，接口层
 */
@RestController
@RequestMapping("/role")
public class RoleController {
    @Autowired
    private RoleService roleService;

    @Autowired
    private RoleMenuService roleMenuService;

    /**
     * 根据id查询角色
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Role getRoleById(@PathVariable Integer id) {
        return roleService.findById(id);
    }

    /**
     * 查询所有角色
     * @return
     */
    @GetMapping
    public List<Role> getAllRoles() {
        return roleService.findAll();
    }

    /**
     * 添加角色
     * @param role
     * @return
     */
    @PostMapping
    public Integer addRole(@RequestBody Role role) {
        int insert = roleService.insert(role);
        for (Menu menu : role.getMenus()) {
            RoleMenu roleMenu = new RoleMenu();
            roleMenu.setMenuId(menu.getMenuId());
            roleMenu.setRoleId(role.getRoleId());
            roleMenuService.insert(roleMenu);
        }
        return insert;
    }

    /**
     * 更新角色
     * @param role
     * @return
     */
    @PutMapping
    public Integer updateRole(@RequestBody Role role) {
        int update = roleService.update(role);
        roleMenuService.deleteById(Math.toIntExact(role.getRoleId()));
        for (Menu menu : role.getMenus()) {
            RoleMenu roleMenu = new RoleMenu();
            roleMenu.setMenuId(menu.getMenuId());
            roleMenu.setRoleId(role.getRoleId());
            roleMenuService.insert(roleMenu);
        }
        return update;
    }

    /**
     * 根据id删除角色
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteRole(@PathVariable Integer id) {
        return roleService.deleteById(id);
    }
}
