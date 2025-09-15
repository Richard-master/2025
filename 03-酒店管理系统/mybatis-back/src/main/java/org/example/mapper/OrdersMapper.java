package org.example.mapper;

import org.apache.ibatis.annotations.Param;
import org.example.model.Orders;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
* 订单Mapper
*/
@Mapper
public interface OrdersMapper {

    /**
    * 根据id查询
    * @param id
    * @return
    */
    Orders findById(@Param("id") Integer id);

    /**
    * 查询所有
    * @return
    */
    List<Orders> findAll(Orders orders);

    /**
    * 插入订单
    * @param orders
    * @return
    */
    int insert(Orders orders);

    /**
    * 更新订单
    * @param orders
    * @return
    */
    int update(Orders orders);

    /**
    * 根据id删除
    * @param id
    * @return
    */
    int deleteById(Integer id);
}