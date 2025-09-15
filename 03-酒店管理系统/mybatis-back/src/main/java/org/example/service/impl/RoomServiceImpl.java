package org.example.service.impl;

import com.alibaba.fastjson.JSON;
import org.example.mapper.RoomMapper;
import org.example.model.Orders;
import org.example.model.Room;
import org.example.service.RoomService;
import org.example.utils.RedisTemplateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * RoomServiceImpl 房间实现类
 */
@Service
public class RoomServiceImpl implements RoomService {
    private final RoomMapper roomMapper;

    @Autowired
    public RoomServiceImpl(RoomMapper roomMapper) {
        this.roomMapper = roomMapper;
    }

    /**
    * 根据ID查询房间
    * @param id
    */
    @Override
    public Room findById(Integer id) {
        String json = (String) RedisTemplateUtil.get("room:" + id);
        if (json == null) {
            Room room = roomMapper.findById(id);// 从Redis中获取数据
            RedisTemplateUtil.set("roomList", JSON.toJSONString(room));
            return room;
        }
        return JSON.parseObject(json, Room.class);
    }

    /**
    * 查询所有房间
    */
    @Override
    public List<Room> findAll(Room room) {
        // 修改读取逻辑
        String json = (String) RedisTemplateUtil.get("roomList");
        if (json == null) {
            List<Room> all = roomMapper.findAll(room);// 从Redis中获取数据
            RedisTemplateUtil.set("roomList", JSON.toJSONString(all));
            return all;
        }
        return JSON.parseArray(json, Room.class);
    }

    /**
    * 新增房间
    * @param room
    */
    @Override
    public int insert(Room room) {
        return roomMapper.insert(room);
    }

    /**
    * 修改房间
    * @param room
    */
    @Override
    public int update(Room room) {
        return roomMapper.update(room);
    }

    /**
    * 根据ID删除房间
    * @param id
    */
    @Override
    public int deleteById(Integer id) {
        return roomMapper.deleteById(id);
    }
}
