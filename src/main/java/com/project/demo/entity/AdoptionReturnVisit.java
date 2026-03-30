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
 * 领养回访：(AdoptionReturnVisit)表实体类
 *
 */
@TableName("`adoption_return_visit`")
@Data
@EqualsAndHashCode(callSuper = false)
public class AdoptionReturnVisit implements Serializable {

    // AdoptionReturnVisit编号
    @TableId(value = "adoption_return_visit_id", type = IdType.AUTO)
    private Integer adoption_return_visit_id;

    // 动物名称
    @TableField(value = "`animal_name`")
    private String animal_name;
    // 普通用户
    @TableField(value = "`ordinary_user`")
    private Integer ordinary_user;
    // 用户姓名
    @TableField(value = "`user_name`")
    private String user_name;
    // 申请日期
    @TableField(value = "`application_date`")
    private Timestamp application_date;
    // 回访日期
    @TableField(value = "`return_visit_date`")
    private Timestamp return_visit_date;
    // 回访相片
    @TableField(value = "`return_visit_photo`")
    private String return_visit_photo;
    // 回访简介
    @TableField(value = "`introduction_of_return_visit`")
    private String introduction_of_return_visit;




















			    // 额外信息
    @TableField(value = "extra")
    private String extra;
	// 来源表
	@TableField(value = "source_table")
	private String source_table;
	
	// 来源ID
	@TableField(value = "source_id")
	private Integer source_id;
	
	// 来源用户ID
	@TableField(value = "source_user_id")
	private Integer source_user_id;
					


                                                            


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
