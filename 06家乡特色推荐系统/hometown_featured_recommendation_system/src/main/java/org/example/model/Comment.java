package org.example.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 评论实体类
 */
@Data
@TableName("comment")
public class Comment {

    @TableId(type = IdType.AUTO)  // 主键策略
    private Long commentId;
    private Long commentUser;
    @TableField(exist = false)
    private User user;
//    @TableField(exist = false)
    private Long commentObjective;
    @TableField(exist = false)
    private List<Characteristic> commentObjectiveList;
    private String commentContent;
    private String score;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;

}
