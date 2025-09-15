package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.example.model.Role;
import org.example.model.User;
import org.example.model.UserRole;
import org.example.service.RoleService;
import org.example.service.UserRoleService;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.sql.Wrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private UserRoleService userRoleService;


    /**
     * 根据id查询用户
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Integer id) {
        return userService.getById(id);
    }

    /**
     * 查询所有用户
     * @return
     */
    @GetMapping
    public List<User> getAllUsers(User user) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        if (user.getUsername() != null && !user.getUsername().isEmpty()) {
            wrapper.like("username", user.getUsername());
        }
        List<User> userList = userService.list(wrapper);
        List<UserRole> userRoleList = userRoleService.list();
        List<Role> roleList = roleService.list();
        // 构建角色 ID 到角色对象的映射
        Map<Long, Role> roleIdToRoleMap = new HashMap<>();
        for (Role role : roleList) {
            roleIdToRoleMap.put(role.getRoleId(), role);
        }
        // 构建用户 ID 到角色列表的映射
        Map<Long, List<Role>> userIdToRoleListMap = new HashMap<>();
        for (UserRole userRole : userRoleList) {
            Long userId = userRole.getUserId();
            Long roleId = userRole.getRoleId();
            Role role = roleIdToRoleMap.get(roleId);
            System.out.println(role);
            if (role != null) {
                userIdToRoleListMap.computeIfAbsent(userId, k -> new ArrayList<>()).add(role);
            }
        }
        System.out.println(userIdToRoleListMap);
        // 将角色列表设置到对应的用户对象中
        for (User user1 : userList) {
            Integer userId = user1.getId();
            System.out.println(userId);
            System.out.println(userIdToRoleListMap.get(userId.longValue()));
            List<Role> roles = userIdToRoleListMap.getOrDefault(userId.longValue(), new ArrayList<>());
            System.out.println(roles);
            user1.setRoleList(roles);
        }
        return userList;
    }

    /**
     * 添加用户
     * @param user
     * @return
     */
    @PostMapping
    public boolean addUser(@RequestBody User user) {
        boolean save = userService.save(user);
        Integer id = user.getId();
        System.out.println("===========");
        List<Integer> roleIds = user.getRoleIds();
        for (Integer roleId : roleIds) {
            UserRole userRole = new UserRole();
            userRole.setUserId(id.longValue());
            userRole.setRoleId(Long.valueOf(roleId));
            userRoleService.save(userRole);
        }
        return save;
    }

    /**
     * 更新用户
     * @param user
     * @return
     */
    @PutMapping
    public boolean updateUser(@RequestBody User user) {
        boolean save = userService.updateById(user);
        Integer id = user.getId();
        System.out.println("===========");
        List<Integer> roleIds = user.getRoleIds();
        System.out.println(roleIds);
        if (roleIds == null) return save;
        for (Integer roleId : roleIds) {
            UserRole userRole = new UserRole();
            userRole.setUserId(id.longValue());
            userRole.setRoleId(Long.valueOf(roleId));
            userRoleService.save(userRole);
        }
        return save;
    }

    /**
     * 根据id删除用户
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public boolean deleteUser(@PathVariable Integer id) {
        return userService.removeById(id);
    }

    /**
     * 用户登录
     * @return
     */
    @PostMapping("/login")
    public User login(@RequestBody User user) {
        return userService.login(user.getUsername(), user.getPassword());
    }

    /**
     * 用户注册
     * @param user
     * @return
     */
    @PostMapping("/register")
    public boolean register(@RequestBody User user) {
        return userService.register(user);
    }
}
