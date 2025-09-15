package org.example.service.impl;

import org.example.mapper.QuestionnaireClassificationMapper;
import org.example.model.QuestionnaireClassification;
import org.example.service.QuestionnaireClassificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * QuestionnaireClassificationServiceImpl 问卷分类实现类
 */
@Service
public class QuestionnaireClassificationServiceImpl implements QuestionnaireClassificationService {
    private final QuestionnaireClassificationMapper questionnaireClassificationMapper;

    @Autowired
    public QuestionnaireClassificationServiceImpl(QuestionnaireClassificationMapper questionnaireClassificationMapper) {
        this.questionnaireClassificationMapper = questionnaireClassificationMapper;
    }

    /**
    * 根据ID查询问卷分类
    * @param id
    */
    @Override
    public QuestionnaireClassification findById(Integer id) {
        return questionnaireClassificationMapper.findById(id);
    }

    /**
    * 查询所有问卷分类
    */
    @Override
    public List<QuestionnaireClassification> findAll(QuestionnaireClassification questionnaireClassification) {
        return questionnaireClassificationMapper.findAll(questionnaireClassification);
    }

    /**
    * 新增问卷分类
    * @param questionnaireClassification
    */
    @Override
    public int insert(QuestionnaireClassification questionnaireClassification) {
        return questionnaireClassificationMapper.insert(questionnaireClassification);
    }

    /**
    * 修改问卷分类
    * @param questionnaireClassification
    */
    @Override
    public int update(QuestionnaireClassification questionnaireClassification) {
        return questionnaireClassificationMapper.update(questionnaireClassification);
    }

    /**
    * 根据ID删除问卷分类
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return questionnaireClassificationMapper.deleteById(id);
    }
}
