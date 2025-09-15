package org.example.model;

import lombok.Data;
import java.util.Date;
/**
* 疫苗实体类
*/
@Data
public class Vaccines {

    private Long vaccineId;
    private String vaccineNumber;
    private String vaccineName;
    private String typesOfVaccines;
    private Long siteName;
    private String picture;
    private String dateOfManufacture;
    private String needleCount;
    private String qualityGuaranteePeriod;
    private String manufacturer;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;

}
