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
 * 志愿活动：(VoluntaryActivities)表实体类
 *
 */
@TableName("`voluntary_activities`")
@Data
@EqualsAndHashCode(callSuper = false)
public class VoluntaryActivities implements Serializable {

    // VoluntaryActivities编号
    @TableId(value = "voluntary_activities_id", type = IdType.AUTO)
    private Integer voluntary_activities_id;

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
    // 活动人数
    @TableField(value = "`number_of_activities`")
    private Double number_of_activities;
    // 封面图片
    @TableField(value = "`cover_image`")
    private String cover_image;
    // 活动简介
    @TableField(value = "`activity_profile`")
    private String activity_profile;


    // 点赞数
    @TableField(value = "praise_len")
    private Integer praise_len;

    // 收藏数
    @TableField(value = "collect_len")
    private Integer collect_len;

    // 评论数
    @TableField(value = "comment_len")
    private Integer comment_len;















		// 报名限制次数
	@TableField(value = "activity_registration_limit_times")
	private String activity_registration_limit_times;
	
							


                                                            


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
