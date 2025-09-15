package org.example.mapper;

import org.example.model.QuestionnaireQuestions;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
* 问卷问题Mapper
*/
@Mapper
public interface QuestionnaireQuestionsMapper {

    /**
    * 根据id查询
    * @param id
    * @return
    */
    @Select("SELECT * FROM questionnaireQuestions WHERE id = #{id}")
    QuestionnaireQuestions findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<QuestionnaireQuestions> findAll(QuestionnaireQuestions questions);

    /**
    * 插入问卷问题
    * @param questionnaireQuestions
    * @return
    */
    int insert(QuestionnaireQuestions questionnaireQuestions);

    /**
    * 更新问卷问题
    * @param questionnaireQuestions
    * @return
    */
    int update(QuestionnaireQuestions questionnaireQuestions);

    /**
    * 根据id删除
    * @param id
    * @return
    */
    int deleteById(Integer id);
}