package com.hc.service.impl;

import com.hc.mapper.EmpLogMapper;
import com.hc.pojo.EmpLog;
import com.hc.service.EmpLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmpLogServiceImpl implements EmpLogService {

    @Autowired
    private EmpLogMapper empLogMapper;
    
    @Override   //  requires_new 无论如何外边有没有事物都要创建事物,无论外面的事物是否成功,内部的事物都不影响
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void insertLog(EmpLog empLog) {
        empLogMapper.insert(empLog);
    }
}
