package com.hc.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.hc.exception.BusinessException;
import com.hc.exception.ErrorCode;
import com.hc.mapper.ClazzMapper;
import com.hc.mapper.StudentMapper;
import com.hc.pojo.Clazz;
import com.hc.pojo.ClazzQueryParam;
import com.hc.pojo.PageResult;
import com.hc.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;
    @Autowired
    private StudentMapper studentMapper;

    //  分页查询
    @Override
    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam) {
        // 分页查询
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());
        List<Clazz> rows =  clazzMapper.list(clazzQueryParam);
        Page<Clazz> page = (Page<Clazz>) rows;
        //  更新数据
        LocalDateTime now = LocalDateTime.now();
        rows.forEach(row -> {
            if (row.getBeginDate() == null || row.getEndDate() == null) {
                row.setStatus("未知状态");
                return;
            }
            row.setStatus(
                    now.isBefore(row.getBeginDate().atStartOfDay()) ? "未开班" :
                            now.isAfter(row.getEndDate().atStartOfDay()) ? "已结课" : "在读中"
            );
        });

        return new PageResult<>(page.getTotal(), rows);
    }

    //  添加班级
    @Override
    public void save(Clazz clazz) {
        //  补充基本信息
        LocalDateTime now = LocalDateTime.now();
        clazz.setCreateTime(now);
        clazz.setUpdateTime(now);
        //  添加员工
        clazzMapper.insert(clazz);
    }

    //  根据id获取班级信息
    @Override
    public Clazz getInfo(Integer id) {
        return clazzMapper.selectById(id);
    }

    //  更新班级信息
    @Override
    public void update(Clazz clazz) {
        //  更新基本信息
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.updateById(clazz);
    }

    //  删除班级信息
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Integer id) {
        // 业务规则校验
        Integer studentCount = studentMapper.countClaNumByClaId(id);
        if (studentCount > 0) throw new BusinessException(ErrorCode.CLASS_HAS_STUDENTS, "班级中还有" + studentCount + "名学生，无法删除");

        // 执行操作
       clazzMapper.deleteById(id);
    }

    //  查找所有班级
    @Override
    public List<Clazz> findAll() {
        return clazzMapper.SelectAll();
    }

}


