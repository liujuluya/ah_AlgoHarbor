package com.ly.subject.infra.basic.mapper;

import com.ly.subject.infra.basic.entity.SubjectMapping;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 题目、分类、标签关系 Mapper，SQL 维护在 SubjectMappingMapper.xml 中。
 */
@Mapper
public interface SubjectMappingMapper {



    void insertBatch(List<SubjectMapping> mappingList);
}
