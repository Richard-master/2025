package org.example.mapper;

import org.example.model.Menu;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface MenuMapper {

//    @Select("SELECT * FROM menu WHERE id = #{id}")
    Menu findByMenuId(Integer id);

    List<Menu> findAllMenu();

    int insertMenu(Menu menu);

    int updateMenu(Menu menu);

    int deleteByMenuId(Integer id);
}
