package org.example.model;

import lombok.Data;

import java.util.Date;

/**
* 疫苗资讯实体类
*/
@Data
public class VaccineInformation {

    private Long newsId;
    private String newsTitle;
    private String newsCover;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;
    private String publisher;
    private String informationContent;
    private String informationTags;

}
