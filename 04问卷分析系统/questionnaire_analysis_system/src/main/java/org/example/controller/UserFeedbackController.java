package org.example.controller;

import org.example.model.UserFeedback;
import org.example.service.UserFeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * @Classname UserFeedbackController
 * @Description 用户反馈控制器，接口层
 */
@RestController
@RequestMapping("/userfeedback")
public class UserFeedbackController {
    @Autowired
    private UserFeedbackService userFeedbackService;

    /**
     * 根据id查询用户反馈
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public UserFeedback getUserFeedbackById(@PathVariable Integer id) {
        return userFeedbackService.findById(id);
    }

    /**
     * 查询所有用户反馈
     * @return
     */
    @GetMapping
    public List<UserFeedback> getAllUserFeedbacks(UserFeedback userFeedback) {
        return userFeedbackService.findAll(userFeedback);
    }

    /**
     * 添加用户反馈
     * @param userFeedback
     * @return
     */
    @PostMapping
    public Integer addUserFeedback(@RequestBody UserFeedback userFeedback) {
        userFeedback.setCreateTime(new Date());
        return userFeedbackService.insert(userFeedback);
    }

    /**
     * 更新用户反馈
     * @param userFeedback
     * @return
     */
    @PutMapping
    public Integer updateUserFeedback(@RequestBody UserFeedback userFeedback) {
        return userFeedbackService.update(userFeedback);
    }

    /**
     * 根据id删除用户反馈
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteUserFeedback(@PathVariable Integer id) {
        return userFeedbackService.deleteById(id);
    }
}
