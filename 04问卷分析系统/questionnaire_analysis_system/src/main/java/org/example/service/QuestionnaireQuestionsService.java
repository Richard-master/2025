package org.example.service;

import org.example.model.QuestionnaireQuestions;
import java.util.List;

/**
* QuestionnaireQuestionsService 问卷问题服务类
*/
public interface QuestionnaireQuestionsService {
    /**
    * 根据id查询
    * @param id
    */
    QuestionnaireQuestions findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<QuestionnaireQuestions> findAll(QuestionnaireQuestions questions);

    /**
    * 新增
    * @return
    */
    int insert(QuestionnaireQuestions questionnaireQuestions);
    int update(QuestionnaireQuestions questionnaireQuestions);
    int deleteById(Integer id);
}
