package org.example.mapper;

import org.example.model.VaccinationRegistration;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
* 接种登记Mapper
*/
@Mapper
public interface VaccinationRegistrationMapper {

    /**
    * 根据id查询
    * @param id
    * @return
    */
    @Select("SELECT * FROM vaccinationRegistration WHERE id = #{id}")
    VaccinationRegistration findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<VaccinationRegistration> findAll();

    /**
    * 插入接种登记
    * @param vaccinationRegistration
    * @return
    */
    int insert(VaccinationRegistration vaccinationRegistration);

    /**
    * 更新接种登记
    * @param vaccinationRegistration
    * @return
    */
    int update(VaccinationRegistration vaccinationRegistration);

    /**
    * 根据id删除
    * @param id
    * @return
    */
    int deleteById(Integer id);
}