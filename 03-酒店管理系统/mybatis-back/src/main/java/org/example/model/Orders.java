package org.example.model;

import lombok.Data;

import java.util.Date;

/**
* 订单实体类
*/
@Data
public class Orders {

    private Long orderId;
    private String roomNumber;
    private Long customerId;
    private Date checkInDate;
    private Date departureDate;
    private String totalOrderPrice;
    private String paymentMethod;

}
