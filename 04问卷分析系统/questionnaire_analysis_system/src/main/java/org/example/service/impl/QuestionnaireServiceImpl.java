package org.example.service.impl;

import org.example.mapper.QuestionnaireMapper;
import org.example.model.Questionnaire;
import org.example.service.QuestionnaireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * QuestionnaireServiceImpl 问卷实现类
 */
@Service
public class QuestionnaireServiceImpl implements QuestionnaireService {
    private final QuestionnaireMapper questionnaireMapper;

    @Autowired
    public QuestionnaireServiceImpl(QuestionnaireMapper questionnaireMapper) {
        this.questionnaireMapper = questionnaireMapper;
    }

    /**
    * 根据ID查询问卷
    * @param id
    */
    @Override
    public Questionnaire findById(Integer id) {
        return questionnaireMapper.findById(id);
    }

    /**
    * 查询所有问卷
    */
    @Override
    public List<Questionnaire> findAll(Questionnaire questionnaire) {
        return questionnaireMapper.findAll(questionnaire);
    }

    /**
    * 新增问卷
    * @param questionnaire
    */
    @Override
    public int insert(Questionnaire questionnaire) {
        return questionnaireMapper.insert(questionnaire);
    }

    /**
    * 修改问卷
    * @param questionnaire
    */
    @Override
    public int update(Questionnaire questionnaire) {
        return questionnaireMapper.update(questionnaire);
    }

    /**
    * 根据ID删除问卷
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return questionnaireMapper.deleteById(id);
    }
}
