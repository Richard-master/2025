package org.example.mapper;

import org.example.model.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface RoleMapper {
//    @Select("SELECT * FROM role WHERE id = #{id}")
    Role findByRoleId(Integer id);

    // @Select("SELECT * FROM role")
    List<Role> findAllRole();

    int insertRole(Role role);
    int updateRole(Role role);
    int deleteByRoleId(Integer id);
}
