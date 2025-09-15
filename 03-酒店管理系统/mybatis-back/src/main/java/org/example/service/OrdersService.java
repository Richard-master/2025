package org.example.service;

import org.example.model.Orders;
import java.util.List;

/**
* OrdersService 订单服务类
*/
public interface OrdersService {
    /**
    * 根据id查询
    * @param id
    */
    Orders findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<Orders> findAll(Orders orders);

    /**
    * 新增
    * @return
    */
    int insert(Orders orders);
    int update(Orders orders);
    int deleteById(Integer id);
}
