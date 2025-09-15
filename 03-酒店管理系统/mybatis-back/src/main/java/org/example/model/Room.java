package org.example.model;

import lombok.Data;

/**
* 房间实体类
*/
@Data
public class Room {

    private Long roomNumber;
    private String roomName;
    private String roomType;
    private String roomPrices;
    private String roomStatus;
    private String roomImagePath;

}
