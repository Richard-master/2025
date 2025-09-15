package org.example.model;

import lombok.Data;
import java.util.Date;
/**
* 问卷问题实体类
*/
@Data
public class QuestionnaireQuestions {

    private Long problemId;
    private String questionTitle;
    private String problemType;
    private Long questionnaireId;
    private String answerOptions;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;
    private Questionnaire questionnaire;
    private String optionCount;
}
