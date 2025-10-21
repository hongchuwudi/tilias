package com.hc.filter;

import com.hc.utils.CurrentHolder;
import com.hc.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
@WebFilter(urlPatterns = {"/*"})
public class TokenFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        //  1.获取请求路径
        String requestURI = request.getRequestURI();

        //  2.判断是否是登录请求,如果路径包含/login 说明是登录请求直接放行
        if(requestURI.contains("/login")){

            log.info("登录请求,放行");
            filterChain.doFilter(servletRequest,servletResponse);
            return;
        }

        //  3.获取请求头中的token
        String token = request.getHeader("token");

        //  4.判断token是否存在,如果不存在,说明用户没有登录返回错误信息(401 状态码)
        if(token == null || token.isEmpty()){
            log.info("令牌为空,响应401");
            response.getWriter().write("用户未登录,请先登录");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);    //  401未认证
            return;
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
            return;
        }

        //  6.校验通过直接放行
        log.info("令牌合法,放行");
        filterChain.doFilter(servletRequest,servletResponse);

        //  7.执行完毕后删除threadLocal中的存储值
        CurrentHolder.remove();
    }
}
