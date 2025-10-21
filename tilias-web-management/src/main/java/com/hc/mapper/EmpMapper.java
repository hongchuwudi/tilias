package com.hc.mapper;

import com.hc.pojo.Emp;
import com.hc.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;


@Mapper
public interface EmpMapper {


    //-------------------------原始分页查询--------------------------
    //  员工总数表
//    @Select("select count(*) from emp e left join dept d on e.dept_id = d.id;")
//    public Long count();
//    //  所有员工信息
//    @Select("select e.*,d.name as deptName from emp e left join dept d on e.dept_id = d.id " +
//            "order by e.update_time desc limit #{bIdx},#{pageSize}")
//    public List<Emp> list(Integer bIdx,Integer pageSize);

    // ----------------------pagehelper分页查询------------------------------------
//    @Select("select e.*,d.name as deptName from emp e left join dept d on e.dept_id = d.id " +
//            "order by e.update_time desc")  //  注意:sql尾部有; pagehelper处理会失败

    //  传统传参
//    public List<Emp> list(String name, Integer gender, LocalDate begin, LocalDate end);

    //  对象传参
    List<Emp> list(EmpQueryParam empQueryParam);

    //  增加员工信息(需要id回显options注解)
    @Options(useGeneratedKeys = true, keyProperty = "id")    //  主键回显
    @Insert("insert into emp (username,name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)\n" +
            "values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insert(Emp emp);

    //  查询所有员工并返回
    @Select("select * from emp")
    List<Emp> selectAll();

    //  根据id删除员工
    void deleteByIds(List<Integer> ids);

    //  根据id获取员工信息
    Emp getById(Integer id);

    //  更新员工信息字段
    void updateById(Emp emp);

    //  统计员工职位人数
    @MapKey("pos")//  指定键
    List<Map<String, Object>> countEmpJobData();

    //  统计员工男女比例
    @MapKey("name")//  指定键
    List<Map<String, Object>> countEmpGenderData();

    //  检查用户名和密码
    @Select("select id,username,name from  emp where username = #{username} and password = #{password}")
    Emp selectByUnameAndPass(Emp emp);

    //  统计部门是否有员工
    @Select("select count(emp.id) num from emp where emp.dept_id = #{id}")
    Integer isNullDept(Integer id);
}
