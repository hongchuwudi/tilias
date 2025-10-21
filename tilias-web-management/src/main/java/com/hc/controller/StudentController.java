package com.hc.controller;

import com.hc.anno.LogOperation;
import com.hc.pojo.PageResult;
import com.hc.pojo.Result;
import com.hc.pojo.Student;
import com.hc.pojo.StudentQueryParam;
import com.hc.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@Slf4j
public class StudentController {
    @Autowired
    private StudentService studentService;

    //  条件分页查询
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam){
        log.info("分页查询: {}",studentQueryParam);
        PageResult<Student> pageResult = studentService.page(studentQueryParam);
        return Result.success(pageResult);
    }

    //  根据id查看学生信息
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("回显学生信息: {}",id);
        Student student = studentService.getInfo(id);
        return Result.success(student);
    }

    //  添加学员信息
    @PostMapping
    @LogOperation
    public Result insert(@RequestBody Student student){
        log.info("添加学员信息:");
        studentService.insert(student);
        return Result.success();
    }

    //  修改学生基本信息
    @PutMapping
    @LogOperation
    public Result update(@RequestBody Student student){
        log.info("修改学生信息: {}",student);
        studentService.update(student);
        return Result.success();
    }

    //  修改该学生违规信息
    @LogOperation
    @PutMapping("/violation/{id}/{score}")
    public Result update(@PathVariable Integer id,@PathVariable Short score){
        log.info("修改学生信息: {},{}",id,score);
        studentService.updateViolation(id,score);
        return Result.success();
    }

    //  批量删除学生信息
    @DeleteMapping("/{ids}")
    @LogOperation
    public Result delete(@PathVariable List<Integer> ids){
        log.info("删除学生: {}",ids);
        studentService.delete(ids);
        return Result.success();
    }
}
