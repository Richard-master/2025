package org.example.service;

import org.example.model.Room;
import java.util.List;

/**
* RoomService 房间服务类
*/
public interface RoomService {
    /**
    * 根据id查询
    * @param id
    */
    Room findById(Integer id);

    /**
    * 查询所有
    * @return
    */
    List<Room> findAll(Room room);

    /**
    * 新增
    * @return
    */
    int insert(Room room);
    int update(Room room);
    int deleteById(Integer id);
}
