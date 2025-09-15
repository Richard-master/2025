package org.example.mapper;

import org.example.model.VaccineInventory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
* 疫苗库存Mapper
*/
@Mapper
public interface VaccineInventoryMapper {

    /**
    * 根据id查询
    * @param id
    * @return
    */
    @Select("SELECT * FROM vaccineInventory WHERE id = #{id}")
    VaccineInventory findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<VaccineInventory> findAll();

    /**
    * 插入疫苗库存
    * @param vaccineInventory
    * @return
    */
    int insert(VaccineInventory vaccineInventory);

    /**
    * 更新疫苗库存
    * @param vaccineInventory
    * @return
    */
    int update(VaccineInventory vaccineInventory);

    /**
    * 根据id删除
    * @param id
    * @return
    */
    int deleteById(Integer id);
}