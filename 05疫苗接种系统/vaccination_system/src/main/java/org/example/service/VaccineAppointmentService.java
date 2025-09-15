package org.example.service;

import org.example.model.VaccineAppointment;
import java.util.List;

/**
* VaccineAppointmentService 疫苗预约服务类
*/
public interface VaccineAppointmentService {
    /**
    * 根据id查询
    * @param id
    */
    VaccineAppointment findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<VaccineAppointment> findAll();

    /**
    * 新增
    * @return
    */
    int insert(VaccineAppointment vaccineAppointment);
    int update(VaccineAppointment vaccineAppointment);
    int deleteById(Integer id);
}
