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
 * 领养信息：(AdoptionInformation)表实体类
 *
 */
@TableName("`adoption_information`")
@Data
@EqualsAndHashCode(callSuper = false)
public class AdoptionInformation implements Serializable {

    // AdoptionInformation编号
    @TableId(value = "adoption_information_id", type = IdType.AUTO)
    private Integer adoption_information_id;

    // 动物名称
    @TableField(value = "`animal_name`")
    private String animal_name;
    // 动物品种
    @TableField(value = "`animal_breed`")
    private String animal_breed;
    // 动物类型
    @TableField(value = "`pet_type`")
    private String pet_type;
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
    // 封面图片
    @TableField(value = "`cover_image`")
    private String cover_image;
    // 领养须知
    @TableField(value = "`adoption_notice`")
    private String adoption_notice;

    // 点击数
    @TableField(value = "hits")
    private Integer hits;

    // 点赞数
    @TableField(value = "praise_len")
    private Integer praise_len;

    // 收藏数
    @TableField(value = "collect_len")
    private Integer collect_len;

    // 评论数
    @TableField(value = "comment_len")
    private Integer comment_len;















		// 领养限制次数
	@TableField(value = "application_for_adoption_limit_times")
	private String application_for_adoption_limit_times;
	
							


                                                            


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
