package com.hc.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.hc.mapper.StudentMapper;
import com.hc.pojo.PageResult;
import com.hc.pojo.Student;
import com.hc.pojo.StudentQueryParam;
import com.hc.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class StudentServiceImpl implements StudentService {
    @Autowired
    StudentMapper studentMapper;

    //  分页条件查询
    @Override
    public PageResult<Student> page(StudentQueryParam studentQueryParam) {
       //   设置分页
        PageHelper.startPage(studentQueryParam.getPage(),studentQueryParam.getPageSize());
        //  调用mapper接收查询结果
        List<Student> rows = studentMapper.list(studentQueryParam);
        //  封装结果并返回
        //  page 和 row 的区别在于 page 包含更多包括分页统计页码等数据
        Page<Student> page = (Page<Student>) rows;
        return new PageResult<>(page.getTotal(),rows);
    }

    //  更新学生信息
    @Override
    public void insert(Student student) {
        //  更新基本信息
        LocalDateTime now = LocalDateTime.now();
        student.setCreateTime(now);
        student.setUpdateTime(now);

        studentMapper.insert(student);
    }

    //  根据id获取学生信息
    @Override
    public Student getInfo(Integer id) {
        return studentMapper.selectById(id);
    }

    //  根据id更新学生信息
    @Override
    public void update(Student student) {
        //  更新基本信息
        student.setUpdateTime(LocalDateTime.now());
        //  添加到数据库当中
        studentMapper.updateById(student);
    }

    //  根据id更新学生处分信息
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateViolation(Integer id, Short score) {
        Student student = studentMapper.selectById(id);
        //  更新基本信息
        student.setUpdateTime(LocalDateTime.now());
        //  执行更新内容
        student.setViolationCount((short) (student.getViolationCount() + 1));
        student.setViolationScore((short) (student.getViolationScore() + score));
        studentMapper.updateViolationById(student);
    }

    // 根据id删除学生信息
    @Override
    public void delete(List<Integer> ids) {
        studentMapper.deleteByIds(ids);
    }

}
