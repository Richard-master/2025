package org.example.service;

import org.example.model.Customer;
import java.util.List;

/**
* CustomerService 客户服务类
*/
public interface CustomerService {
    /**
    * 根据id查询
    * @param id
    */
    Customer findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<Customer> findAll(Customer customer);

    /**
    * 新增
    * @return
    */
    int insert(Customer customer);
    int update(Customer customer);
    int deleteById(Integer id);
}
