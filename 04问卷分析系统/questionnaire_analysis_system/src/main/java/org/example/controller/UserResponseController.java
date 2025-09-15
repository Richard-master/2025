package org.example.controller;

import org.example.model.UserResponse;
import org.example.service.UserResponseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * @Classname UserResponseController
 * @Description 用户回答控制器，接口层
 */
@RestController
@RequestMapping("/userresponse")
public class UserResponseController {
    @Autowired
    private UserResponseService userResponseService;

    /**
     * 根据id查询用户回答
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public UserResponse getUserResponseById(@PathVariable Integer id) {
        return userResponseService.findById(id);
    }

    /**
     * 查询所有用户回答
     * @return
     */
    @GetMapping
    public List<UserResponse> getAllUserResponses(UserResponse userResponse) {
        return userResponseService.findAll(userResponse);
    }

    /**
     * 添加用户回答
     * @param userResponse
     * @return
     */
    @PostMapping
    public Integer addUserResponse(@RequestBody UserResponse userResponse) {
        userResponse.setCreateTime(new Date());
        return userResponseService.insert(userResponse);
    }

    /**
     * 更新用户回答
     * @param userResponse
     * @return
     */
    @PutMapping
    public Integer updateUserResponse(@RequestBody UserResponse userResponse) {
        return userResponseService.update(userResponse);
    }

    /**
     * 根据id删除用户回答
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteUserResponse(@PathVariable Integer id) {
        return userResponseService.deleteById(id);
    }
}
