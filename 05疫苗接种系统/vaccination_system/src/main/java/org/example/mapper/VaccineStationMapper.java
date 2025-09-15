package org.example.mapper;

import org.example.model.VaccineStation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
* 疫苗站点Mapper
*/
@Mapper
public interface VaccineStationMapper {

    /**
    * 根据id查询
    * @param id
    * @return
    */
    @Select("SELECT * FROM vaccineStation WHERE id = #{id}")
    VaccineStation findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<VaccineStation> findAll(VaccineStation vaccineStation);

    /**
    * 插入疫苗站点
    * @param vaccineStation
    * @return
    */
    int insert(VaccineStation vaccineStation);

    /**
    * 更新疫苗站点
    * @param vaccineStation
    * @return
    */
    int update(VaccineStation vaccineStation);

    /**
    * 根据id删除
    * @param id
    * @return
    */
    int deleteById(Integer id);
}