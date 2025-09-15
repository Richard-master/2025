package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.example.model.*;
import org.example.service.MenuService;
import org.example.service.RoleMenuService;
import org.example.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/role")
public class RoleController {
    @Autowired
    private RoleService roleService;

    @Autowired
    private RoleMenuService roleMenuService;

    @Autowired
    private MenuService menuService;

    /**
     * 根据id查询角色
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Role getRoleById(@PathVariable Integer id) {
        return roleService.getById(id);
    }

    /**
     * 查询所有角色
     * @return
     */
    @GetMapping
    public List<Role> getAllRoles(Role role) {
        QueryWrapper<Role> wrapper = new QueryWrapper<>();
        if (role.getRoleName() != null && !role.getRoleName().isEmpty()) {
            wrapper.like("role_name", role.getRoleName());
        }
        List<Role> roleList = roleService.list(wrapper);;


        List<RoleMenu> roleMenuList = roleMenuService.list();

        List<Menu> menuList = menuService.list();
// 构建菜单 ID 到菜单对象的映射
        Map<Long, Menu> menuIdToMenuMap = new HashMap<>();
        for (Menu menu : menuList) {
            menuIdToMenuMap.put(menu.getMenuId(), menu);
        }

        // 构建角色 ID 到菜单列表的映射
        Map<Long, List<Menu>> roleIdToMenuListMap = new HashMap<>();
        for (RoleMenu roleMenu : roleMenuList) {
            Long roleId = roleMenu.getRoleId();
            Long menuId = roleMenu.getMenuId();
            Menu menu = menuIdToMenuMap.get(menuId);
            if (menu != null) {
                roleIdToMenuListMap.computeIfAbsent(roleId, k -> new ArrayList<>()).add(menu);
            }
        }

        // 将菜单列表设置到对应的角色对象中
        for (Role role1 : roleList) {
            Long roleId = role1.getRoleId();
            List<Menu> menus = roleIdToMenuListMap.getOrDefault(roleId, new ArrayList<>());
            role1.setMenuList(menus);
        }

        return roleList;
    }

    /**
     * 添加角色
     * @param role
     * @return
     */
    @PostMapping
    public boolean addRole(@RequestBody Role role) {

        boolean save = roleService.save(role);

        System.out.println(role);

        Long id = role.getRoleId();

        System.out.println("id="+id);
        List<Integer> menuIds = role.getMenuIds();
        for (Integer menuId : menuIds) {
            RoleMenu roleMenu = new RoleMenu();
            roleMenu.setMenuId(menuId.longValue());
            roleMenu.setRoleId(id);
            roleMenuService.save(roleMenu);
        }
        return save;
    }

    /**
     * 更新角色
     * @param role
     * @return
     */
    @PutMapping
    public boolean updateRole(@RequestBody Role role) {
        boolean save = roleService.updateById(role);
        Long id = role.getRoleId();
        System.out.println("===========");
        List<Integer> menuIds = role.getMenuIds();
        for (Integer menuId : menuIds) {
            RoleMenu roleMenu = new RoleMenu();
            roleMenu.setMenuId(menuId.longValue());
            roleMenu.setRoleId(id);
            roleMenuService.save(roleMenu);
        }
        return save;
    }

    /**
     * 根据id删除角色
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public boolean deleteRole(@PathVariable Integer id) {
        return roleService.removeById(id);
    }
}
