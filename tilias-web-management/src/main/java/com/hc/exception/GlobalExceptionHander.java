package com.hc.exception;

import com.hc.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice   //  全局异常注解
public class GlobalExceptionHander {

    // 处理业务异常
    @ExceptionHandler(BusinessException.class)
    public Result handleBusinessException(BusinessException e) {
        log.error("业务异常：{}", e.getMessage());
        return Result.error(e.getMessage());
    }

    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e){
        log.error("程序出错了~",e);
        String mes = e.getMessage();
        int idx = mes.indexOf("Duplicate entry");
        String errMsg = mes.substring(idx);
        String[] arr = errMsg.split(" ");
        return Result.error(arr[2] + "已存在");
    }

    // 处理其他所有异常（兜底处理）
    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e) {
        log.error("系统异常：", e);
        return Result.error("系统繁忙，请稍后再试");
    }
}
