package org.example.service.impl;

import org.example.mapper.VaccinationRegistrationMapper;
import org.example.model.VaccinationRegistration;
import org.example.service.VaccinationRegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * VaccinationRegistrationServiceImpl 接种登记实现类
 */
@Service
public class VaccinationRegistrationServiceImpl implements VaccinationRegistrationService {
    private final VaccinationRegistrationMapper vaccinationRegistrationMapper;

    @Autowired
    public VaccinationRegistrationServiceImpl(VaccinationRegistrationMapper vaccinationRegistrationMapper) {
        this.vaccinationRegistrationMapper = vaccinationRegistrationMapper;
    }

    /**
    * 根据ID查询接种登记
    * @param id
    */
    @Override
    public VaccinationRegistration findById(Integer id) {
        return vaccinationRegistrationMapper.findById(id);
    }

    /**
    * 查询所有接种登记
    */
    @Override
    public List<VaccinationRegistration> findAll() {
        return vaccinationRegistrationMapper.findAll();
    }

    /**
    * 新增接种登记
    * @param vaccinationRegistration
    */
    @Override
    public int insert(VaccinationRegistration vaccinationRegistration) {
        return vaccinationRegistrationMapper.insert(vaccinationRegistration);
    }

    /**
    * 修改接种登记
    * @param vaccinationRegistration
    */
    @Override
    public int update(VaccinationRegistration vaccinationRegistration) {
        return vaccinationRegistrationMapper.update(vaccinationRegistration);
    }

    /**
    * 根据ID删除接种登记
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return vaccinationRegistrationMapper.deleteById(id);
    }
}
