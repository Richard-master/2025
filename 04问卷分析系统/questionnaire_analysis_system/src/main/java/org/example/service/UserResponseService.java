package org.example.service;

import org.example.model.UserResponse;
import java.util.List;

/**
* UserResponseService 用户回答服务类
*/
public interface UserResponseService {
    /**
    * 根据id查询
    * @param id
    */
    UserResponse findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<UserResponse> findAll(UserResponse userResponse);

    /**
    * 新增
    * @return
    */
    int insert(UserResponse userResponse);
    int update(UserResponse userResponse);
    int deleteById(Integer id);
}
