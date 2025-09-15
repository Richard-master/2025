package org.example.service.impl;

import org.example.mapper.VaccineStationMapper;
import org.example.model.VaccineStation;
import org.example.service.VaccineStationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * VaccineStationServiceImpl 疫苗站点实现类
 */
@Service
public class VaccineStationServiceImpl implements VaccineStationService {
    private final VaccineStationMapper vaccineStationMapper;

    @Autowired
    public VaccineStationServiceImpl(VaccineStationMapper vaccineStationMapper) {
        this.vaccineStationMapper = vaccineStationMapper;
    }

    /**
    * 根据ID查询疫苗站点
    * @param id
    */
    @Override
    public VaccineStation findById(Integer id) {
        return vaccineStationMapper.findById(id);
    }

    /**
    * 查询所有疫苗站点
    */
    @Override
    public List<VaccineStation> findAll(VaccineStation vaccineStation) {
        return vaccineStationMapper.findAll(vaccineStation);
    }

    /**
    * 新增疫苗站点
    * @param vaccineStation
    */
    @Override
    public int insert(VaccineStation vaccineStation) {
        return vaccineStationMapper.insert(vaccineStation);
    }

    /**
    * 修改疫苗站点
    * @param vaccineStation
    */
    @Override
    public int update(VaccineStation vaccineStation) {
        return vaccineStationMapper.update(vaccineStation);
    }

    /**
    * 根据ID删除疫苗站点
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return vaccineStationMapper.deleteById(id);
    }
}
