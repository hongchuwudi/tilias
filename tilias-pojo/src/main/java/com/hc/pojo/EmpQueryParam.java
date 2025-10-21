package com.hc.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class EmpQueryParam {
    private Integer page = 1;       //  默认页数展示
    private Integer pageSize = 5;   //  默认行数展示
    private String name;            //  姓名
    private Integer gender;         //  性别
    @DateTimeFormat(pattern = "yyyy-MM-dd") private LocalDate begin;
    @DateTimeFormat(pattern = "yyyy-MM-dd") private LocalDate end;
}
