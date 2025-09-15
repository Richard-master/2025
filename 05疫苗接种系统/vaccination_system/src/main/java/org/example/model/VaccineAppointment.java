package org.example.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
/**
* 疫苗预约实体类
*/
@Data
public class VaccineAppointment {

    private Long appointmentNumber;
    private Long reservationSite;
    private Long scheduleAVaccineAppointment;
//    private VaccineStation station;

//    private Vaccines vaccine;
    private String fullName;
    private String idCard;
    private String cellphoneNumber;
    private Long appointmentUser;
    private Date timeOfAppointment;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;


    public Long getAppointmentNumber() {
        return appointmentNumber;
    }

    public void setAppointmentNumber(Long appointmentNumber) {
        this.appointmentNumber = appointmentNumber;
    }

    public Long getReservationSite() {
        return reservationSite;
    }

    public void setReservationSite(Long reservationSite) {
        this.reservationSite = reservationSite;
    }

    public Long getScheduleAVaccineAppointment() {
        return scheduleAVaccineAppointment;
    }

    public void setScheduleAVaccineAppointment(Long scheduleAVaccineAppointment) {
        this.scheduleAVaccineAppointment = scheduleAVaccineAppointment;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getCellphoneNumber() {
        return cellphoneNumber;
    }

    public void setCellphoneNumber(String cellphoneNumber) {
        this.cellphoneNumber = cellphoneNumber;
    }

    public Long getAppointmentUser() {
        return appointmentUser;
    }

    public void setAppointmentUser(Long appointmentUser) {
        this.appointmentUser = appointmentUser;
    }

    public Date getTimeOfAppointment() {
        return timeOfAppointment;
    }

    public void setTimeOfAppointment(Date timeOfAppointment) {
        this.timeOfAppointment = timeOfAppointment;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }
}
