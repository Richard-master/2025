package org.example.service;

import org.example.model.VaccineInformation;
import java.util.List;

/**
* VaccineInformationService 疫苗资讯服务类
*/
public interface VaccineInformationService {
    /**
    * 根据id查询
    * @param id
    */
    VaccineInformation findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<VaccineInformation> findAll();

    /**
    * 新增
    * @return
    */
    int insert(VaccineInformation vaccineInformation);
    int update(VaccineInformation vaccineInformation);
    int deleteById(Integer id);
}
