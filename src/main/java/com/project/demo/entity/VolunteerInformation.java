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
 * 志愿者信息：(VolunteerInformation)表实体类
 *
 */
@TableName("`volunteer_information`")
@Data
@EqualsAndHashCode(callSuper = false)
public class VolunteerInformation implements Serializable {

    // VolunteerInformation编号
    @TableId(value = "volunteer_information_id", type = IdType.AUTO)
    private Integer volunteer_information_id;

    // 信息标题
    @TableField(value = "`message_title`")
    private String message_title;
    // 志愿者用户
    @TableField(value = "`volunteer_users`")
    private Integer volunteer_users;
    //  志愿姓名
    @TableField(value = "`volunteer_name`")
    private String volunteer_name;
    //  志愿特长
    @TableField(value = "`volunteer_specialty`")
    private String volunteer_specialty;
    // 志愿电话
    @TableField(value = "`volunteer_phone`")
    private String volunteer_phone;
    // 志愿性别
    @TableField(value = "`voluntary_gender`")
    private String voluntary_gender;
    // 技能标签
    @TableField(value = "`skill_label`")
    private String skill_label;
    // 救助案例
    @TableField(value = "`rescue_cases`")
    private String rescue_cases;
    // 救助次数
    @TableField(value = "`number_of_rescues`")
    private Double number_of_rescues;
    // 服务时长
    @TableField(value = "`service_duration`")
    private Double service_duration;
    // 救助完成率
    @TableField(value = "`rescue_completion_rate`")
    private Double rescue_completion_rate;
    // 封面图片
    @TableField(value = "`cover_image`")
    private String cover_image;
    // 详情简介
    @TableField(value = "`specificss_introduction`")
    private String specificss_introduction;


    // 点赞数
    @TableField(value = "praise_len")
    private Integer praise_len;

    // 收藏数
    @TableField(value = "collect_len")
    private Integer collect_len;

    // 评论数
    @TableField(value = "comment_len")
    private Integer comment_len;
















							


                                                            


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
