package org.example.service.impl;

import org.example.mapper.VaccineAppointmentMapper;
import org.example.model.VaccineAppointment;
import org.example.service.VaccineAppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * VaccineAppointmentServiceImpl 疫苗预约实现类
 */
@Service
public class VaccineAppointmentServiceImpl implements VaccineAppointmentService {
    private final VaccineAppointmentMapper vaccineAppointmentMapper;

    @Autowired
    public VaccineAppointmentServiceImpl(VaccineAppointmentMapper vaccineAppointmentMapper) {
        this.vaccineAppointmentMapper = vaccineAppointmentMapper;
    }

    /**
    * 根据ID查询疫苗预约
    * @param id
    */
    @Override
    public VaccineAppointment findById(Integer id) {
        return vaccineAppointmentMapper.findById(id);
    }

    /**
    * 查询所有疫苗预约
    */
    @Override
    public List<VaccineAppointment> findAll() {
        return vaccineAppointmentMapper.findAll();
    }

    /**
    * 新增疫苗预约
    * @param vaccineAppointment
    */
    @Override
    public int insert(VaccineAppointment vaccineAppointment) {
        return vaccineAppointmentMapper.insert(vaccineAppointment);
    }

    /**
    * 修改疫苗预约
    * @param vaccineAppointment
    */
    @Override
    public int update(VaccineAppointment vaccineAppointment) {
        return vaccineAppointmentMapper.update(vaccineAppointment);
    }

    /**
    * 根据ID删除疫苗预约
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return vaccineAppointmentMapper.deleteById(id);
    }
}
