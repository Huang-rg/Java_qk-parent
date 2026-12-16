// 部门列表查询接口
package cn.ithrg.controller;

import cn.ithrg.common.PageBean;
import cn.ithrg.common.Result;
import cn.ithrg.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/depts") // 请求路径映射注解
public class DeptController {

    // 注入 DeptService 层的对象
    @Autowired
    private DeptService deptService;

    @GetMapping //
    public Result findByPageAndCondition(
            String name,
            @RequestParam Integer status,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize
    ) {
        // 1、接收参数
        // 2、将数据交给 service 层去处理
        PageBean pb = deptService.findByPageAndCondition(name, status, page, pageSize);
        // 3、将结果返回给前端
        return pb == null ? Result.error("查询失败") : Result.ok("查询成功", pb);
    }
}
