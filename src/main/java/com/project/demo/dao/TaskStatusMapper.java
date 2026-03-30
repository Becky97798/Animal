package com.project.demo.dao;

import com.project.demo.dao.base.BaseMapper;
import com.project.demo.entity.TaskStatus;
import org.apache.ibatis.annotations.Mapper;

/**
 * 任务状态：(TaskStatus)Mapper接口
 *
 */
@Mapper
public interface TaskStatusMapper extends BaseMapper<TaskStatus>{

}
