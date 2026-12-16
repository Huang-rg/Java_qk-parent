package cn.ithrg.pojo;

/**
 * POJO: 一般完全和我们数据库中的表结构保持一模一样
 */
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Dept {
    private Integer id; // 部门编号
    private String name; // 部门名称
    private Integer status; // 部门状态
    private String createTime; // 部门创建时间
    private String updateTime; // 部门更新时间
}
