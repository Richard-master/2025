package org.example.service.impl;

import org.example.mapper.UserFeedbackMapper;
import org.example.model.UserFeedback;
import org.example.service.UserFeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * UserFeedbackServiceImpl 用户反馈实现类
 */
@Service
public class UserFeedbackServiceImpl implements UserFeedbackService {
    private final UserFeedbackMapper userFeedbackMapper;

    @Autowired
    public UserFeedbackServiceImpl(UserFeedbackMapper userFeedbackMapper) {
        this.userFeedbackMapper = userFeedbackMapper;
    }

    /**
    * 根据ID查询用户反馈
    * @param id
    */
    @Override
    public UserFeedback findById(Integer id) {
        return userFeedbackMapper.findById(id);
    }

    /**
    * 查询所有用户反馈
    */
    @Override
    public List<UserFeedback> findAll(UserFeedback userFeedback) {
        return userFeedbackMapper.findAll(userFeedback);
    }

    /**
    * 新增用户反馈
    * @param userFeedback
    */
    @Override
    public int insert(UserFeedback userFeedback) {
        return userFeedbackMapper.insert(userFeedback);
    }

    /**
    * 修改用户反馈
    * @param userFeedback
    */
    @Override
    public int update(UserFeedback userFeedback) {
        return userFeedbackMapper.update(userFeedback);
    }

    /**
    * 根据ID删除用户反馈
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return userFeedbackMapper.deleteById(id);
    }
}
