package org.example.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Arrays;
import java.util.Map;

@Component
public class RequestInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 获取请求的 URL（不包括域名和端口）
        String requestUrl = request.getRequestURI();

        // 获取请求参数（返回的是一个 Map）
        Map<String, String[]> parameterMap = request.getParameterMap();

        // 打印请求 URL 和参数
        System.out.println("拦截器：请求路径为 " + requestUrl);

        // 打印请求的所有参数
        if (parameterMap != null && !parameterMap.isEmpty()) {
            for (Map.Entry<String, String[]> entry : parameterMap.entrySet()) {
                String paramName = entry.getKey();
                String[] paramValues = entry.getValue();
                System.out.println("参数名：" + paramName + ", 参数值：" + Arrays.toString(paramValues));
            }
        }

        // 返回 true 表示继续执行请求，返回 false 表示拦截请求
        return true;
    }

}
