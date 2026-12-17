// 疑惑答疑：所以分页查询是用 deptMapper.selectPage ？        整个文件都要梳理呀。。。
package cn.ithrg.service.Impl;

import cn.ithrg.common.PageBean;
import cn.ithrg.dto.DeptDTO;
import cn.ithrg.mapper.DeptMapper;
import cn.ithrg.pojo.Dept;
import cn.ithrg.service.DeptService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.micrometer.common.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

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

    @Override
    public int deleteById(Integer id) {
        return deptMapper.deleteById(id);
    }

    @Override
    public int add(Dept dept) {
        // 1、补全参数
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        // 2、调用 mp 方法完成保存
        int insert = deptMapper.insert(dept);
        return insert;
    }

    @Override
    public PageBean findByPageAndCondition(DeptDTO deptDTO) {
        // 1、单表的我们要习惯使用 mp 完成
        Page<Dept> page = new Page<>(deptDTO.getPage(), deptDTO.getPageSize());
        // 2、创建 mp 的条件构造器
        LambdaQueryWrapper<Dept> lqw = new LambdaQueryWrapper<>();
        // "", null, "   " ---> 只要证明不为空就是有意义 ---> 只要返回false
        lqw.like(StringUtils.isNotBlank(deptDTO.getName()), Dept::getName, deptDTO.getName()) // 这里使用 StringUtils.isNotBlank是因为是字符串
          .eq(deptDTO.getStatus() != null, Dept::getStatus, deptDTO.getStatus());// 这里不用 StringUtils.isNotBlank是因为不是字符串
        deptMapper.selectPage(page, lqw);// 疑惑答疑：所以分页查询是用 deptMapper.selectPage ？

        // 3、将查询的结果封装成接口文档要的格式
        PageBean pageBean = new PageBean(page.getTotal(), page.getRecords());
        return pageBean;
    }
}
