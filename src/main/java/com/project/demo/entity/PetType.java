package com.project.demo.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.io.Serializable;
import java.sql.Timestamp;


/**
 * 动物类型：(PetType)表实体类
 *
 */
@TableName("`pet_type`")
@Data
@EqualsAndHashCode(callSuper = false)
public class PetType implements Serializable {

    // PetType编号
    @TableId(value = "pet_type_id", type = IdType.AUTO)
    private Integer pet_type_id;

    // 动物类型
    @TableField(value = "`pet_type`")
    private String pet_type;




















							


                                                            


    // 创建用户
    @TableField(value = "create_by")
    private Integer create_by;
    
	// 更新时间
    @TableField(value = "update_time")
    private Timestamp update_time;

    // 创建时间
    @TableField(value = "create_time")
    private Timestamp create_time;

}
