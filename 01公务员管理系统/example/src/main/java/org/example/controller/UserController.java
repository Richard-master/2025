package org.example.controller;

/**
 * @Classname
 * @Description
 */
import org.example.constant.HttpConstants;
import org.example.constant.ServiceConstants;
import org.example.domain.AjaxResponse;
import org.example.domain.User;
import org.example.service.UserService;
import org.example.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public AjaxResponse getAllUsers(@RequestParam Map<String, Object> params) {
        return new AjaxResponse(ServiceConstants.QUERY_SUCCESS,
                userService.findAllUsers(params),
                HttpConstants.HTTP_STATUS_OK);
    }

    @PostMapping
    public AjaxResponse createUser(@RequestBody User user) {
        return new AjaxResponse(ServiceConstants.ADD_SUCCESS,
                userService.createUser(user),
                HttpConstants.HTTP_STATUS_OK);
    }

    @PutMapping("/{id}")
    public AjaxResponse updateUser(@PathVariable Long id, @RequestBody User userDetails) {
        return new AjaxResponse(ServiceConstants.UPDATE_SUCCESS,
                userService.updateUser(id, userDetails),
                HttpConstants.HTTP_STATUS_OK);
    }

    @DeleteMapping("/{id}")
    public AjaxResponse deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return new AjaxResponse(ServiceConstants.DELETE_SUCCESS,
                null,
                HttpConstants.HTTP_STATUS_OK);
    }
}
