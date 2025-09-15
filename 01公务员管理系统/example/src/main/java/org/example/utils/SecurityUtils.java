package org.example.utils;

import org.example.domain.User;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

@Component
public class SecurityUtils {

    private static UserService staticUserService;

    @Autowired
    @Lazy
    private UserService userService;

    @PostConstruct
    private void initStaticUserService() {
        staticUserService = this.userService;
    }

    /**
     * 获取当前登录用户的用户名。
     *
     * @return 当前登录用户的用户名。
     */
    public static String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof UserDetails) {
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            return userDetails.getUsername();
        }
        return null;
    }

    /**
     * 获取当前登录用户的ID。
     *
     * @return 当前登录用户的ID。
     */
    public static Long getCurrentUserId() {
        String username = getCurrentUsername();
        if (username != null) {
            // 从数据库或其他服务获取用户ID
            // 例如，通过UserService从数据库获取User对象，然后返回User的ID
            User user = staticUserService.findByUsername(username);
            if (user != null) {
                return user.getId();
            }
        }
        return null;
    }
}
