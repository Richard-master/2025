package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.example.model.Characteristic;
import org.example.model.FeaturedClassification;
import org.example.service.FeaturedClassificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/featuredclassification")
public class FeaturedClassificationController {
    @Autowired
    private FeaturedClassificationService featuredClassificationService;

    /**
     * 根据id查询特色分类
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public FeaturedClassification getFeaturedClassificationById(@PathVariable Integer id) {
        return featuredClassificationService.getById(id);
    }

    /**
     * 查询所有特色分类
     * @return
     */
    @GetMapping
    public List<FeaturedClassification> getAllFeaturedClassifications(FeaturedClassification featuredClassification) {
        QueryWrapper<FeaturedClassification> wrapper = new QueryWrapper<>();
        if (featuredClassification.getClassificationName() != null && !featuredClassification.getClassificationName().isEmpty()) {
            wrapper.like("classification_name", featuredClassification.getClassificationName());
        }
        return featuredClassificationService.list(wrapper);
    }

    /**
     * 添加特色分类
     * @param featuredClassification
     * @return
     */
    @PostMapping
    public boolean addFeaturedClassification(@RequestBody FeaturedClassification featuredClassification) {
        featuredClassification.setCreateTime(new Date());
        return featuredClassificationService.save(featuredClassification);
    }

    /**
     * 更新特色分类
     * @param featuredClassification
     * @return
     */
    @PutMapping()
    public boolean updateFeaturedClassification(@RequestBody FeaturedClassification featuredClassification) {
        return featuredClassificationService.updateById(featuredClassification);
    }

    /**
     * 根据id删除特色分类
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public boolean deleteFeaturedClassification(@PathVariable Integer id) {
        return featuredClassificationService.removeById(id);
    }
}
