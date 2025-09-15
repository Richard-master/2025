package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.example.model.Characteristic;
import org.example.model.NewsInfo;
import org.example.service.NewsInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/newsinfo")
public class NewsInfoController {
    @Autowired
    private NewsInfoService newsInfoService;

    /**
     * 根据id查询资讯
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public NewsInfo getNewsInfoById(@PathVariable Integer id) {
        return newsInfoService.getById(id);
    }

    /**
     * 查询所有资讯
     * @return
     */
    @GetMapping
    public List<NewsInfo> getAllNewsInfos(NewsInfo newsInfo) {
        QueryWrapper<NewsInfo> wrapper = new QueryWrapper<>();
        if (newsInfo.getNewsTitle() != null && !newsInfo.getNewsTitle().isEmpty()) {
            wrapper.like("news_title", newsInfo.getNewsTitle());
        }
        if (newsInfo.getNewsStyle() != null && !newsInfo.getNewsStyle().isEmpty()) {
            wrapper.like("news_style", newsInfo.getNewsStyle());
        }
        if (newsInfo.getHometownId() != null && newsInfo.getHometownId() != 0) {
            wrapper.eq("hometown_id", newsInfo.getHometownId());
        }
        if (newsInfo.getInformationId() != null && newsInfo.getInformationId() != 0) {
            wrapper.eq("information_id", newsInfo.getInformationId());
        }
        return newsInfoService.list(wrapper);
    }

    /**
     * 添加资讯
     * @param newsInfo
     * @return
     */
    @PostMapping
    public boolean addNewsInfo(@RequestBody NewsInfo newsInfo) {
        newsInfo.setCreateTime(new Date());
        return newsInfoService.save(newsInfo);
    }

    /**
     * 更新资讯
     * @param newsInfo
     * @return
     */
    @PutMapping
    public boolean updateNewsInfo(@RequestBody NewsInfo newsInfo) {
        return newsInfoService.updateById(newsInfo);
    }

    /**
     * 根据id删除资讯
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public boolean deleteNewsInfo(@PathVariable Integer id) {
        return newsInfoService.removeById(id);
    }
}
