package com.hc.controller;

import com.hc.anno.LogOperation;
import com.hc.pojo.Clazz;
import com.hc.pojo.ClazzQueryParam;
import com.hc.pojo.PageResult;
import com.hc.pojo.Result;
import com.hc.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clazzs")
@Slf4j
public class ClazzController {
    @Autowired
    ClazzService clazzService;

    //  班级分页查询
    @GetMapping
    public Result Page(ClazzQueryParam clazzQueryParam){
        log.info("班级分页查询: {}",clazzQueryParam);
        PageResult<Clazz> pages = clazzService.page(clazzQueryParam);
        return Result.success(pages);
    }

    //  查询所有班级
    @GetMapping("/list")
     public Result findAll(){
        log.info("查询所有班级");
        List<Clazz> list =  clazzService.findAll();
        return Result.success(list);
    }

    //  根据id查询班级信息
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("根据id查询班级: {}",id);
        Clazz clazz = clazzService.getInfo(id);
        return Result.success(clazz);
    }

    //  班级添加
    @PostMapping
    @LogOperation
    public Result save(@RequestBody Clazz clazz){
        log.info("班级添加: {}",clazz);
        clazzService.save(clazz);
        return Result.success("添加成功!");
    }

    //  更新班级数据
    @PutMapping
    @LogOperation
    public Result update(@RequestBody Clazz clazz){
        log.info("班级修改: {}",clazz);
        clazzService.update(clazz);
        return Result.success();
    }

    //  删除班级信息
    @DeleteMapping("/{id}")
    @LogOperation
    public Result delete(@PathVariable Integer id) {
        log.info("根据id删除班级: {}",id);
        clazzService.delete(id);
        return Result.success();
    }
}


