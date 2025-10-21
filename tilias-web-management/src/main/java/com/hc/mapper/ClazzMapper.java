package com.hc.mapper;

import com.hc.pojo.Clazz;
import com.hc.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface ClazzMapper {

    //  分页查询
    List<Clazz> list(ClazzQueryParam clazzQueryParam);

    //  添加班级
    @Options(useGeneratedKeys = true, keyProperty = "id")    //  主键回显
    void insert(Clazz clazz);

    //  根据班级id查询班级信息
    @Select("select c.*,e.name masterName from clazz c left join emp e on c.master_id = e.id where c.id = #{id}")
    Clazz selectById(Integer id);

    //  更新字段信息
    void updateById(Clazz clazz);

    //  删除班级信息
    @Delete("delete from clazz where id = #{id}")
    void deleteById(Integer id);

    @Select("select id,name from clazz order by update_time desc")
    List<Clazz> SelectAll();

    //  统计人数
    @MapKey("cName")
    List<Map<String, Object>> countClazzStuNumData();
}
