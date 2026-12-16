package cn.ithrg.service;

import cn.ithrg.common.PageBean;
import cn.ithrg.mapper.DeptMapper;
import cn.ithrg.pojo.Dept;
import cn.ithrg.service.DeptService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.micrometer.common.util.StringUtils;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeptServiceImpl implements DeptService {
    // 注入 Mapper 层功能的对象
    @Autowired
    private DeptMapper deptMapper;

    @Override
    public PageBean findByPageAndCondition(String name, Integer status, Integer page, Integer pageSize) {
        // 设置分页参数
        Page p = new Page(page, pageSize);
        // 设置动态查询条件参数
        LambdaQueryWrapper<Dept> lqw = new LambdaQueryWrapper();
        lqw.like(StringUtils.isNotBlank(name), Dept::getName, name).eq(status != null, Dept::getStatus, status);
        System.out.println("SQL: " + lqw.getSqlSelect() + " WHERE: " + lqw.getSqlSegment());
        // 调用 mp 的功能完成分页条件查询
        deptMapper.selectPage(p, lqw);
        // 从查询的结果 Page 中获取总个数和当前页的数据，将数据封装到 PageBean 中
        PageBean pb = new PageBean(p.getTotal(), p.getRecords());
        // 最终将 PageBean 返回
        return pb;
    }
}
