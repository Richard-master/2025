package org.example.mapper;

import org.apache.ibatis.annotations.Param;
import org.example.model.Room;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
* 房间Mapper
*/
@Mapper
public interface RoomMapper {

    /**
    * 根据id查询
    * @param id
    * @return
    */
    Room findById(@Param("id") Integer id);

    /**
    * 查询所有
    * @return
    */
    List<Room> findAll(Room room);

    /**
    * 插入房间
    * @param room
    * @return
    */
    int insert(Room room);

    /**
    * 更新房间
    * @param room
    * @return
    */
    int update(Room room);

    /**
    * 根据id删除
    * @param id
    * @return
    */
    int deleteById(Integer id);
}