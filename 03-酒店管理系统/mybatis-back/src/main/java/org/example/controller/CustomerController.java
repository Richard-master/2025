package org.example.controller;

import org.example.model.Customer;
import org.example.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Classname CustomerController
 * @Description 客户控制器，接口层
 */
@RestController
@RequestMapping("/customer")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    /**
     * 根据id查询客户
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Integer id) {
        System.out.println(id);
        return customerService.findById(id);
    }

    /**
     * 查询所有客户
     * @return
     */
    @GetMapping
    public List<Customer> getAllCustomers(Customer customer) {
        return customerService.findAll(customer);
    }

    /**
     * 添加客户
     * @param customer
     * @return
     */
    @PostMapping
    public Integer addCustomer(@RequestBody Customer customer) {
        return customerService.insert(customer);
    }

    /**
     * 更新客户
     * @param customer
     * @return
     */
    @PutMapping
    public Integer updateCustomer(@RequestBody Customer customer) {
        return customerService.update(customer);
    }

    /**
     * 根据id删除客户
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteCustomer(@PathVariable Integer id) {
        return customerService.deleteById(id);
    }
}
