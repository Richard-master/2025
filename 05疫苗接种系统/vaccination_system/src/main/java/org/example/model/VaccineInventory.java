package org.example.model;

import lombok.Data;
import java.util.Date;
/**
* 疫苗库存实体类
*/
@Data
public class VaccineInventory {

    private Long inventoryId;
    private Long vaccines;
    private Long site;
    private Long stock;
    private Date createTime;
    private Date updateTime;
    private String isDeleted;

}
