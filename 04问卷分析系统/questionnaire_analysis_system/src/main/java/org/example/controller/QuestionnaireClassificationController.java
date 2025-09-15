package org.example.controller;

import org.example.model.QuestionnaireClassification;
import org.example.service.QuestionnaireClassificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * @Classname QuestionnaireClassificationController
 * @Description 问卷分类控制器，接口层
 */
@RestController
@RequestMapping("/questionnaireclassification")
public class QuestionnaireClassificationController {
    @Autowired
    private QuestionnaireClassificationService questionnaireClassificationService;

    /**
     * 根据id查询问卷分类
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public QuestionnaireClassification getQuestionnaireClassificationById(@PathVariable Integer id) {
        return questionnaireClassificationService.findById(id);
    }

    /**
     * 查询所有问卷分类
     * @return
     */
    @GetMapping
    public List<QuestionnaireClassification> getAllQuestionnaireClassifications(QuestionnaireClassification questionnaireClassification) {
        return questionnaireClassificationService.findAll(questionnaireClassification);
    }

    /**
     * 添加问卷分类
     * @param questionnaireClassification
     * @return
     */
    @PostMapping
    public Integer addQuestionnaireClassification(@RequestBody QuestionnaireClassification questionnaireClassification) {
        questionnaireClassification.setCreateTime(new Date());
        return questionnaireClassificationService.insert(questionnaireClassification);
    }

    /**
     * 更新问卷分类
     * @param questionnaireClassification
     * @return
     */
    @PutMapping
    public Integer updateQuestionnaireClassification(@RequestBody QuestionnaireClassification questionnaireClassification) {
        return questionnaireClassificationService.update(questionnaireClassification);
    }

    /**
     * 根据id删除问卷分类
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteQuestionnaireClassification(@PathVariable Integer id) {
        return questionnaireClassificationService.deleteById(id);
    }
}
