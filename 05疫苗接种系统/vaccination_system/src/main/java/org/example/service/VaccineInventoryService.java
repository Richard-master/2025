package org.example.service;

import org.example.model.VaccineInventory;
import java.util.List;

/**
* VaccineInventoryService 疫苗库存服务类
*/
public interface VaccineInventoryService {
    /**
    * 根据id查询
    * @param id
    */
    VaccineInventory findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<VaccineInventory> findAll();

    /**
    * 新增
    * @return
    */
    int insert(VaccineInventory vaccineInventory);
    int update(VaccineInventory vaccineInventory);
    int deleteById(Integer id);
}
