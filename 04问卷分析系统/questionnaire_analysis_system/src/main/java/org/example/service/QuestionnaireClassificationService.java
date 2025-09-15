package org.example.service;

import org.example.model.QuestionnaireClassification;
import java.util.List;

/**
* QuestionnaireClassificationService 问卷分类服务类
*/
public interface QuestionnaireClassificationService {
    /**
    * 根据id查询
    * @param id
    */
    QuestionnaireClassification findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<QuestionnaireClassification> findAll(QuestionnaireClassification questionnaireClassification);

    /**
    * 新增
    * @return
    */
    int insert(QuestionnaireClassification questionnaireClassification);
    int update(QuestionnaireClassification questionnaireClassification);
    int deleteById(Integer id);
}
