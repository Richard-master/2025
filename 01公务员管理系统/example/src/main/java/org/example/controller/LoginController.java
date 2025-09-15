package org.example.controller;

import org.example.constant.HttpConstants;
import org.example.constant.ServiceConstants;
import org.example.domain.AjaxResponse;
import org.example.domain.User;
import org.example.security.CustomUserDetails;
import org.example.service.UserService;
import org.example.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/auth")
public class LoginController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    /**
     * 认证用户并生成 JWT 令牌。
     *
     * @param loginRequest 包含用户名和密码的用户登录请求。
     * @return 包含 JWT 令牌和用户详细信息的响应实体。
     */
    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestBody User loginRequest) {

        // 执行用户认证
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        // 将认证信息设置到安全上下文中
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 生成 JWT 令牌
        String jwt = jwtUtils.generateToken(loginRequest.getUsername());

        // 从认证对象中获取用户详细信息
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        System.out.println(userDetails);
        //能找到用户
        if (Optional.ofNullable(userDetails.getStatus()).isPresent()){
            System.out.println(userDetails.getStatus());
            // 用户允许使用
            if (userDetails.getStatus().equals("success")){
                // 准备包含令牌和用户详细信息的响应数据
                Map<String, Object> response = new HashMap<>();
                response.put("token", jwt);
                response.put("username", userDetails.getUsername());
                response.put("roles", userDetails.getAuthorities().stream()
                        .map(authority -> authority.getAuthority())
                        .collect(Collectors.toList()));
                response.put("userId", userDetails.getId());
                response.put("menu",userDetails.getMenus());

                // 返回包含令牌和用户详细信息的响应实体
                return ResponseEntity.ok(new AjaxResponse(ServiceConstants.LOGIN_SUCCESS,response, HttpConstants.HTTP_STATUS_OK));
            }
            else{
                // 用户禁用
                return ResponseEntity.ok(new AjaxResponse(ServiceConstants.USER_FORBIDDEN,null, HttpConstants.HTTP_STATUS_FORBIDDEN));
            }
        }else{
            // 用户不存在
            return ResponseEntity.ok(new AjaxResponse(ServiceConstants.USER_NOT_FIND,null, HttpConstants.HTTP_STATUS_FORBIDDEN));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User signUpRequest) {
        if (userService.existsByUsername(signUpRequest.getUsername())) {
            return ResponseEntity
                    .badRequest()
                    .body("Error: Username is already taken!");
        }

        userService.createUser(signUpRequest);

        return ResponseEntity.ok("User registered successfully");
    }
}
