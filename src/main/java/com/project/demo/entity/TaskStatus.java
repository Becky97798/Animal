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
 * 任务状态：(TaskStatus)表实体类
 *
 */
@TableName("`task_status`")
@Data
@EqualsAndHashCode(callSuper = false)
public class TaskStatus implements Serializable {

    // TaskStatus编号
    @TableId(value = "task_status_id", type = IdType.AUTO)
    private Integer task_status_id;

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
    // 志愿用户
    @TableField(value = "`volunteer_users`")
    private Integer volunteer_users;
    // 完成日期
    @TableField(value = "`completion_date`")
    private Timestamp completion_date;
    // 救助数量
    @TableField(value = "`number_of_rescues`")
    private Double number_of_rescues;
    // 任务状态
    @TableField(value = "`task_status`")
    private String task_status;
    // 服务时长
    @TableField(value = "`service_duration`")
    private String service_duration;
    // 服务记录
    @TableField(value = "`service_records`")
    private String service_records;



















		// 档案限制次数
	@TableField(value = "animal_archives_limit_times")
	private String animal_archives_limit_times;
		// 记录限制次数
	@TableField(value = "treatment_record_limit_times")
	private String treatment_record_limit_times;
	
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
