package org.example.model;

import lombok.Data;


/**
 * @Classname
 * @Description
 */
@Data
public class Menu {
    private Long menuId;

    private Long parentId;

    /**  用户管理 **/
    private String menuName;

    /**  /user **/
    private String menuKey;

    /**  /user/userManager.vue **/
    private String path;

    private String menuStyle;

    private String isVisible;

}
