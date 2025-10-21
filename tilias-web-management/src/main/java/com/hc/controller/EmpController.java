package com.hc.controller;

import com.hc.anno.LogOperation;
import com.hc.pojo.Emp;
import com.hc.pojo.EmpQueryParam;
import com.hc.pojo.PageResult;
import com.hc.pojo.Result;
import com.hc.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/emps")
public class EmpController {

    @Autowired  //  依赖注入
    private EmpService empService;

    //  分页查询
//    @GetMapping
//    public Result page(@RequestParam(defaultValue = "1") Integer page,
//                       @RequestParam(defaultValue = "10") Integer pageSize,
//                       String name,
//                       Integer gender,
//                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
//                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end
//    ){
//        log.info("分页查询:{},{},{},{},{},{}",page,pageSize,name,gender,begin,end);
//        PageResult<Emp> pageResult = empService.page(page,pageSize,name,gender,begin,end);
//        return Result.success(pageResult);
//    }

    //  查询所有的员工
    @GetMapping("/list")
    public Result findAll(){
        log.info("查询所有员工信息");
        List<Emp> list = empService.findAll();
        return Result.success(list);
    }

    // 分页查询-对象传参
    @GetMapping
    public Result page(EmpQueryParam empQueryParam){
        log.info("分页查询: {}",empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    //  根据id查询员工信息
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("根据ID查询员工的信息: {}",id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }

    //  添加员工
    @PostMapping
    @LogOperation
    public Result save(@RequestBody Emp emp){
        log.info("新增员工: {}",emp);
        empService.save(emp);
        return Result.success();
    }

    //  删除员工
    @Transactional(rollbackFor = Exception.class)
    @DeleteMapping
    @LogOperation
    public Result delete(@RequestParam List<Integer> ids){
        log.info("删除员工: {}",ids);
        empService.delete(ids);
        return Result.success();
    }

    //  修改员工信息
    @PutMapping()
    @LogOperation
    public Result update(@RequestBody Emp emp){
        log.info("修改员工: {}",emp);
        empService.update(emp);
        return Result.success();
    }
}

