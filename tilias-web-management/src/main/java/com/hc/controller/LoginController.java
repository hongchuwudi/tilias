package com.hc.controller;

import com.hc.pojo.Emp;
import com.hc.pojo.LoginInfo;
import com.hc.pojo.Result;
import com.hc.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/login")
public class LoginController {
    @Autowired
    private EmpService empService;
    //  登录
    @PostMapping()
    public Result login(@RequestBody Emp emp){
        log.info("请求登录: {}",emp);
        LoginInfo loginInfo = empService.login(emp);
        return (loginInfo != null) ?
                Result.success(loginInfo):
                Result.error("用户名或者密码错误,请重新输入!");
    }
}
