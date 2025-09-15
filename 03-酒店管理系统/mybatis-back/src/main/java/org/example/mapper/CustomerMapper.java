package org.example.mapper;

import org.apache.ibatis.annotations.Param;
import org.example.model.Customer;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
* 客户Mapper
*/
@Mapper
public interface CustomerMapper {

    /**
    * 根据id查询
    * @param id
    * @return
    */
    Customer findById(@Param("id") Integer id);

    /**
    * 查询所有
    * @return
    */
    List<Customer> findAll(Customer customer);

    /**
    * 插入客户
    * @param customer
    * @return
    */
    int insert(Customer customer);

    /**
    * 更新客户
    * @param customer
    * @return
    */
    int update(Customer customer);

    /**
    * 根据id删除
    * @param id
    * @return
    */
    int deleteById(Integer id);
}