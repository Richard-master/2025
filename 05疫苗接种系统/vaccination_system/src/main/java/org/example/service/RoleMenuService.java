package org.example.service;

import org.example.model.RoleMenu;
import java.util.List;

/**
* RoleMenuService 角色菜单服务类
*/
public interface RoleMenuService {
    /**
    * 根据id查询
    * @param id
    */
    RoleMenu findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<RoleMenu> findAll();

    /**
    * 新增
    * @return
    */
    int insert(RoleMenu roleMenu);
    int update(RoleMenu roleMenu);
    int deleteById(Integer id);
}
