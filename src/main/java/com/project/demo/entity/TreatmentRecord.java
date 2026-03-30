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
 * 救治记录：(TreatmentRecord)表实体类
 *
 */
@TableName("`treatment_record`")
@Data
@EqualsAndHashCode(callSuper = false)
public class TreatmentRecord implements Serializable {

    // TreatmentRecord编号
    @TableId(value = "treatment_record_id", type = IdType.AUTO)
    private Integer treatment_record_id;

    // 救助标题
    @TableField(value = "`rescue_title`")
    private String rescue_title;
    // 动物编号
    @TableField(value = "`animal_number`")
    private String animal_number;
    // 动物年龄
    @TableField(value = "`animal_age`")
    private String animal_age;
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
    // 志愿用户
    @TableField(value = "`volunteer_users`")
    private Integer volunteer_users;
    // 接诊医院
    @TableField(value = "`hospitals`")
    private String hospitals;
    // 医疗费用
    @TableField(value = "`medical_expenses`")
    private Double medical_expenses;
    // 治疗方案
    @TableField(value = "`treatment_plan`")
    private String treatment_plan;
    // 康复进度
    @TableField(value = "`rehabilitation_progress`")
    private String rehabilitation_progress;
    // 健康状态
    @TableField(value = "`health_status`")
    private String health_status;
    // 诊断结果
    @TableField(value = "`diagnostic_results`")
    private String diagnostic_results;




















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
