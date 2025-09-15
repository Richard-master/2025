package org.example.mapper;

import org.example.model.Vaccines;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
* 疫苗Mapper
*/
@Mapper
public interface VaccinesMapper {

    /**
    * 根据id查询
    * @param id
    * @return
    */
    @Select("SELECT * FROM vaccines WHERE id = #{id}")
    Vaccines findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<Vaccines> findAll();

    /**
    * 插入疫苗
    * @param vaccines
    * @return
    */
    int insert(Vaccines vaccines);

    /**
    * 更新疫苗
    * @param vaccines
    * @return
    */
    int update(Vaccines vaccines);

    /**
    * 根据id删除
    * @param id
    * @return
    */
    int deleteById(Integer id);
}