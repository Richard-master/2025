package org.example.model;

import lombok.Data;
import java.util.Date;
/**
* 疫苗站点实体类
*/
@Data
public class VaccineStation {

    private Long siteId;
    private String siteName;
    private String siteLocation;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;
    private String businessHours;
    private String contactNumber;

}
