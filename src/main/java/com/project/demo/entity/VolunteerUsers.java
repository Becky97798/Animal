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
 *  志愿用户：(VolunteerUsers)表实体类
 *
 */
@TableName("`volunteer_users`")
@Data
@EqualsAndHashCode(callSuper = false)
public class VolunteerUsers implements Serializable {

    // VolunteerUsers编号
    @TableId(value = "volunteer_users_id", type = IdType.AUTO)
    private Integer volunteer_users_id;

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
    // 资质文档
    @TableField(value = "`qualification_document`")
    private String qualification_document;
    // 技能标签
    @TableField(value = "`skill_label`")
    private String skill_label;





    // 审核状态
    @TableField(value = "examine_state")
    private String examine_state;




    // 用户编号
    @TableField(value = "user_id")
    private Integer userId;











							


                                                            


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
