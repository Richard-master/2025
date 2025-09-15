package org.example.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.sql.Date;
import java.util.List;

/**
 * 家乡实体类
 */
@Data
@TableName("hometown")
public class Hometown {

    @TableId(type = IdType.AUTO)  // 主键策略
    private Long hometownId;
    private String cityName;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;

}
