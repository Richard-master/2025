package org.example.model;

import lombok.Data;

import java.util.Date;

/**
* 问卷实体类
*/
@Data
public class Questionnaire {

    private Long questionnaireId;
    private String questionnaireTitle;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;
    private String questionnaireImages;
    private String publisher;
    private Long questionnaireType;
    private QuestionnaireClassification classification;
}
