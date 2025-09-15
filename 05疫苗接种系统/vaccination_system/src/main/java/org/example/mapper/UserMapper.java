package org.example.mapper;

import org.apache.ibatis.annotations.Param;
import org.example.model.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Mapper
public interface UserMapper {
//    @Select("SELECT * FROM user WHERE id = #{id}")
    User findByUserId(@Param("id") Long id);

//    @Select("SELECT * FROM user")
    List<User> findAllUser(User user);
    int insertUser(User user);
    int updateUser(User user);
    int deleteByUserId(Integer id);
}