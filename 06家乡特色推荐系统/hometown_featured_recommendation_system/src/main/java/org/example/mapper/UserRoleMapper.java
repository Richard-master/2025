package org.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.model.UserRole;

@Mapper
public interface UserRoleMapper extends BaseMapper<UserRole> {
}
