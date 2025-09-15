package org.example.mapper;

import org.example.model.RoleMenu;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
* 角色菜单Mapper
*/
@Mapper
public interface RoleMenuMapper {

    /**
    * 根据id查询
    * @param id
    * @return
    */
    @Select("SELECT * FROM roleMenu WHERE id = #{id}")
    RoleMenu findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<RoleMenu> findAll();

    /**
    * 插入角色菜单
    * @param roleMenu
    * @return
    */
    int insert(RoleMenu roleMenu);

    /**
    * 更新角色菜单
    * @param roleMenu
    * @return
    */
    int update(RoleMenu roleMenu);

    /**
    * 根据id删除
    * @param id
    * @return
    */
    int deleteById(Integer id);
}