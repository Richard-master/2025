package org.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.example.model.Comment;
import org.example.model.User;
import org.example.service.CommentService;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/comment")
public class CommentController {
    @Autowired
    private CommentService commentService;

    @Autowired
    private UserService userService;
    /**
     * 根据id查询评论
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Comment getCommentById(@PathVariable Integer id) {
        return commentService.getById(id);
    }

    /**
     * 查询所有评论
     * @return
     */
    @GetMapping
    public List<Comment> getAllComments(Comment comment) {
        QueryWrapper<Comment> wrapper = new QueryWrapper<>();
        if (comment.getCommentObjective() != null) {
            wrapper.like("comment_objective", comment.getCommentObjective()); // 假设数据库字段是 comment_objective
        }
        List<User> userList = userService.list();

        System.out.println(userList);
        List<Comment> commentList = commentService.list(wrapper);


        // 构建用户 ID 到用户对象的映射
        Map<Long, User> userIdToUserMap = new HashMap<>();
        for (User user : userList) {
            userIdToUserMap.put(user.getId().longValue(), user);
        }

        // 将用户对象设置到对应的评论对象中
        for (Comment comment1 : commentList) {
            Integer userId = Math.toIntExact(comment1.getCommentUser()); // 假设 Comment 实体类中有 userId 字段
            User user = userIdToUserMap.get(userId.longValue());
            comment1.setUser(user); // 假设 Comment 实体类中有 setUser 方法来设置关联的用户
        }
        System.out.println(commentList);

        return commentList;
    }

    /**
     * 添加评论
     * @param comment
     * @return
     */
    @PostMapping
    public boolean addComment(@RequestBody Comment comment) {
        comment.setCreateTime(new Date());
        return commentService.save(comment);
    }

    /**
     * 更新评论
     * @param comment
     * @return
     */
    @PutMapping
    public boolean updateComment(@RequestBody Comment comment) {
        return commentService.updateById(comment);
    }

    /**
     * 根据id删除评论
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public boolean deleteComment(@PathVariable Integer id) {
        return commentService.removeById(id);
    }
}
