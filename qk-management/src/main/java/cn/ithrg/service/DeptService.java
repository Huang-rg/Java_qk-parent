package cn.ithrg.service;

import cn.ithrg.common.PageBean;

public interface DeptService {
    PageBean findByPageAndCondition(String name, Integer status, Integer page, Integer pageSize);
}
