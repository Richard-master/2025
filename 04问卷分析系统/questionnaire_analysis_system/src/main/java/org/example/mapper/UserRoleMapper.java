package org.example.mapper;

import org.example.model.UserRole;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
* 用户角色Mapper
*/
@Mapper
public interface UserRoleMapper {

    /**
    * 根据id查询
    * @param id
    * @return
    */
    @Select("SELECT * FROM userRole WHERE id = #{id}")
    UserRole findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<UserRole> findAll();

    /**
    * 插入用户角色
    * @param userRole
    * @return
    */
    int insert(UserRole userRole);

    /**
    * 更新用户角色
    * @param userRole
    * @return
    */
    int update(UserRole userRole);

    /**
    * 根据id删除
    * @param id
    * @return
    */
    int deleteById(Integer id);
}