package com.hc.controller;

import com.hc.anno.LogOperation;
import com.hc.pojo.Dept;
import com.hc.pojo.Result;
import com.hc.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/depts")
@RestController //  --- controller 和 responseBody
public class DeptController {

    @Autowired  //  依赖注入
    private DeptService deptService;

    //  查询
    @GetMapping
    public Result list() {
        List<Dept> list = deptService.findAll();
        return Result.success(list);
    }

    //  根据id查询部门 -查询回显
    @GetMapping("/{id}")
    public Result GetInfo(@PathVariable Integer id) {
        Dept dept = deptService.getById(id);
        System.out.println(dept);
        return Result.success(dept);
    }

    //  1.删除-手动接受参数
//    @DeleteMapping("/depts")
//    public Result deleteDept(HttpServletRequest request){
//        int id = Integer.parseInt(request.getParameter("id"));
//        System.out.println("删除部分的id" + id);
//        return Result.success();
//    }

    //  2.删除-自动解析参数
//    @DeleteMapping("/depts")
//    public Result deleteDept(@RequestParam("id")Integer deptId){    //  RequestParam必传参数
//        System.out.println(deptId);
//        return Result.success();
//    }

    //  3.删除-直接解析参数
    @DeleteMapping
    @LogOperation
    public Result deleteDept(Integer id) {    // 参数名称必须与api中的参数一致
        deptService.deleteById(id);
        return Result.success();
    }

    //  增加部门
    @PostMapping
    @LogOperation
    public Result save(@RequestBody Dept dept) {
        deptService.save(dept);
        return Result.success();
    }

    //  @PathVariable-根据Id查询部门
//    @GetMapping("/depts/{id}")
//    public Result GetInfo(@PathVariable("id") Integer deptId){
//        System.out.println("根部id查询部门 : " + deptId);
//        deptService.findSingleDept();
//        return Result.success();
//    }

    //  修改部门数据
    @PutMapping
    @LogOperation
    public Result updateDept(@RequestBody Dept dept){
        deptService.update(dept);
        return Result.success();
    }
}
