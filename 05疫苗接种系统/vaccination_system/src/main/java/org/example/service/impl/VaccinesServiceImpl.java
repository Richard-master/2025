package org.example.service.impl;

import org.example.mapper.VaccinesMapper;
import org.example.model.Vaccines;
import org.example.service.VaccinesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * VaccinesServiceImpl 疫苗实现类
 */
@Service
public class VaccinesServiceImpl implements VaccinesService {
    private final VaccinesMapper vaccinesMapper;

    @Autowired
    public VaccinesServiceImpl(VaccinesMapper vaccinesMapper) {
        this.vaccinesMapper = vaccinesMapper;
    }

    /**
    * 根据ID查询疫苗
    * @param id
    */
    @Override
    public Vaccines findById(Integer id) {
        return vaccinesMapper.findById(id);
    }

    /**
    * 查询所有疫苗
    */
    @Override
    public List<Vaccines> findAll() {
        return vaccinesMapper.findAll();
    }

    /**
    * 新增疫苗
    * @param vaccines
    */
    @Override
    public int insert(Vaccines vaccines) {
        return vaccinesMapper.insert(vaccines);
    }

    /**
    * 修改疫苗
    * @param vaccines
    */
    @Override
    public int update(Vaccines vaccines) {
        return vaccinesMapper.update(vaccines);
    }

    /**
    * 根据ID删除疫苗
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return vaccinesMapper.deleteById(id);
    }
}
