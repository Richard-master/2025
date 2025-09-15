package org.example.service;

import org.example.model.Menu;
import java.util.List;

/**
* MenuService 菜单服务类
*/
public interface MenuService {
    /**
    * 根据id查询
    * @param id
    */
    Menu findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<Menu> findAll(Menu menu);

    /**
    * 新增
    * @return
    */
    int insert(Menu menu);
    int update(Menu menu);
    int deleteById(Integer id);
}
