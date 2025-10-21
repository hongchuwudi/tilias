package com.hc.mapper;

import com.hc.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper //  三层架构-mapper
public interface DeptMapper {
    //  1.挑拣重命名
//@Results({
//        @Result(column = "create_time",property = "createTime"),
//        @Result(column = "update_time",property = "updateTime")}
//)
//    @Select("select * from dept order by update_time desc")
    //  2.sql起别名
//    @Select("select id,name,create_time createTime,update_time updateTime from dept order by update_time desc")

    //  3.开启mybatis转换开关--配置yaml
    @Select("select id, name, create_time, update_time from dept order by update_time desc")
    List<Dept> findAll();

    @Delete("delete from dept where id = #{id}")    //预编译
    void deleteById(Integer id);

    @Insert("insert into dept(name, create_time, update_time) value (#{name},#{createTime},#{updateTime})")
    void insert(Dept dept);

    @Select("select id, name, create_time, update_time from dept where id = #{id}")
    Dept getById(Integer id);

    @Update("update dept set name = #{name},update_time = #{updateTime} where id = #{id}")
    void update(Dept dept);
}
