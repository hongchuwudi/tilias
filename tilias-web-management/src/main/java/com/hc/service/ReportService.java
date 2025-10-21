package com.hc.service;

import com.hc.pojo.ClaStuNumOption;
import com.hc.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {
    //  统计员工职位人数
    JobOption getEmpJobData();
    //  统计员工性别比例
    List<Map<String, Object>> getGenderData();
    //  统计学生学历人数
    List<Map<String, Object>> getdDgreeList();
    //  统计班级学生人数
    ClaStuNumOption getStudentNumList();
}
