package org.example.model;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
public class User {

    private Integer id;

    private String username;

    private String password;
    
    private String status;

    private String age;

    private String gender;

    private String phone;

    @TableField(exist = false)
    private List<Role> roleList;

    @TableField(exist = false)
    private List<Integer> roleIds;
}
