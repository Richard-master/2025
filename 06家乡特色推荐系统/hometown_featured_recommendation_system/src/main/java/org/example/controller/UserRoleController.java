package org.example.controller;

import org.example.model.UserRole;
import org.example.service.UserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/userrole")
public class UserRoleController {
    @Autowired
    private UserRoleService userRoleService;

    /**
     * 根据id查询用户角色
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public UserRole getUserRoleById(@PathVariable Integer id) {
        return userRoleService.getById(id);
    }

    /**
     * 查询所有用户角色
     * @return
     */
    @GetMapping
    public List<UserRole> getAllUserRoles() {

        return userRoleService.list();
    }

    /**
     * 添加用户角色
     * @param userRole
     * @return
     */
    @PostMapping
    public boolean addUserRole(@RequestBody UserRole userRole) {
        return userRoleService.save(userRole);
    }

    /**
     * 更新用户角色
     * @param userRole
     * @return
     */
    @PutMapping
    public boolean updateUserRole(@RequestBody UserRole userRole) {
        return userRoleService.updateById(userRole);
    }

    /**
     * 根据id删除用户角色
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public boolean deleteUserRole(@PathVariable Integer id) {
        return userRoleService.removeById(id);
    }
}
