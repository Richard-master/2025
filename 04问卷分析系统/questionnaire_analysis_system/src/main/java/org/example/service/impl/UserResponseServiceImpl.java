package org.example.service.impl;

import org.example.mapper.UserResponseMapper;
import org.example.model.UserResponse;
import org.example.service.UserResponseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * UserResponseServiceImpl 用户回答实现类
 */
@Service
public class UserResponseServiceImpl implements UserResponseService {
    private final UserResponseMapper userResponseMapper;

    @Autowired
    public UserResponseServiceImpl(UserResponseMapper userResponseMapper) {
        this.userResponseMapper = userResponseMapper;
    }

    /**
    * 根据ID查询用户回答
    * @param id
    */
    @Override
    public UserResponse findById(Integer id) {
        return userResponseMapper.findById(id);
    }

    /**
    * 查询所有用户回答
    */
    @Override
    public List<UserResponse> findAll(UserResponse userResponse) {
        return userResponseMapper.findAll(userResponse);
    }

    /**
    * 新增用户回答
    * @param userResponse
    */
    @Override
    public int insert(UserResponse userResponse) {
        return userResponseMapper.insert(userResponse);
    }

    /**
    * 修改用户回答
    * @param userResponse
    */
    @Override
    public int update(UserResponse userResponse) {
        return userResponseMapper.update(userResponse);
    }

    /**
    * 根据ID删除用户回答
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return userResponseMapper.deleteById(id);
    }
}
