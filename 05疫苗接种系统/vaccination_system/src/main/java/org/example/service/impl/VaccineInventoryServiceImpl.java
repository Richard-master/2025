package org.example.service.impl;

import org.example.mapper.VaccineInventoryMapper;
import org.example.model.VaccineInventory;
import org.example.service.VaccineInventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * VaccineInventoryServiceImpl 疫苗库存实现类
 */
@Service
public class VaccineInventoryServiceImpl implements VaccineInventoryService {
    private final VaccineInventoryMapper vaccineInventoryMapper;

    @Autowired
    public VaccineInventoryServiceImpl(VaccineInventoryMapper vaccineInventoryMapper) {
        this.vaccineInventoryMapper = vaccineInventoryMapper;
    }

    /**
    * 根据ID查询疫苗库存
    * @param id
    */
    @Override
    public VaccineInventory findById(Integer id) {
        return vaccineInventoryMapper.findById(id);
    }

    /**
    * 查询所有疫苗库存
    */
    @Override
    public List<VaccineInventory> findAll() {
        return vaccineInventoryMapper.findAll();
    }

    /**
    * 新增疫苗库存
    * @param vaccineInventory
    */
    @Override
    public int insert(VaccineInventory vaccineInventory) {
        return vaccineInventoryMapper.insert(vaccineInventory);
    }

    /**
    * 修改疫苗库存
    * @param vaccineInventory
    */
    @Override
    public int update(VaccineInventory vaccineInventory) {
        return vaccineInventoryMapper.update(vaccineInventory);
    }

    /**
    * 根据ID删除疫苗库存
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return vaccineInventoryMapper.deleteById(id);
    }
}
