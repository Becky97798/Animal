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
 * 救助信息：(RescueInformation)表实体类
 *
 */
@TableName("`rescue_information`")
@Data
@EqualsAndHashCode(callSuper = false)
public class RescueInformation implements Serializable {

    // RescueInformation编号
    @TableId(value = "rescue_information_id", type = IdType.AUTO)
    private Integer rescue_information_id;

    // 救助标题
    @TableField(value = "`rescue_title`")
    private String rescue_title;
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
    // 是否亲人
    @TableField(value = "`whether_relatives`")
    private String whether_relatives;
    // 动物相片
    @TableField(value = "`animal_photos`")
    private String animal_photos;
    // 发现时间
    @TableField(value = "`discovery_time`")
    private Timestamp discovery_time;
    // 发现地点
    @TableField(value = "`discovery_location`")
    private String discovery_location;
    // 普通用户
    @TableField(value = "`ordinary_user`")
    private Integer ordinary_user;
    // 用户姓名
    @TableField(value = "`user_name`")
    private String user_name;
    // 用户电话
    @TableField(value = "`user_phone`")
    private String user_phone;
    // 详情简介
    @TableField(value = "`specificss_introduction`")
    private String specificss_introduction;





    // 审核状态
    @TableField(value = "examine_state")
    private String examine_state;



    // 审核回复
    @TableField(value = "examine_reply")
    private String examine_reply;









	// 详细地址
	@TableField(value = "mark_address")
	private String mark_address;
	
	// 详细地址经度
	@TableField(value = "mark_lng")
	private String mark_lng;
	
	// 详细地址纬度
	@TableField(value = "mark_lat")
	private String mark_lat;


		// 安排限制次数
	@TableField(value = "salvage_arrangements_limit_times")
	private String salvage_arrangements_limit_times;
	
							


                                                            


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
