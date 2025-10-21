package com.hc.service.impl;

import com.hc.mapper.ClazzMapper;
import com.hc.mapper.DeptMapper;
import com.hc.mapper.EmpMapper;
import com.hc.mapper.StudentMapper;
import com.hc.pojo.ClaStuNumOption;
import com.hc.pojo.JobOption;
import com.hc.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class ReportServiceImpl implements ReportService {
    @Autowired private EmpMapper empMapper;
    @Autowired private DeptMapper deptMapper;
    @Autowired private StudentMapper studentMapper;
    @Autowired private ClazzMapper clazzMapper;

    //  统计工作人数
    @Override
    public JobOption getEmpJobData() {
        List< Map<String,Object>> list = empMapper.countEmpJobData();   //  entry : pos -> num
        List<Object> jobList = list.stream().map(jobMap -> jobMap.get("pos")).toList();
        List<Object> Datalist = list.stream().map(dataMap -> dataMap.get("num")).toList();
        log.info("统计工作人数返回数据:{},{}",jobList,Datalist);
        return new JobOption(jobList,Datalist);
    }

    //  统计员工男女比例
    @Override
    public List<Map<String, Object>> getGenderData() {
        return empMapper.countEmpGenderData();
    }

    //  统计学历比例人数
    @Override
    public List<Map<String,Object>>  getdDgreeList() {
        List< Map<String,Object>> list =  studentMapper.countDegreeList();
//        List<Object> degList = list.stream().map(degMap -> degMap.get("deg")).toList();
//        List<Object> numList = list.stream().map(dataMap ->dataMap.get("num")).toList();
        return list;
    }

    //  统计班级人数(只显示前八位)
    @Override
    public ClaStuNumOption getStudentNumList() {
        List< Map<String,Object>> list = clazzMapper.countClazzStuNumData();
        List<Object> nameList = list.stream().map(nameMap -> nameMap.get("cName")).toList();
        List<Object> numList = list.stream().map(dataMap ->dataMap.get("num")).toList();
        return new ClaStuNumOption(nameList,numList);
    }
}
