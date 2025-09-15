package org.example.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class RequestInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 在请求处理之前进行拦截
        System.out.println("拦截器：请求路径为 " + request.getRequestURI());

        // 在这里可以加入认证逻辑，例如检查用户登录状态
        // 返回 true 继续处理请求，返回 false 则中断请求
        return true;
    }
}
