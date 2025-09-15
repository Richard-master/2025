package org.example.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 收藏实体类
 */
@Data
@TableName("collect")
public class Collect {

    @TableId(type = IdType.AUTO)  // 主键策略
    private Long favoriteId;
    private Long user;
    private Long characteristic;
    @TableField(exist = false)
    private Characteristic characteristicList;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;
    private String category;

}
