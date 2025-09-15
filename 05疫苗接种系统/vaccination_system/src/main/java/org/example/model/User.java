package org.example.model;

import lombok.Data;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @Classname
 * @Description
 */
@Data
public class User {

    private Long id;

    private String username;

    private String password;

    private String status;

    private List<Role> roles;

    private String realName;

    private String phone;

    private String idCard;

    private String email;

    public User(String username, String encode) {
        this.username = username;
        this.password = encode;
    }

    public User() {

    }
}
