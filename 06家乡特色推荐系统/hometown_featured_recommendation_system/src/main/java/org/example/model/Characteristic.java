package org.example.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;

/**
 * 特色实体类
 */
@Data
public class Characteristic {
    @TableId(type = IdType.AUTO)  // 主键策略
    private Long featuredId;
    private String featuredTitle;
    private String featuredCover;
    private Long featuredClassification;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;
    private String featuredContent;
    private Integer hometownId;
}
