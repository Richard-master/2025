package org.example.mapper;

import org.example.model.UserFeedback;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
* 用户反馈Mapper
*/
@Mapper
public interface UserFeedbackMapper {

    /**
    * 根据id查询
    * @param id
    * @return
    */
    @Select("SELECT * FROM userFeedback WHERE id = #{id}")
    UserFeedback findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<UserFeedback> findAll(UserFeedback userFeedback);

    /**
    * 插入用户反馈
    * @param userFeedback
    * @return
    */
    int insert(UserFeedback userFeedback);

    /**
    * 更新用户反馈
    * @param userFeedback
    * @return
    */
    int update(UserFeedback userFeedback);

    /**
    * 根据id删除
    * @param id
    * @return
    */
    int deleteById(Integer id);
}