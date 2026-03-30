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
 * 领养申请：(ApplicationForAdoption)表实体类
 *
 */
@TableName("`application_for_adoption`")
@Data
@EqualsAndHashCode(callSuper = false)
public class ApplicationForAdoption implements Serializable {

    // ApplicationForAdoption编号
    @TableId(value = "application_for_adoption_id", type = IdType.AUTO)
    private Integer application_for_adoption_id;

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
    // 普通用户
    @TableField(value = "`ordinary_user`")
    private Integer ordinary_user;
    // 用户姓名
    @TableField(value = "`user_name`")
    private String user_name;
    // 用户电话
    @TableField(value = "`user_phone`")
    private String user_phone;
    // 领养资质
    @TableField(value = "`qualification_for_adoption`")
    private String qualification_for_adoption;
    // 申请日期
    @TableField(value = "`application_date`")
    private Timestamp application_date;
    // 领养次数
    @TableField(value = "`number_of_adoption`")
    private String number_of_adoption;
    // 领养备注
    @TableField(value = "`adoption_remarks`")
    private String adoption_remarks;





    // 审核状态
    @TableField(value = "examine_state")
    private String examine_state;



    // 审核回复
    @TableField(value = "examine_reply")
    private String examine_reply;











		// 回访限制次数
	@TableField(value = "adoption_return_visit_limit_times")
	private String adoption_return_visit_limit_times;
	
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
