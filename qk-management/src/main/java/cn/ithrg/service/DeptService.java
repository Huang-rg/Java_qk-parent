package cn.ithrg.service;

import cn.ithrg.common.PageBean;
import cn.ithrg.dto.DeptDTO;
import cn.ithrg.pojo.Dept;

// 快捷键：alt + ctrl + B ：可以快速找到当前接口或当前类的实现类（子类）
public interface DeptService {
    PageBean findByPageAndCondition(String name, Integer status, Integer page, Integer pageSize);

    int deleteById(Integer id);

    int add(Dept dept);

    /**
     * 分页条件查询
     * @param deptDTO 查询参数
     * @return 查询结果（分页结果集）
     */
    PageBean findByPageAndCondition(DeptDTO deptDTO);// 疑惑答疑：这是？定义了一个 PageBean 类型的抽象方法
}