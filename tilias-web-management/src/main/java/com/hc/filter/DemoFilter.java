package com.hc.filter;

import jakarta.servlet.*;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
//@WebFilter(urlPatterns = {"/emps/*","/depts/*","/students/*","/clazzs/*","/reports/*"})
public class DemoFilter implements Filter {
    //  声明周期钩子函数-初始化方法-web服务器执行一次
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        log.info("DemoFilter init 初始化方法.....");
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        log.info("DemoFilter doFilter 拦截到了请求.....");

        //  放行
        filterChain.doFilter(servletRequest,servletResponse);
    }
    //  声明周期钩子函数-销毁方法-web服务器关闭时候执行一次
    @Override
    public void destroy() {
        log.info("DemoFilter destroy 销毁方法.....");
        Filter.super.destroy();
    }
}
