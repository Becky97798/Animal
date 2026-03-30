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
 * 活动报名：(ActivityRegistration)表实体类
 *
 */
@TableName("`activity_registration`")
@Data
@EqualsAndHashCode(callSuper = false)
public class ActivityRegistration implements Serializable {

    // ActivityRegistration编号
    @TableId(value = "activity_registration_id", type = IdType.AUTO)
    private Integer activity_registration_id;

    // 活动名称
    @TableField(value = "`activity_name`")
    private String activity_name;
    // 活动编号
    @TableField(value = "`activity_number`")
    private String activity_number;
    // 活动日期
    @TableField(value = "`activity_date`")
    private Timestamp activity_date;
    // 活动地点
    @TableField(value = "`activity_location`")
    private String activity_location;
    // 普通用户
    @TableField(value = "`ordinary_user`")
    private Integer ordinary_user;
    // 报名人数
    @TableField(value = "`number_of_enrolment`")
    private Double number_of_enrolment;
    // 报名日期
    @TableField(value = "`registration_date`")
    private Timestamp registration_date;
    // 报名备注
    @TableField(value = "`registration_remarks`")
    private String registration_remarks;




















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
