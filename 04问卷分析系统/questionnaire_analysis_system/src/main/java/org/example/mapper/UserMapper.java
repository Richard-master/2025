package org.example.mapper;

import org.example.model.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {
//    @Select("SELECT * FROM user WHERE id = #{id}")
    User findByUserId(Integer id);

//    @Select("SELECT * FROM user")
    List<User> findAllUser(User user);
    int insertUser(User user);
    int updateUser(User user);
    int deleteByUserId(Integer id);

    User findByUsernameAndPassword(String username, String password);
}