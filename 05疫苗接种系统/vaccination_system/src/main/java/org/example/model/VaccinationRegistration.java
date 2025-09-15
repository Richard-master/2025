package org.example.model;

import lombok.Data;

import java.util.Date;

/**
* 接种登记实体类
*/
@Data
public class VaccinationRegistration {

    private Long registrationId;
    private String vaccinationNumber;
    private Long scheduleAVaccineAppointment;
    private String fullName;
    private String cellphoneNumber;
    private Date vaccinationTime;
    private Date nextVaccinationTime;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;
    private String idCard;
    private int site;


}
