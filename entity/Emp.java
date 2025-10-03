package cn.kgc.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.sql.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data
@TableName("employee")
public class Emp implements Serializable {
    @TableId(type = IdType.AUTO)
    private Integer id;
    @TableField("empName")
    private String empName;
    private String password;
    private String email;
    private Integer gender;
    private Date birth;
    private Integer deptId;
}
