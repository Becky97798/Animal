package com.project.demo.dao;

import com.project.demo.dao.base.BaseMapper;
import com.project.demo.entity.PetType;
import org.apache.ibatis.annotations.Mapper;

/**
 * 动物类型：(PetType)Mapper接口
 *
 */
@Mapper
public interface PetTypeMapper extends BaseMapper<PetType>{

}
