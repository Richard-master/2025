package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.example.model.Characteristic;
import org.example.model.Collect;
import org.example.model.Comment;
import org.example.model.User;
import org.example.service.CharacteristicService;
import org.example.service.CollectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/collect")
public class CollectController {
    @Autowired
    private CollectService collectService;

    @Autowired
    private CharacteristicService characteristicService;
    /**
     * 根据id查询收藏
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Collect getCollectById(@PathVariable Integer id) {
        return collectService.getById(id);
    }

    /**
     * 查询所有收藏
     * @return
     */
    @GetMapping
    public List<Collect> getAllCollects(Collect collect) {
        QueryWrapper<Collect> wrapper = new QueryWrapper<>();
        if (collect.getUser() != null && !"".equals(collect.getUser())) {
            wrapper.like("user", collect.getUser());
        }
        if (collect.getCharacteristic() != null && !"".equals(collect.getCharacteristic())) {
            wrapper.like("characteristic", collect.getCharacteristic());
        }
        List<Collect> collectList = collectService.list(wrapper);
        List<Characteristic> characteristicList = characteristicService.list();

        // 构建特征 ID 到特征对象的映射
        Map<Long, Characteristic> characteristicIdToCharacteristicMap = new HashMap<>();
        for (Characteristic characteristic : characteristicList) {
            characteristicIdToCharacteristicMap.put(characteristic.getFeaturedId().longValue(), characteristic);
        }

        // 将特征对象设置到对应的收藏对象中
        for (Collect collectItem : collectList) {
            Integer characteristicId = Math.toIntExact(collectItem.getCharacteristic()); // 假设 Collect 实体类中有 characteristicId 字段
            Characteristic characteristic = characteristicIdToCharacteristicMap.get(characteristicId.longValue());
            collectItem.setCharacteristicList(characteristic); // 假设 Collect 实体类中有 setCharacteristic 方法来设置关联的特征
        }

        return collectList;
    }

    /**
     * 添加收藏
     * @param collect
     * @return
     */
    @PostMapping
    public boolean addCollect(@RequestBody Collect collect) {
        return collectService.save(collect);
    }

    /**
     * 更新收藏
     * @param collect
     * @return
     */
    @PutMapping
    public boolean updateCollect(@RequestBody Collect collect) {
        return collectService.updateById(collect);
    }

    /**
     * 根据id删除收藏
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public boolean deleteCollect(@PathVariable Integer id) {
        return collectService.removeById(id);
    }
}
