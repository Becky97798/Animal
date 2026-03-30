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
 * 动物档案：(AnimalArchives)表实体类
 *
 */
@TableName("`animal_archives`")
@Data
@EqualsAndHashCode(callSuper = false)
public class AnimalArchives implements Serializable {

    // AnimalArchives编号
    @TableId(value = "animal_archives_id", type = IdType.AUTO)
    private Integer animal_archives_id;

    // 动物编号
    @TableField(value = "`animal_number`")
    private String animal_number;
    // 动物类型
    @TableField(value = "`animal_type`")
    private String animal_type;
    // 动物年龄
    @TableField(value = "`animal_age`")
    private String animal_age;
    // 动物性别
    @TableField(value = "`animal_gender`")
    private String animal_gender;
    // 健康状态
    @TableField(value = "`health_status`")
    private String health_status;
    // 发现时间
    @TableField(value = "`discovery_time`")
    private Timestamp discovery_time;
    // 发现地点
    @TableField(value = "`discovery_location`")
    private String discovery_location;
    // 志愿用户
    @TableField(value = "`volunteer_users`")
    private Integer volunteer_users;
    // 完成日期
    @TableField(value = "`completion_date`")
    private Timestamp completion_date;
    // 动物状态
    @TableField(value = "`animal_state`")
    private String animal_state;
    // 动物相片
    @TableField(value = "`pet_photo`")
    private String pet_photo;
    // 详情简介
    @TableField(value = "`specificss_introduction`")
    private String specificss_introduction;




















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
