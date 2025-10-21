package com.hc.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClaStuNumOption {
    private List<Object> clazzList;   //  班级名称
    private List<Object> dataList;  //  对应人数
}
