package org.example.model;

import lombok.Data;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Data
public class Role {

    private Long roleId;

    private String roleName;

    private String roleKey;

    private List<Menu> menus;
}
