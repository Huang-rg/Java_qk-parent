// 部门列表查询接口
package cn.ithrg.controller;

import cn.ithrg.common.PageBean;
import cn.ithrg.common.Result;
import cn.ithrg.dto.DeptDTO;
import cn.ithrg.pojo.Dept;
import cn.ithrg.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/*
    vo：view object ===> 主要是为匹配前端响应结果单独设定的特殊类我们称为 VO，不是和数据库表进行完美对接

    dto：data transfer object ===> 主要为了封装请求参数的 bean ，这个 bean 不是和数据库对接的，我们一般定义为 DTO
    （疑惑答疑，为啥下面的 page 和 pageSize 和不是和前端对应的吗？不应该是用 vo 吗？）

    pojo/entities ===> 专门用于和数据库的表对接的 bean ，我们一般定义成 pojo/entities
* */

@RestController
@RequestMapping("/depts") // 请求路径映射注解
public class DeptController {

    // 注入 DeptService 层的对象
    @Autowired
    private DeptService deptService;

/*
接收参数有三种
    第一种参数类型：@RequestParam（疑惑答疑，待确认）
*/

    /**
     * 分页查询条件
     *
     * @param name     部门名称
     * @param status   部门状态
     * @param page     当前页码
     * @param pageSize 每页显示的记录数
     * @return 封装结果
     */
    @GetMapping //
/*    public Result findByPageAndCondition(
            String name,
            @RequestParam Integer status,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize
    ) {*/
    public Result findByPageAndCondition(DeptDTO deptDTO) {
        // 1、接收前端参数
        // 2、参数复杂要学会封装参数。
//        DeptDTO deptDTO = new DeptDTO(name, status, page, pageSize);
        // 3、将数据交给 service 层去处理。要调业务层所以要注入业务层（就是要@Autowired 业务层）
        PageBean pb = deptService.findByPageAndCondition(deptDTO);
        // 4、统一结果然后返回给前端
        return pb == null ? Result.error("查询失败") : Result.ok("查询成功", pb);
        // 疑惑答疑：我传了两个参数，是不是只能用 Result.ok() 的两参数方法？那我重载了个寂寞啊？
    }

    /*
        根据 id 删除
        第二种路径参数：/depts/{id}
        注意事项：
            1、路径参数必须用 @PathVariable 标注才行，否则，会以为你的参数是键值对
            2、路径参数是必填项否则会参数不匹配
            3、路径参数如果是时间类型，也需要使用 @DateTimeFormat 注解进行格式化
     */
    /*
        疑点1：（链路都懂，每一层都知道在干啥，但是细节就糊涂了。）
            要去 DeptService 定义一个 int deleteById(Integer id); 抽象方法
        →
            再去 DeptServiceImpl 重写 int deleteById(Integer id); 抽象方法
    * */

    /**
     * 根据 id 删除
     *
     * @param id 部门 id
     * @return 封装结果
     */
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        int row = deptService.deleteById(id);
        return row > 0 ? Result.ok("删除成功") : Result.error("删除失败");
    }

    /*
        第三种路径参数：json 格式的参数
            如果 json 是对象我们只需要定义一个自定义类型和 json 对象属性匹配即可
            如果 json 是数组，我们可以用集合匹配
        注意：
            1、必须使用 @RequestBody 标注才行，不然以为是键值对参数
            2、时间格式的参数咋办？
                @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    * */

    /*
        疑点2：
            在本层中写添加方法
            → DeptService.java 写抽象方法
            → DeptServiceImpl 重写抽象方法
            → application.yml 配置 id 生成策略（为啥要做这一步？）
     */

    /**
     * 添加部门
     *
     * @param dept 部门对象
     * @return 封装结果
     */
    @PostMapping // 添加部门{}代表对象。[]代表数组
    public Result add(@RequestBody Dept dept) {
        int row = deptService.add(dept);
        return row > 0 ? Result.ok("添加成功") : Result.error("添加失败");
    }
}
