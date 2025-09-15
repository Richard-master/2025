package org.example.model;

import lombok.Data;

import java.util.Date;

/**
* 问卷分类实体类
*/
@Data
public class QuestionnaireClassification {

    private Long classificationId;
    private String classificationName;
    private String categoryCover;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;

}
