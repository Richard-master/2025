package org.example.controller;

import org.example.model.Orders;
import org.example.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Classname OrdersController
 * @Description 订单控制器，接口层
 */
@RestController
@RequestMapping("/orders")
public class OrdersController {
    @Autowired
    private OrdersService ordersService;

    /**
     * 根据id查询订单
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Orders getOrdersById(@PathVariable Integer id) {
        return ordersService.findById(id);
    }

    /**
     * 查询所有订单
     * @return
     */
    @GetMapping
    public List<Orders> getAllOrderss(Orders orders) {
        return ordersService.findAll(orders);
    }

    /**
     * 添加订单
     * @param orders
     * @return
     */
    @PostMapping
    public Integer addOrders(@RequestBody Orders orders) {
        return ordersService.insert(orders);
    }

    /**
     * 更新订单
     * @param orders
     * @return
     */
    @PutMapping
    public Integer updateOrders(@RequestBody Orders orders) {
        return ordersService.update(orders);
    }

    /**
     * 根据id删除订单
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteOrders(@PathVariable Integer id) {
        return ordersService.deleteById(id);
    }
}
