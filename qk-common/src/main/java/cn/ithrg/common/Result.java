package cn.ithrg.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * （qkbz3）
 * 该类用于统一应用接口的响应结果，包含三部分
 * code：结果码
 * msg：错误提示
 * data：数据
 */
/* 知识点：
你只要分模块开发，每次导包都要考虑一件事情——这个包是给所有模块用的还是单独自己用的
如果给所有模块用的，大家可以在父工程定义成家产；如果不是所有模块用的，可以声明成家规；
这里是所有模块要用，所以去：D:\Desktop\Evolution\TTC\qk-parent\qk-common\pom.xml 引入 lombok 依赖
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Result {
    private Integer code;
    private String msg;
    private Object data;

    // 内置一些创建本类对象的方式，让使用者统一格式。疑惑答疑：为什么是 data 不是 PageBean ？两不是一个东西吗？我懂了，是不是 data 能装所有。
    public static Result ok(Object data) {
        return new Result(1, "操作成功", data);
    }

    public static Result ok(String msg, Object data) {
        return new Result(1, msg, data);
    }

    public static Result error(String msg) {
        return new Result(0, msg, null);
    }
}
