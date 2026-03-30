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
 * 通知发布：(ReleasingNotices)表实体类
 *
 */
@TableName("`releasing_notices`")
@Data
@EqualsAndHashCode(callSuper = false)
public class ReleasingNotices implements Serializable {

    // ReleasingNotices编号
    @TableId(value = "releasing_notices_id", type = IdType.AUTO)
    private Integer releasing_notices_id;

    // 通知标题
    @TableField(value = "`title`")
    private String title;
    // 通知方式
    @TableField(value = "`type`")
    private String type;
    // 通知内容
    @TableField(value = "`content`")
    private String content;























	// 更新时间
    @TableField(value = "update_time")
    private Timestamp update_time;

    // 创建时间
    @TableField(value = "create_time")
    private Timestamp create_time;

}
