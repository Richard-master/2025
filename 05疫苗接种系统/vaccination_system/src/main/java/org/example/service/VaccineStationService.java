package org.example.service;

import org.example.model.VaccineStation;
import java.util.List;

/**
* VaccineStationService 疫苗站点服务类
*/
public interface VaccineStationService {
    /**
    * 根据id查询
    * @param id
    */
    VaccineStation findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<VaccineStation> findAll(VaccineStation vaccineStation);

    /**
    * 新增
    * @return
    */
    int insert(VaccineStation vaccineStation);
    int update(VaccineStation vaccineStation);
    int deleteById(Integer id);
}
