package com.hc.mapper;

import com.hc.pojo.OperateLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface OperateLogMapper {

    //  插入日志数据
    @Insert("insert into operate_log (operate_emp_id, operate_time, class_name, method_name, method_params, return_value, cost_time) " +
            "values (#{operateEmpId}, #{operateTime}, #{className}, #{methodName}, #{methodParams}, #{returnValue}, #{costTime});")
    public void insert(OperateLog log);

    //  统计日志数据
    @Select("select count(o.id) from operate_log o")
    public Integer count();

    @Select("select o.*,e.name operateEmpName from operate_log o left join emp e on e.id = o.operate_emp_id")
    List<OperateLog> selectAndLimit();
}
