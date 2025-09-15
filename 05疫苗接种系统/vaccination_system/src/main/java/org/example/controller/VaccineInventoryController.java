package org.example.controller;

import org.example.model.VaccineInventory;
import org.example.service.VaccineInventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Classname VaccineInventoryController
 * @Description 疫苗库存控制器，接口层
 */
@RestController
@RequestMapping("/vaccineinventory")
public class VaccineInventoryController {
    @Autowired
    private VaccineInventoryService vaccineInventoryService;

    /**
     * 根据id查询疫苗库存
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public VaccineInventory getVaccineInventoryById(@PathVariable Integer id) {
        return vaccineInventoryService.findById(id);
    }

    /**
     * 查询所有疫苗库存
     * @return
     */
    @GetMapping
    public List<VaccineInventory> getAllVaccineInventorys() {
        return vaccineInventoryService.findAll();
    }

    /**
     * 添加疫苗库存
     * @param vaccineInventory
     * @return
     */
    @PostMapping
    public Integer addVaccineInventory(@RequestBody VaccineInventory vaccineInventory) {
        return vaccineInventoryService.insert(vaccineInventory);
    }

    /**
     * 更新疫苗库存
     * @param vaccineInventory
     * @return
     */
    @PutMapping
    public Integer updateVaccineInventory(@RequestBody VaccineInventory vaccineInventory) {
        return vaccineInventoryService.update(vaccineInventory);
    }

    /**
     * 根据id删除疫苗库存
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteVaccineInventory(@PathVariable Integer id) {
        return vaccineInventoryService.deleteById(id);
    }
}
