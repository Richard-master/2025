package org.example.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;

/**
 * 特色分类实体类
 */
@Data
public class FeaturedClassification {
    @TableId(type = IdType.AUTO)  // 主键策略
    private Long classificationId;
    private String classificationName;
    private String categoryCover;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;

}
