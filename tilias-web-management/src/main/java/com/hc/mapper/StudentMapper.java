package com.hc.mapper;

import com.hc.pojo.Student;
import com.hc.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
    //  分页查询(动态查询)
    List<Student> list(StudentQueryParam studentQueryParam);

    //  统计所在班级人数
    @Select("select count(*) num from student s where s.clazz_id = #{ClazzId};")
    Integer countClaNumByClaId(Integer ClazzId);

    //  添加学生
    @Options(useGeneratedKeys = true, keyProperty = "id")    //  主键回显
    void insert(Student student);

    //  根据id回显学生信息
    Student selectById(Integer id);

    //  根据id更新学生基本信息
    void updateById(Student student);

    //  根据id更新学生违纪处分信息
    void updateViolationById(Student student);

    //  根据id批量删除学生
    void deleteByIds(List<Integer> ids);

    //  统计学历数据
    @MapKey("deg")
    List<Map<String, Object>> countDegreeList();
}
