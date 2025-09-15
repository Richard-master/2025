package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.example.model.Characteristic;
import org.example.model.Collect;
import org.example.model.User;
import org.example.service.CharacteristicService;
import org.example.service.CollectService;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/characteristic")
public class CharacteristicController {
    @Autowired
    private CharacteristicService characteristicService;

    @Autowired
    private CollectService collectService;

    @Autowired
    private UserService userService;
    /**
     * 根据id查询特色
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Characteristic getCharacteristicById(@PathVariable Integer id) {
        return characteristicService.getById(id);
    }

    /**
     * 查询所有特色
     * @return
     */
    @GetMapping
    public List<Characteristic> getAllCharacteristics(Characteristic characteristic) {
        QueryWrapper<Characteristic> wrapper = new QueryWrapper<>();
        if (characteristic.getFeaturedTitle() != null && !characteristic.getFeaturedTitle().isEmpty()) {
            wrapper.like("featured_title", characteristic.getFeaturedTitle());
        }
        if (characteristic.getFeaturedClassification() != null && characteristic.getFeaturedClassification() != 0) {
            wrapper.eq("featured_classification", characteristic.getFeaturedClassification());
        }
        if (characteristic.getHometownId() != null && characteristic.getHometownId() != 0) {
            wrapper.eq("hometown_id", characteristic.getHometownId());
        }
        if (characteristic.getFeaturedId() != null && characteristic.getFeaturedId() != 0) {
            wrapper.eq("featured_id", characteristic.getFeaturedId());
        }
        return characteristicService.list(wrapper);
    }

    /**
     * 获取推荐特色
     * @param characteristic
     * @return
     */
    @GetMapping("/recommend/{userId}/{featuredClassification}")
    public List<Characteristic> getRecommendCharacteristics(Characteristic characteristic, @PathVariable Integer userId, @PathVariable Integer featuredClassification) {

        List<Characteristic> characteristics = new ArrayList<>();

        QueryWrapper<Characteristic> wrapper = new QueryWrapper<>();
        if (characteristic.getFeaturedTitle() != null && !characteristic.getFeaturedTitle().isEmpty()) {
            wrapper.like("featured_title", characteristic.getFeaturedTitle());
        }
        if (characteristic.getFeaturedClassification() != null && characteristic.getFeaturedClassification() != 0) {
            wrapper.eq("featured_classification", characteristic.getFeaturedClassification());
        }
        if (characteristic.getHometownId() != null && characteristic.getHometownId() != 0) {
            wrapper.eq("hometown_id", characteristic.getHometownId());
        }
        if (characteristic.getFeaturedId() != null && characteristic.getFeaturedId() != 0) {
            wrapper.eq("featured_id", characteristic.getFeaturedId());
        }
        characteristics = characteristicService.list(wrapper);

        // 获取用户信息
        User user = userService.getById(userId.longValue());
        if (user == null) {
            return characteristics;
        }
        // 获取用户年龄
        Integer age = null;
        try {
            age = Integer.valueOf(user.getAge());
        } catch (NumberFormatException e) {
            // 处理年龄转换异常
            return characteristics;
        }
        String gender = user.getGender();

        // 获取用户收藏的特色
        QueryWrapper<Collect> collectQueryWrapper = new QueryWrapper<>();
        collectQueryWrapper.eq("user", user.getId());
        collectQueryWrapper.eq("category", featuredClassification);
        List<Collect> collectList = collectService.list(collectQueryWrapper);
        System.out.println("用户收藏的特色"+collectList);
        // 提取用户收藏的特色ID
        Set<Long> userCollectIds = new HashSet<>();
        for (Collect c : collectList) {
            userCollectIds.add(c.getCharacteristic());
        }

        // 优先添加用户收藏的特色
        List<Characteristic> userCollectedCharacteristics = new ArrayList<>();
        List<Characteristic> nonCollectedCharacteristics = new ArrayList<>();
        for (Characteristic c : characteristics) {
            if (userCollectIds.contains(c.getFeaturedId())) {
                userCollectedCharacteristics.add(c);
            } else {
                nonCollectedCharacteristics.add(c);
            }
        }

        System.out.println("用户收藏的特色"+userCollectedCharacteristics);

        // 获取年龄相仿的用户收藏的特色，年龄在用户年龄的大于或小于5岁区间内，性别相同
        QueryWrapper<User> ageSimilarUserWrapper = new QueryWrapper<>();
        ageSimilarUserWrapper.between("age", age - 5, age + 5);
        ageSimilarUserWrapper.eq("gender", gender);
        List<User> ageSimilarUsers = userService.list(ageSimilarUserWrapper);

        Set<Long> ageSimilarUserCollectIds = new HashSet<>();
        for (User similarUser : ageSimilarUsers) {
            QueryWrapper<Collect> similarCollectQueryWrapper = new QueryWrapper<>();
            similarCollectQueryWrapper.eq("user", similarUser.getId());
            similarCollectQueryWrapper.eq("category", featuredClassification);
            List<Collect> similarCollectList = collectService.list(similarCollectQueryWrapper);
            for (Collect c : similarCollectList) {
                ageSimilarUserCollectIds.add(c.getCharacteristic());
            }
        }

        // 再添加年龄相仿用户收藏的特色
        List<Characteristic> ageSimilarUserCollectedCharacteristics = new ArrayList<>();
        List<Characteristic> remainingCharacteristics = new ArrayList<>();
        for (Characteristic c : nonCollectedCharacteristics) {
            if (ageSimilarUserCollectIds.contains(c.getFeaturedId())) {
                ageSimilarUserCollectedCharacteristics.add(c);
            } else {
                remainingCharacteristics.add(c);
            }
        }

        // 合并排序后的列表
        List<Characteristic> sortedCharacteristics = new ArrayList<>();
        sortedCharacteristics.addAll(userCollectedCharacteristics);
        sortedCharacteristics.addAll(ageSimilarUserCollectedCharacteristics);
        sortedCharacteristics.addAll(remainingCharacteristics);

        return sortedCharacteristics;
    }

    /**
     * 添加特色
     * @param characteristic
     * @return
     */
    @PostMapping
    public boolean addCharacteristic(@RequestBody Characteristic characteristic) {
        characteristic.setCreateTime(new Date());
        return characteristicService.save(characteristic);
    }

    /**
     * 更新特色
     * @param characteristic
     * @return
     */
    @PutMapping
    public boolean updateCharacteristic(@RequestBody Characteristic characteristic) {
        return characteristicService.updateById(characteristic);
    }

    /**
     * 根据id删除特色
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public boolean deleteCharacteristic(@PathVariable Integer id) {
        return characteristicService.removeById(id);
    }
}
