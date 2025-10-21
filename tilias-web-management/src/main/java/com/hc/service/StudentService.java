package com.hc.service;

import com.hc.pojo.PageResult;
import com.hc.pojo.Student;
import com.hc.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {
    PageResult<Student> page(StudentQueryParam studentQueryParam);

    void insert(Student student);

    Student getInfo(Integer id);

    void update(Student student);

    void delete(List<Integer> ids);

    void updateViolation(Integer id, Short score);
}
