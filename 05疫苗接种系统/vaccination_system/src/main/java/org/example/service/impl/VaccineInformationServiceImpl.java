package org.example.service.impl;

import org.example.mapper.VaccineInformationMapper;
import org.example.model.VaccineInformation;
import org.example.service.VaccineInformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * VaccineInformationServiceImpl 疫苗资讯实现类
 */
@Service
public class VaccineInformationServiceImpl implements VaccineInformationService {
    private final VaccineInformationMapper vaccineInformationMapper;

    @Autowired
    public VaccineInformationServiceImpl(VaccineInformationMapper vaccineInformationMapper) {
        this.vaccineInformationMapper = vaccineInformationMapper;
    }

    /**
    * 根据ID查询疫苗资讯
    * @param id
    */
    @Override
    public VaccineInformation findById(Integer id) {
        return vaccineInformationMapper.findById(id);
    }

    /**
    * 查询所有疫苗资讯
    */
    @Override
    public List<VaccineInformation> findAll() {
        return vaccineInformationMapper.findAll();
    }

    /**
    * 新增疫苗资讯
    * @param vaccineInformation
    */
    @Override
    public int insert(VaccineInformation vaccineInformation) {
        return vaccineInformationMapper.insert(vaccineInformation);
    }

    /**
    * 修改疫苗资讯
    * @param vaccineInformation
    */
    @Override
    public int update(VaccineInformation vaccineInformation) {
        return vaccineInformationMapper.update(vaccineInformation);
    }

    /**
    * 根据ID删除疫苗资讯
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return vaccineInformationMapper.deleteById(id);
    }
}
