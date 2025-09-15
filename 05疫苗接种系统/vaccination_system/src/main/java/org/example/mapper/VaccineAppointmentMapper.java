package org.example.mapper;

import org.example.model.VaccineAppointment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
* 疫苗预约Mapper
*/
@Mapper
public interface VaccineAppointmentMapper {

    /**
    * 根据id查询
    * @param id
    * @return
    */
    @Select("SELECT * FROM vaccine_appointment WHERE id = #{id}")
    VaccineAppointment findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<VaccineAppointment> findAll();

    /**
    * 插入疫苗预约
    * @param vaccineAppointment
    * @return
    */
    int insert(VaccineAppointment vaccineAppointment);

    /**
    * 更新疫苗预约
    * @param vaccineAppointment
    * @return
    */
    int update(VaccineAppointment vaccineAppointment);

    /**
    * 根据id删除
    * @param id
    * @return
    */
    int deleteById(Integer id);
}