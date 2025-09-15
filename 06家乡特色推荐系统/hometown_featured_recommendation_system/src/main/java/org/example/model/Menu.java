package org.example.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 菜单实体类
 */
@Data
@TableName("menu")  // 确保表名正确
public class Menu {

    @TableId(type = IdType.AUTO)  // 主键策略
    private Long menuId;
    private String menuName;
    private String menuKey;
    private String menuPath;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;
    private String menuUrl;

}
