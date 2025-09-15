package org.example.service.impl;

import com.alibaba.fastjson.JSON;
import org.example.mapper.OrdersMapper;
import org.example.model.Customer;
import org.example.model.Orders;
import org.example.service.OrdersService;
import org.example.utils.RedisTemplateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * OrdersServiceImpl 订单实现类
 */
@Service
public class OrdersServiceImpl implements OrdersService {
    private final OrdersMapper ordersMapper;

    @Autowired
    public OrdersServiceImpl(OrdersMapper ordersMapper) {
        this.ordersMapper = ordersMapper;
    }

    /**
    * 根据ID查询订单
    * @param id
    */
    @Override
    public Orders findById(Integer id) {
        String json = (String) RedisTemplateUtil.get("orders:" + id);
        if (json == null) {
            Orders orders = ordersMapper.findById(id);// 从Redis中获取数据
            RedisTemplateUtil.set("ordersList", JSON.toJSONString(orders));
            return orders;
        }
        return JSON.parseObject(json, Orders.class);
    }

    /**
    * 查询所有订单
    */
    @Override
    public List<Orders> findAll(Orders orders) {
        // 修改读取逻辑
        String json = (String) RedisTemplateUtil.get("orderList");
        if (json == null) {
            List<Orders> all = ordersMapper.findAll(orders);// 从Redis中获取数据
            RedisTemplateUtil.set("orderList", JSON.toJSONString(all));
            return all;
        }
        return JSON.parseArray(json, Orders.class);
    }

    /**
    * 新增订单
    * @param orders
    */
    @Override
    public int insert(Orders orders) {
        return ordersMapper.insert(orders);
    }

    /**
    * 修改订单
    * @param orders
    */
    @Override
    public int update(Orders orders) {
        return ordersMapper.update(orders);
    }

    /**
    * 根据ID删除订单
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return ordersMapper.deleteById(id);
    }
}
