package org.example.service;

import org.example.model.UserFeedback;
import java.util.List;

/**
* UserFeedbackService 用户反馈服务类
*/
public interface UserFeedbackService {
    /**
    * 根据id查询
    * @param id
    */
    UserFeedback findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<UserFeedback> findAll(UserFeedback userFeedback);

    /**
    * 新增
    * @return
    */
    int insert(UserFeedback userFeedback);
    int update(UserFeedback userFeedback);
    int deleteById(Integer id);
}
