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
 * 科普信息：(PopularScienceInformation)表实体类
 *
 */
@TableName("`popular_science_information`")
@Data
@EqualsAndHashCode(callSuper = false)
public class PopularScienceInformation implements Serializable {

    // PopularScienceInformation编号
    @TableId(value = "popular_science_information_id", type = IdType.AUTO)
    private Integer popular_science_information_id;

    // 动物名称
    @TableField(value = "`pet_name`")
    private String pet_name;
    // 动物类型
    @TableField(value = "`pet_type`")
    private String pet_type;
    // 动物习性
    @TableField(value = "`pet_habit`")
    private String pet_habit;
    // 科普视频
    @TableField(value = "`popular_science_vuser_ideo`")
    private String popular_science_vuser_ideo;
    // 封面图片
    @TableField(value = "`cover_image`")
    private String cover_image;
    // 动物简介
    @TableField(value = "`pet_profile`")
    private String pet_profile;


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
