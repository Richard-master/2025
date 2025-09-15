package org.example.controller;

import org.example.model.VaccineStation;
import org.example.service.VaccineStationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Classname VaccineStationController
 * @Description 疫苗站点控制器，接口层
 */
@RestController
@RequestMapping("/vaccinestation")
public class VaccineStationController {
    @Autowired
    private VaccineStationService vaccineStationService;

    /**
     * 根据id查询疫苗站点
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public VaccineStation getVaccineStationById(@PathVariable Integer id) {
        return vaccineStationService.findById(id);
    }

    /**
     * 查询所有疫苗站点
     * @return
     */
    @GetMapping
    public List<VaccineStation> getAllVaccineStations(VaccineStation vaccineStation) {
        return vaccineStationService.findAll(vaccineStation);
    }

    /**
     * 添加疫苗站点
     * @param vaccineStation
     * @return
     */
    @PostMapping
    public Integer addVaccineStation(@RequestBody VaccineStation vaccineStation) {
        return vaccineStationService.insert(vaccineStation);
    }

    /**
     * 更新疫苗站点
     * @param vaccineStation
     * @return
     */
    @PutMapping
    public Integer updateVaccineStation(@RequestBody VaccineStation vaccineStation) {
        System.out.println(vaccineStation);
        return vaccineStationService.update(vaccineStation);
    }

    /**
     * 根据id删除疫苗站点
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteVaccineStation(@PathVariable Integer id) {
        return vaccineStationService.deleteById(id);
    }
}
