package org.example.controller;

import org.example.model.Vaccines;
import org.example.service.VaccinesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Classname VaccinesController
 * @Description 疫苗控制器，接口层
 */
@RestController
@RequestMapping("/vaccines")
public class VaccinesController {
    @Autowired
    private VaccinesService vaccinesService;

    /**
     * 根据id查询疫苗
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Vaccines getVaccinesById(@PathVariable Integer id) {
        return vaccinesService.findById(id);
    }

    /**
     * 查询所有疫苗
     * @return
     */
    @GetMapping
    public List<Vaccines> getAllVacciness() {
        return vaccinesService.findAll();
    }

    /**
     * 添加疫苗
     * @param vaccines
     * @return
     */
    @PostMapping
    public Integer addVaccines(@RequestBody Vaccines vaccines) {
        return vaccinesService.insert(vaccines);
    }

    /**
     * 更新疫苗
     * @param vaccines
     * @return
     */
    @PutMapping
    public Integer updateVaccines(@RequestBody Vaccines vaccines) {
        return vaccinesService.update(vaccines);
    }

    /**
     * 根据id删除疫苗
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteVaccines(@PathVariable Integer id) {
        return vaccinesService.deleteById(id);
    }
}
