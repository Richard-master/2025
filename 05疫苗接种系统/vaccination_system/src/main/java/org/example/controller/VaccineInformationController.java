package org.example.controller;

import org.example.model.VaccineInformation;
import org.example.service.VaccineInformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * @Classname VaccineInformationController
 * @Description 疫苗资讯控制器，接口层
 */
@RestController
@RequestMapping("/vaccineinformation")
public class VaccineInformationController {
    @Autowired
    private VaccineInformationService vaccineInformationService;

    /**
     * 根据id查询疫苗资讯
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public VaccineInformation getVaccineInformationById(@PathVariable Integer id) {
        return vaccineInformationService.findById(id);
    }

    /**
     * 查询所有疫苗资讯
     * @return
     */
    @GetMapping
    public List<VaccineInformation> getAllVaccineInformations() {
        return vaccineInformationService.findAll();
    }

    /**
     * 添加疫苗资讯
     * @param vaccineInformation
     * @return
     */
    @PostMapping
    public Integer addVaccineInformation(@RequestBody VaccineInformation vaccineInformation) {
        vaccineInformation.setCreateTime(new Date());
        return vaccineInformationService.insert(vaccineInformation);
    }

    /**
     * 更新疫苗资讯
     * @param vaccineInformation
     * @return
     */
    @PutMapping
    public Integer updateVaccineInformation(@RequestBody VaccineInformation vaccineInformation) {
        return vaccineInformationService.update(vaccineInformation);
    }

    /**
     * 根据id删除疫苗资讯
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteVaccineInformation(@PathVariable Integer id) {
        return vaccineInformationService.deleteById(id);
    }
}
