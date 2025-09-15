package org.example.controller;

import org.example.model.UserRole;
import org.example.service.UserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Classname UserRoleController
 * @Description 用户角色控制器，接口层
 */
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
        return userRoleService.findById(id);
    }

    /**
     * 查询所有用户角色
     * @return
     */
    @GetMapping
    public List<UserRole> getAllUserRoles() {
        return userRoleService.findAll();
    }

    /**
     * 添加用户角色
     * @param userRole
     * @return
     */
    @PostMapping
    public Integer addUserRole(@RequestBody UserRole userRole) {
        return userRoleService.insert(userRole);
    }

    /**
     * 更新用户角色
     * @param userRole
     * @return
     */
    @PutMapping
    public Integer updateUserRole(@RequestBody UserRole userRole) {
        return userRoleService.update(userRole);
    }

    /**
     * 根据id删除用户角色
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteUserRole(@PathVariable Integer id) {
        return userRoleService.deleteById(id);
    }
}
