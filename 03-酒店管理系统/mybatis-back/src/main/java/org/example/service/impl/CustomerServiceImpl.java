package org.example.service.impl;

import com.alibaba.fastjson.JSON;
import org.example.mapper.CustomerMapper;
import org.example.model.Customer;
import org.example.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.example.utils.*;

import java.util.List;

/**
 * CustomerServiceImpl 客户实现类
 */
@Service
public class CustomerServiceImpl implements CustomerService {
    private final CustomerMapper customerMapper;


    @Autowired
    public CustomerServiceImpl(CustomerMapper customerMapper) {
        this.customerMapper = customerMapper;
    }

    /**
    * 根据ID查询客户
    * @param id
    */
    @Override
    public Customer findById(Integer id) {
        // 修改读取逻辑
        String json = (String) RedisTemplateUtil.get("customer:" + id);
        if (json == null) {
            Customer customer = customerMapper.findById(id);// 从Redis中获取数据
            RedisTemplateUtil.set("customerList", JSON.toJSONString(customer));
            return customer;
        }
        return JSON.parseObject(json, Customer.class);
    }

    /**
    * 查询所有客户
    */
    @Override
    public List<Customer> findAll(Customer customer) {
        // 修改读取逻辑
        String json = (String) RedisTemplateUtil.get("customerList");
        if (json == null) {
            List<Customer> all = customerMapper.findAll(customer);// 从Redis中获取数据
            RedisTemplateUtil.set("customerList", JSON.toJSONString(all));
            return all;
        }
        return JSON.parseArray(json, Customer.class);
    }

    /**
    * 新增客户
    * @param customer
    */
    @Override
    public int insert(Customer customer) {
        return customerMapper.insert(customer);
    }

    /**
    * 修改客户
    * @param customer
    */
    @Override
    public int update(Customer customer) {
        return customerMapper.update(customer);
    }

    /**
    * 根据ID删除客户
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return customerMapper.deleteById(id);
    }
}
