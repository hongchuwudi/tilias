package com.hc;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

//@ComponentScan(basePackages = {"com.example","com.hc"})
@ServletComponentScan   //  开启了springboot对servlet组件的支持
@SpringBootApplication
public class TiliasWebManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(TiliasWebManagementApplication.class, args);
    }
}
