package org.example.mapper;

import org.example.model.VaccineInformation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
* 疫苗资讯Mapper
*/
@Mapper
public interface VaccineInformationMapper {

    /**
    * 根据id查询
    * @param id
    * @return
    */
    @Select("SELECT * FROM vaccineInformation WHERE id = #{id}")
    VaccineInformation findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<VaccineInformation> findAll();

    /**
    * 插入疫苗资讯
    * @param vaccineInformation
    * @return
    */
    int insert(VaccineInformation vaccineInformation);

    /**
    * 更新疫苗资讯
    * @param vaccineInformation
    * @return
    */
    int update(VaccineInformation vaccineInformation);

    /**
    * 根据id删除
    * @param id
    * @return
    */
    int deleteById(Integer id);
}