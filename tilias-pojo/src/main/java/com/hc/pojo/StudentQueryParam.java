package com.hc.pojo;

import lombok.Data;

@Data
public class StudentQueryParam {
    private Integer page = 1;       //  默认页数展示
    private Integer pageSize = 5;   //  默认行数展示
    private String name;            //  姓名
    private Integer degree;          //  学历
    private Integer clazzId;         //  所在班级id
}
