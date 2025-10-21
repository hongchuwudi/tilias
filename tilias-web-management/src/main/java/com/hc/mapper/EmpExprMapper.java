package com.hc.mapper;

import com.hc.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpExprMapper {
    void deleteByEmpIds(List<Integer> empIds) ;

    //  批量保存员工的工作经历信息

    void insertBatch(List<EmpExpr> exprList);
}
