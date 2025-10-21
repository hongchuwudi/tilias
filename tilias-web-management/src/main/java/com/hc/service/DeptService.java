package com.hc.service;

import com.hc.pojo.Dept;

import java.util.List;

public interface DeptService {

    //  查询所有的部门数据
    List<Dept> findAll();
    //  根据id删除部分
    void deleteById(Integer id);
    //  新增一个部门
    void save(Dept dept);
    //  根据id查询部门
    Dept getById(Integer id);

    void update(Dept dept);
}
