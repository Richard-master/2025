package org.example.mapper;

import org.example.model.QuestionnaireClassification;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
* 问卷分类Mapper
*/
@Mapper
public interface QuestionnaireClassificationMapper {

    /**
    * 根据id查询
    * @param id
    * @return
    */
    @Select("SELECT * FROM questionnaireClassification WHERE id = #{id}")
    QuestionnaireClassification findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<QuestionnaireClassification> findAll(QuestionnaireClassification questionnaireClassification);

    /**
    * 插入问卷分类
    * @param questionnaireClassification
    * @return
    */
    int insert(QuestionnaireClassification questionnaireClassification);

    /**
    * 更新问卷分类
    * @param questionnaireClassification
    * @return
    */
    int update(QuestionnaireClassification questionnaireClassification);

    /**
    * 根据id删除
    * @param id
    * @return
    */
    int deleteById(Integer id);
}