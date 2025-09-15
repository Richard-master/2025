package org.example.mapper;

import org.example.model.UserResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
* 用户回答Mapper
*/
@Mapper
public interface UserResponseMapper {

    /**
    * 根据id查询
    * @param id
    * @return
    */
    @Select("SELECT * FROM userResponse WHERE id = #{id}")
    UserResponse findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<UserResponse> findAll(UserResponse userResponse);

    /**
    * 插入用户回答
    * @param userResponse
    * @return
    */
    int insert(UserResponse userResponse);

    /**
    * 更新用户回答
    * @param userResponse
    * @return
    */
    int update(UserResponse userResponse);

    /**
    * 根据id删除
    * @param id
    * @return
    */
    int deleteById(Integer id);
}