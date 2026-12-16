// 部门列表查询接口
package cn.ithrg.controller;

import cn.ithrg.Result;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/depts") // 请求路径映射注解
public class DeptController {
    /*
        spring-web 对于建的处理：
            第一种：?键=值&键=值&键=值 ===> 键值对参数
                只需要在应用接口的方法中，定义对应的参数和前端传入的参数映射，参数名和参数类型和前端保持一致即可。
                注意：
                    当参数名和前端传入的参数名不一致咋办？
                        @RequestParam("前端参数名") 参数类型 参数名
                    当前端没设置某个参数时，我们就要提前搞默认值
                        @RequestParam(defaultValue = "默认值") 参数类型 参数名
                    如何保证前端传入某些参数呢？？？
                        @RequestParam
                    当参数是日期类型，咋接收？？？
                        LocalDateTime(LocalDate, LocalTime)
                        @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")

            第二种：/值1/值2/值3... ===> 路径参数
            第三种：{"name" = "hrg", "age" = "18", "sex" = "男"} ===> json格式的参数
    * */
    @GetMapping //
    public Result findAll(
            @RequestParam("name") String name1,
            @RequestParam Integer status,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "5") Integer pageSize,
            @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")LocalDateTime time
    ) {
        System.out.println(name1 + "==" + status + "==" + page + "==" + pageSize + "==" + time);

        return null;
    }
}
