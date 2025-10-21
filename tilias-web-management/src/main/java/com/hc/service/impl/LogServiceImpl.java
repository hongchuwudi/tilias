package com.hc.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.hc.mapper.LogMapper;
import com.hc.mapper.OperateLogMapper;
import com.hc.pojo.LogOption;
import com.hc.pojo.OperateLog;
import com.hc.service.LogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
public class LogServiceImpl implements LogService {
    @Autowired private LogMapper logMapper;
    @Autowired private OperateLogMapper operateLogMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public LogOption page(Integer page, Integer pageSize) {
        //  设置一个初始的值来设置默认的页数

        page = (page == null) ? 1 : page;
        pageSize = (pageSize == null) ? 5 : pageSize;

        //  pageHelper进行分页设置
        PageHelper.startPage(page,pageSize);

//        //  查询全部数据量
//        Integer total = operateLogMapper.count();

        //  查询所有的日志信息并封装到list集合当中去
        List<OperateLog> list = operateLogMapper.selectAndLimit();
        Page<OperateLog> pages = (Page<OperateLog>) list;
        return new LogOption((int) pages.getTotal(),pages.getResult());
    }
}
