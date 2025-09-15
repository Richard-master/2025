package org.example.mapper;

import org.example.model.Questionnaire;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
* 问卷Mapper
*/
@Mapper
public interface QuestionnaireMapper {

    /**
    * 根据id查询
    * @param id
    * @return
    */
//    @Select("SELECT * FROM questionnaire WHERE id = #{id}")
    Questionnaire findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<Questionnaire> findAll(Questionnaire questionnaire);

    /**
    * 插入问卷
    * @param questionnaire
    * @return
    */
    int insert(Questionnaire questionnaire);

    /**
    * 更新问卷
    * @param questionnaire
    * @return
    */
    int update(Questionnaire questionnaire);

    /**
    * 根据id删除
    * @param id
    * @return
    */
    int deleteById(Integer id);
}