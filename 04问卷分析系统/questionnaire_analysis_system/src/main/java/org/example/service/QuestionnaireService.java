package org.example.service;

import org.example.model.Questionnaire;
import java.util.List;

/**
* QuestionnaireService 问卷服务类
*/
public interface QuestionnaireService {
    /**
    * 根据id查询
    * @param id
    */
    Questionnaire findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<Questionnaire> findAll(Questionnaire questionnaire);

    /**
    * 新增
    * @return
    */
    int insert(Questionnaire questionnaire);
    int update(Questionnaire questionnaire);
    int deleteById(Integer id);
}
