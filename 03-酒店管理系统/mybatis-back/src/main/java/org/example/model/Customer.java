package org.example.model;

import lombok.Data;

import java.util.List;

/**
* 客户实体类
*/
@Data
public class Customer {

    private Long customerId;
    private String customerIdCard;
    private String customerName;
    private String customerPhoneNumber;
    private String customerAddress;

}
