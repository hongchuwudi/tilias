package com.hc.service;

import com.hc.pojo.Emp;
import com.hc.pojo.EmpQueryParam;
import com.hc.pojo.LoginInfo;
import com.hc.pojo.PageResult;

import java.util.List;

public interface EmpService {
    //  分页查询
//    PageResult<Emp> page(Integer page,
//                         Integer pageSize,
//                         String name,
//                         Integer gender,
//                         LocalDate begin,
//                        LocalDate end);
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    //  新增员工信息
    void save(Emp emp);
    //  根据id删除员工的信息和工作经历
    void delete(List<Integer> ids);
    //  根据id查询员工的信息和工作经历
    Emp getInfo(Integer id);
    //  修改员工信息
    void update(Emp emp);

    LoginInfo login(Emp emp);

    List<Emp> findAll();
}
