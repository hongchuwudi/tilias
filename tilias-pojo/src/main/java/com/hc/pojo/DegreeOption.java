package com.hc.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DegreeOption {
    private List<Object> degreeList;   //  职位
    private List<Object> dataList;  //  对应人数
}
