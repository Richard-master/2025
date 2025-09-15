package org.example.service.impl;

import org.example.mapper.QuestionnaireQuestionsMapper;
import org.example.model.QuestionnaireQuestions;
import org.example.service.QuestionnaireQuestionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * QuestionnaireQuestionsServiceImpl 问卷问题实现类
 */
@Service
public class QuestionnaireQuestionsServiceImpl implements QuestionnaireQuestionsService {
    private final QuestionnaireQuestionsMapper questionnaireQuestionsMapper;

    @Autowired
    public QuestionnaireQuestionsServiceImpl(QuestionnaireQuestionsMapper questionnaireQuestionsMapper) {
        this.questionnaireQuestionsMapper = questionnaireQuestionsMapper;
    }

    /**
    * 根据ID查询问卷问题
    * @param id
    */
    @Override
    public QuestionnaireQuestions findById(Integer id) {
        return questionnaireQuestionsMapper.findById(id);
    }

    /**
    * 查询所有问卷问题
    */
    @Override
    public List<QuestionnaireQuestions> findAll(QuestionnaireQuestions questions) {
        return questionnaireQuestionsMapper.findAll(questions);
    }

    /**
    * 新增问卷问题
    * @param questionnaireQuestions
    */
    @Override
    public int insert(QuestionnaireQuestions questionnaireQuestions) {
        return questionnaireQuestionsMapper.insert(questionnaireQuestions);
    }

    /**
    * 修改问卷问题
    * @param questionnaireQuestions
    */
    @Override
    public int update(QuestionnaireQuestions questionnaireQuestions) {
        return questionnaireQuestionsMapper.update(questionnaireQuestions);
    }

    /**
    * 根据ID删除问卷问题
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return questionnaireQuestionsMapper.deleteById(id);
    }
}
