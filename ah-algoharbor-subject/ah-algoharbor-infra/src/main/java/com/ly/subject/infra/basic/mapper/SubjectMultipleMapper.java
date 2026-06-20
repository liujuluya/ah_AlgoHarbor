package com.ly.subject.infra.basic.mapper;

import com.ly.subject.infra.basic.entity.SubjectMultiple;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 多选题选项 Mapper，SQL 维护在 SubjectMultipleMapper.xml 中。
 */
@Mapper
public interface SubjectMultipleMapper {

    /**
     * 批量新增多选题选项。
     */
    int batchInsert(List<SubjectMultiple> multipleList);

    /**
     * 根据题目 ID 查询多选题选项。
     */
    List<SubjectMultiple> queryBySubjectId(@Param("subjectId") Long subjectId);
}
