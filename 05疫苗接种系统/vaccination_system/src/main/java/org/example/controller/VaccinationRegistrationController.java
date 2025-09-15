package org.example.controller;

import org.example.model.VaccinationRegistration;
import org.example.service.VaccinationRegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Classname VaccinationRegistrationController
 * @Description 接种登记控制器，接口层
 */
@RestController
@RequestMapping("/vaccinationregistration")
public class VaccinationRegistrationController {
    @Autowired
    private VaccinationRegistrationService vaccinationRegistrationService;

    /**
     * 根据id查询接种登记
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public VaccinationRegistration getVaccinationRegistrationById(@PathVariable Integer id) {
        return vaccinationRegistrationService.findById(id);
    }

    /**
     * 查询所有接种登记
     * @return
     */
    @GetMapping
    public List<VaccinationRegistration> getAllVaccinationRegistrations() {
        return vaccinationRegistrationService.findAll();
    }

    /**
     * 添加接种登记
     * @param vaccinationRegistration
     * @return
     */
    @PostMapping
    public Integer addVaccinationRegistration(@RequestBody VaccinationRegistration vaccinationRegistration) {
        return vaccinationRegistrationService.insert(vaccinationRegistration);
    }

    /**
     * 更新接种登记
     * @param vaccinationRegistration
     * @return
     */
    @PutMapping
    public Integer updateVaccinationRegistration(@RequestBody VaccinationRegistration vaccinationRegistration) {
        return vaccinationRegistrationService.update(vaccinationRegistration);
    }

    /**
     * 根据id删除接种登记
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteVaccinationRegistration(@PathVariable Integer id) {
        return vaccinationRegistrationService.deleteById(id);
    }
}
