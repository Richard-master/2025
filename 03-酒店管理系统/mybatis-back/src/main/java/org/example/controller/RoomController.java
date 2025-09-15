package org.example.controller;

import org.example.model.Room;
import org.example.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Classname RoomController
 * @Description 房间控制器，接口层
 */
@RestController
@RequestMapping("/room")
public class RoomController {
    @Autowired
    private RoomService roomService;

    /**
     * 根据id查询房间
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Room getRoomById(@PathVariable Integer id) {
        return roomService.findById(id);
    }

    /**
     * 查询所有房间
     * @return
     */
    @GetMapping
    public List<Room> getAllRooms(Room room) {
        return roomService.findAll(room);
    }

    /**
     * 添加房间
     * @param room
     * @return
     */
    @PostMapping
    public Integer addRoom(@RequestBody Room room) {
        return roomService.insert(room);
    }

    /**
     * 更新房间
     * @param room
     * @return
     */
    @PutMapping
    public Integer updateRoom(@RequestBody Room room) {
        return roomService.update(room);
    }

    /**
     * 根据id删除房间
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Integer deleteRoom(@PathVariable Integer id) {
        return roomService.deleteById(id);
    }
}
