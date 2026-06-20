package com.ly.subject.infra.basic.mapper;

import com.ly.subject.infra.basic.entity.SubjectBrief;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 简答题 Mapper，SQL 维护在 SubjectBriefMapper.xml 中。
 */
@Mapper
public interface SubjectBriefMapper {

    /**
     * 新增简答题答案。
     */
    int insert(SubjectBrief subjectBrief);

    /**
     * 根据题目 ID 查询简答题答案。
     */
    SubjectBrief queryBySubjectId(@Param("subjectId") Long subjectId);
}
