package org.example.service;

import org.example.model.Vaccines;
import java.util.List;

/**
* VaccinesService 疫苗服务类
*/
public interface VaccinesService {
    /**
    * 根据id查询
    * @param id
    */
    Vaccines findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<Vaccines> findAll();

    /**
    * 新增
    * @return
    */
    int insert(Vaccines vaccines);
    int update(Vaccines vaccines);
    int deleteById(Integer id);
}
