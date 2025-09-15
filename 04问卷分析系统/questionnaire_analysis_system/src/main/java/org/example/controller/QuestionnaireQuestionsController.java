package org.example.controller;

import org.example.model.QuestionnaireQuestions;
import org.example.service.QuestionnaireQuestionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * @Classname QuestionnaireQuestionsController
 * @Description 问卷问题控制器，接口层
 */
@RestController
@RequestMapping("/questionnairequestions")
public class QuestionnaireQuestionsController {
    @Autowired
    private QuestionnaireQuestionsService questionnaireQuestionsService;

    /**
     * 根据id查询问卷问题
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public QuestionnaireQuestions getQuestionnaireQuestionsById(@PathVariable Integer id) {
        return questionnaireQuestionsService.findById(id);
    }

    /**
     * 查询所有问卷问题
     * @return
     */
    @GetMapping
    public List<QuestionnaireQuestions> getAllQuestionnaireQuestionss(QuestionnaireQuestions questions) {
        return questionnaireQuestionsService.findAll(questions);
    }

    /**
     * 添加问卷问题
     * @param questionnaireQuestions
     * @return
     */
    @PostMapping
    public Integer addQuestionnaireQuestions(@RequestBody QuestionnaireQuestions questionnaireQuestions) {
        questionnaireQuestions.setCreateTime(new Date());
        return questionnaireQuestionsService.insert(questionnaireQuestions);
    }

    /**
     * 更新问卷问题
     * @param questionnaireQuestions
     * @return
     */
    @PutMapping
    public Integer updateQuestionnaireQuestions(@RequestBody QuestionnaireQuestions questionnaireQuestions) {
        return questionnaireQuestionsService.update(questionnaireQuestions);
    }

    /**
     * 根据id删除问卷问题
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteQuestionnaireQuestions(@PathVariable Integer id) {
        return questionnaireQuestionsService.deleteById(id);
    }
}
