package org.example.controller;

import org.example.model.VaccineAppointment;
import org.example.service.VaccineAppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Classname VaccineAppointmentController
 * @Description 疫苗预约控制器，接口层
 */
@RestController
@RequestMapping("/vaccineappointment")
public class VaccineAppointmentController {
    @Autowired
    private VaccineAppointmentService vaccineAppointmentService;

    /**
     * 根据id查询疫苗预约
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public VaccineAppointment getVaccineAppointmentById(@PathVariable Integer id) {
        return vaccineAppointmentService.findById(id);
    }

    /**
     * 查询所有疫苗预约
     * @return
     */
    @GetMapping
    public List<VaccineAppointment> getAllVaccineAppointments() {
        return vaccineAppointmentService.findAll();
    }

    /**
     * 添加疫苗预约
     * @param vaccineAppointment
     * @return
     */
    @PostMapping
    public Integer addVaccineAppointment(@RequestBody VaccineAppointment vaccineAppointment) {
        return vaccineAppointmentService.insert(vaccineAppointment);
    }

    /**
     * 更新疫苗预约
     * @param vaccineAppointment
     * @return
     */
    @PutMapping
    public Integer updateVaccineAppointment(@RequestBody VaccineAppointment vaccineAppointment) {
        return vaccineAppointmentService.update(vaccineAppointment);
    }

    /**
     * 根据id删除疫苗预约
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteVaccineAppointment(@PathVariable Integer id) {
        return vaccineAppointmentService.deleteById(id);
    }
}
