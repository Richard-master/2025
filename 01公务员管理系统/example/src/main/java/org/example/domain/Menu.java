package org.example.domain;

import lombok.Data;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

/**
 * @Classname
 * @Description
 */
@Entity
@Data
public class Menu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long parentId;

    /**  用户管理 **/
    @Column(nullable = false, unique = true)
    private String menuName;

    /**  /user **/
    @Column(nullable = false, unique = true)
    private String menuKey;

    /**  /user/userManager.vue **/
    @Column(nullable = false)
    private String path;

    @Column(nullable = false)
    private String menuStyle;

    @Column(nullable = false)
    private String isVisible;
}
