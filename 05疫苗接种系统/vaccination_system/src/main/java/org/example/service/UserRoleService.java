package org.example.service;

import org.example.model.UserRole;
import java.util.List;

/**
* UserRoleService 用户角色服务类
*/
public interface UserRoleService {
    /**
    * 根据id查询
    * @param id
    */
    UserRole findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<UserRole> findAll();

    /**
    * 新增
    * @return
    */
    int insert(UserRole userRole);
    int update(UserRole userRole);
    int deleteById(Integer id);
}
