package com.hc.service;

import com.hc.pojo.LogOption;

public interface LogService {
    LogOption page(Integer page, Integer pageSize);
}
