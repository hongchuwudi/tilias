package com.hc.interrceptor;

import com.hc.utils.CurrentHolder;
import com.hc.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {
    //  资源方法运行前处理
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        //  1.获取请求路径
        String requestURI = request.getRequestURI();

        //  2.判断是否是登录请求,如果路径包含/login 说明是登录请求直接放行
        if(requestURI.contains("/login")){
            log.info("登录请求,放行");
            return true;
        }

        //  3.获取请求头中的token
        String token = request.getHeader("token");

        //  4.判断token是否存在,如果不存在,说明用户没有登录返回错误信息(401 状态码)
        if(token == null || token.isEmpty()){
            log.info("令牌为空,响应401");
            response.getWriter().write("用户未登录,请先登录");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);    //  401未认证
            return false;
        }

        //  5.如果token存在,检验令牌,如果检验失败,返回错误信息(401 状态码)
        try {
            Claims claims = JwtUtils.parseToken(token);
            Integer empId = Integer.valueOf(claims.get("id").toString());
            CurrentHolder.setCurrentId(empId);
            log.info("当前登录员工ID:{},将其存入ThreadLocal",empId);

        } catch (Exception e) {
            log.info("令牌非法,响应401");
            response.getWriter().write("用户未登录,请先登录");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);    //  401未认证
            return false;
        }

        //  6.校验通过直接放行
        log.info("令牌合法,放行");
        return true;
    }


}
