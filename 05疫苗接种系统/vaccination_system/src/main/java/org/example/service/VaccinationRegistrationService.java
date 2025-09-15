package org.example.service;

import org.example.model.VaccinationRegistration;
import java.util.List;

/**
* VaccinationRegistrationService 接种登记服务类
*/
public interface VaccinationRegistrationService {
    /**
    * 根据id查询
    * @param id
    */
    VaccinationRegistration findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<VaccinationRegistration> findAll();

    /**
    * 新增
    * @return
    */
    int insert(VaccinationRegistration vaccinationRegistration);
    int update(VaccinationRegistration vaccinationRegistration);
    int deleteById(Integer id);
}
