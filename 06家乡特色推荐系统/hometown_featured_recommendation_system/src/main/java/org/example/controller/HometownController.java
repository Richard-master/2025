package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.example.model.Hometown;
import org.example.service.HometownService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hometown")
public class HometownController {
    @Autowired
    private HometownService hometownService;

    /**
     * 根据id查询家乡
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Hometown getHometownById(@PathVariable Integer id) {
        return hometownService.getById(id);
    }

    /**
     * 查询所有家乡
     * @return
     */
    @GetMapping
    public List<Hometown> getAllHometowns(Hometown hometown) {
        QueryWrapper wrapper = new QueryWrapper();
            if (hometown.getHometownId() != null && !"".equals(hometown.getHometownId())) {
                wrapper.like("hometown_id", hometown.getHometownId());
            }
            if (hometown.getCityName() != null && !"".equals(hometown.getCityName())) {
                wrapper.like("city_name", hometown.getCityName());
            }
            if (hometown.getCreateTime() != null && !"".equals(hometown.getCreateTime())) {
                wrapper.like("create_time", hometown.getCreateTime());
            }
            if (hometown.getUpdateTime() != null && !"".equals(hometown.getUpdateTime())) {
                wrapper.like("update_time", hometown.getUpdateTime());
            }
            if (hometown.getIsDeleted() != null && !"".equals(hometown.getIsDeleted())) {
                wrapper.like("is_deleted", hometown.getIsDeleted());
            }
        return hometownService.list(wrapper);
    }

    /**
     * 添加家乡
     * @param hometown
     * @return
     */
    @PostMapping
    public boolean addHometown(@RequestBody Hometown hometown) {
        return hometownService.save(hometown);
    }

    /**
     * 更新家乡
     * @param hometown
     * @return
     */
    @PutMapping
    public boolean updateHometown(@RequestBody Hometown hometown) {
        return hometownService.updateById(hometown);
    }

    /**
     * 根据id删除家乡
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public boolean deleteHometown(@PathVariable Integer id) {
        return hometownService.removeById(id);
    }
}
