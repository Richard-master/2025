package org.example.model;

import lombok.Data;

import java.util.Date;

/**
* 用户反馈实体类
*/
@Data
public class UserFeedback {

    private Long feedbackId;
    private Long feedbackToUsers;
    private Long feedbackQuestionnaire;
    private String userSuggestion;
    private String userRating;
    private String processingStatus;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;
    private User user;
    private Questionnaire questionnaire;
}
