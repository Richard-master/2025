package org.example.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;

/**
 * 资讯实体类
 */
@Data
public class NewsInfo {
    @TableId(type = IdType.AUTO)  // 主键策略
    private Long informationId;
    private String newsTitle;
    private String newsCover;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;
    private String publisher;
    private String newsContent;
    private String newsStyle;
    private Integer hometownId;
}
