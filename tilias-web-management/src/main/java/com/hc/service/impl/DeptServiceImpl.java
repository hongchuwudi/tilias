package com.hc.service.impl;

import com.hc.exception.BusinessException;
import com.hc.exception.ErrorCode;
import com.hc.mapper.DeptMapper;
import com.hc.mapper.EmpMapper;
import com.hc.pojo.Dept;
import com.hc.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {

    @Autowired private DeptMapper deptMapper;
    @Autowired private EmpMapper empMapper;

    //  查找所有的部门
    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    //  删除-根据id
    @Override
    public void deleteById(Integer id) {
        //  校验部门是否还有人
        Integer empCount = empMapper.isNullDept(id);
        if(empCount > 0)
            throw new BusinessException(ErrorCode.CLASS_HAS_STUDENTS, "部门中还有" + empCount + "名员工，无法删除");
        //  执行删除操作
        deptMapper.deleteById(id);
    }

    //  新增部门
    @Override
    public void save(Dept dept) {
        //  先补全基础属性-createTime 和 updateTime
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(dept.getCreateTime());
        deptMapper.insert(dept);
    }

    //  通过id获取部门
    @Override
    public Dept getById(Integer id) {
        return deptMapper.getById(id);
    }

    //  更新部门信息
    @Override
    public void update(Dept dept) {
        //  1.补全基础属性-updateTime
        dept.setUpdateTime(LocalDateTime.now());

        //  2.调用Mapper接口更新数据
        deptMapper.update(dept);
    }
}
