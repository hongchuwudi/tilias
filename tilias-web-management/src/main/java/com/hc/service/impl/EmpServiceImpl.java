package com.hc.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.hc.mapper.EmpExprMapper;
import com.hc.mapper.EmpMapper;
import com.hc.pojo.*;
import com.hc.service.EmpLogService;
import com.hc.service.EmpService;
import com.hc.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service        //三层架构-service
public class EmpServiceImpl implements EmpService {
    //  依赖注入
    @Autowired private EmpMapper empMapper;
    @Autowired private EmpExprMapper empExprMapper;
    @Autowired private EmpLogService empLogService;

    //  原始分页查询逻辑
//    @Override
//    public PageResult<Emp> page( Integer page,Integer pageSize) {
//        //  1.调用mapper接口查询总记录数
//        Long total = empMapper.count();
//        //  2.调用mapper接口查询结果列表
//        List<Emp> rows = empMapper.list((page - 1) * pageSize,pageSize);
//        //  3.封装结果 pageResult
//        return new PageResult<Emp>(total,rows);
//    }

    //  pagehelper分页查询逻辑
    @Override
    public PageResult<Emp> page(EmpQueryParam eqp) {
        //  1.设置分页参数
        PageHelper.startPage(eqp.getPage(), eqp.getPageSize());

        //  2.调用mapper接口查询结果列表
        List<Emp> rows = empMapper.list(eqp);

        //  3.解析查询结果 并 封装结果 pageResult
        Page<Emp> p = (Page<Emp>) rows;
        return new PageResult<>(p.getTotal(), p.getResult());
    }

    //  增加员工信息
    @Override
    @Transactional(rollbackFor = Exception.class)  //  事物管理(默认只有运行异常runtimeException才会回滚)
    public void save(Emp emp) {
        try {
            //  1.保存员工的基本信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(emp.getCreateTime());
            empMapper.insert(emp);

            //  2.保存员工的工作经历
            List<EmpExpr> exprList = emp.getExprList();
            if (!CollectionUtils.isEmpty(exprList)) {
                //  遍历集合
                exprList.forEach(empExpr -> empExpr.setEmpId(emp.getId()));
                empExprMapper.insertBatch(exprList);
            }
        } finally {
            //  3.记录日志
            EmpLog empLog = new EmpLog(null, LocalDateTime.now(), "新增员工" + emp);
            empLogService.insertLog(empLog);
        }
    }

    //  删除员工信息和工作经历
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(List<Integer> ids) {
        empMapper.deleteByIds(ids);
        empExprMapper.deleteByEmpIds(ids);
        log.info("删除员工信息和工作经历: {}", ids);
    }

    //  根据id获取员工信息
    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }

    //  更新员工信息
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Emp emp) {
        //  根据ID更新基本信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);

        //  根据ID修改该员工工作经历信息(先删后加)
        empExprMapper.deleteByEmpIds(Collections.singletonList(emp.getId()));
        List<EmpExpr> exprList = emp.getExprList();
        if (!CollectionUtils.isEmpty(exprList)) {
            exprList.forEach(empExpr -> empExpr.setEmpId(emp.getId()));
            empExprMapper.insertBatch(exprList);
        }
    }

    //  查询用户密码和用户名是否存在
    @Override
    public LoginInfo login(Emp emp) {
        //  1.调用mapper层来校验用户名和密码
        Emp e = empMapper.selectByUnameAndPass(emp);
        //  2.判断: 用户存在组装登录信息
        if(e != null){
            log.info("登录查询结果,员工信息: {}",e);
            //  生成jwt令牌
            Map<String,Object> claims = new HashMap<>();
            claims.put("id",e.getId());
            claims.put("username",e.getUsername());
            String jwt = JwtUtils.generateToken(claims);
            //  返回结果
            return new LoginInfo(e.getId(), e.getUsername(), e.getName(), jwt);
        }


        //  判断是否存在该用户 存在返回名和密码 否则为空
        return null;
    }

    //  查询所有员工信息
    @Override
    public List<Emp> findAll() {
        return empMapper.selectAll();
    }

}
