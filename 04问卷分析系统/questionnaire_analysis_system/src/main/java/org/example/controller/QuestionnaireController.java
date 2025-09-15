package org.example.controller;

import org.example.model.Questionnaire;
import org.example.service.QuestionnaireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * @Classname QuestionnaireController
 * @Description 问卷控制器，接口层
 */
@RestController
@RequestMapping("/questionnaire")
public class QuestionnaireController {
    @Autowired
    private QuestionnaireService questionnaireService;

    /**
     * 根据id查询问卷
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Questionnaire getQuestionnaireById(@PathVariable Integer id) {
        return questionnaireService.findById(id);
    }

    /**
     * 查询所有问卷
     * @return
     */
    @GetMapping
    public List<Questionnaire> getAllQuestionnaires(Questionnaire questionnaire) {
        return questionnaireService.findAll(questionnaire);
    }

    /**
     * 添加问卷
     * @param questionnaire
     * @return
     */
    @PostMapping
    public Integer addQuestionnaire(@RequestBody Questionnaire questionnaire) {
        questionnaire.setCreateTime(new Date());
        return questionnaireService.insert(questionnaire);
    }

    /**
     * 更新问卷
     * @param questionnaire
     * @return
     */
    @PutMapping
    public Integer updateQuestionnaire(@RequestBody Questionnaire questionnaire) {
        return questionnaireService.update(questionnaire);
    }

    /**
     * 根据id删除问卷
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteQuestionnaire(@PathVariable Integer id) {
        return questionnaireService.deleteById(id);
    }
}
