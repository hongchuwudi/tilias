package com.hc.aop;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hc.mapper.OperateLogMapper;
import com.hc.pojo.OperateLog;
import com.hc.utils.CurrentHolder;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class OperateLogAspect {

    @Autowired
    private OperateLogMapper operateLogMapper;
    
    @Autowired
    private ObjectMapper objectMapper;

    // 定义切入点：拦截controller包下所有方法
    @Pointcut("@annotation(com.hc.anno.LogOperation)")
    public void operationPointcut() {}

    @Around("operationPointcut()")
    public Object recordOperationLog(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object result = null;
        Throwable throwable = null;
        
        try {
            result = joinPoint.proceed();
            return result;
        } catch (Throwable e) {
            throwable = e;
            throw e;
        } finally {
            // 无论成功失败都记录日志
            try {
                long costTime = System.currentTimeMillis() - startTime;
                saveLog(joinPoint, result, throwable, costTime);
            } catch (Exception e) {
                log.error("操作日志记录失败", e);
            }
        }
    }

    private void saveLog(ProceedingJoinPoint joinPoint, Object result, Throwable throwable, long costTime) {
        OperateLog operateLog = new OperateLog();

        // 设置基础信息
        operateLog.setOperateTime(LocalDateTime.now());
        operateLog.setCostTime(costTime);
        
        // 获取方法签名
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        operateLog.setClassName(signature.getDeclaringTypeName());
        operateLog.setMethodName(signature.getName());

        // 序列化参数（过滤特殊类型）
        try {
            operateLog.setMethodParams(objectMapper.writeValueAsString(
                    filterArgs(joinPoint.getArgs())
            ));
        } catch (JsonProcessingException e) {
            operateLog.setMethodParams("参数序列化失败");
        }

        // 序列化返回值/异常
        if (throwable == null) {
            try {
                operateLog.setReturnValue(objectMapper.writeValueAsString(result));
            } catch (JsonProcessingException e) {
                operateLog.setReturnValue("返回值序列化失败");
            }
        }

        // 获取操作人ID（根据实际系统实现）
        operateLog.setOperateEmpId(getCurrentUserId());

        //  记录
        log.info("记录日志操作: {}",operateLog);

        // 持久化日志
        operateLogMapper.insert(operateLog);
    }

    // 过滤无法序列化的参数
    private Object[] filterArgs(Object[] args) {
        return Arrays.stream(args)
                .map(arg -> {
                    if (arg instanceof HttpServletResponse) {
                        return arg.getClass().getSimpleName();
                    }
                    return arg;
                })
                .toArray();
    }

    // 获取当前用户ID（示例实现）
    private Integer getCurrentUserId() {
        // 实际项目中可从以下位置获取：
        // 1. Spring Security 上下文
        // 2. JWT Token 解析

        // 3. Session 会话
        return CurrentHolder.getCurrentId(); // 模拟返回用户ID
    }
}