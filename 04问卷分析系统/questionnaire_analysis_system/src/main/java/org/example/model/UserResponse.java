package org.example.model;

import lombok.Data;

import java.util.Date;

/**
* 用户回答实体类
*/
@Data
public class UserResponse {

    private Long answerId;
    private Long answerUsers;
    private Long answerTheQuestionnaire;
    private Long answerQuestions;
    private String answerContent;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;
    private User user;
    private Questionnaire questionnaire;
    private QuestionnaireQuestions questions;
}
