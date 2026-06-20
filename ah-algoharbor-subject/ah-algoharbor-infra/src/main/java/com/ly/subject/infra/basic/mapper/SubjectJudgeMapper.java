package com.ly.subject.infra.basic.mapper;

import com.ly.subject.infra.basic.entity.SubjectJudge;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 判断题 Mapper，SQL 维护在 SubjectJudgeMapper.xml 中。
 */
@Mapper
public interface SubjectJudgeMapper {

    /**
     * 新增判断题答案。
     */
    int insert(SubjectJudge subjectJudge);

    /**
     * 根据题目 ID 查询判断题答案。
     */
    SubjectJudge queryBySubjectId(@Param("subjectId") Long subjectId);
}
