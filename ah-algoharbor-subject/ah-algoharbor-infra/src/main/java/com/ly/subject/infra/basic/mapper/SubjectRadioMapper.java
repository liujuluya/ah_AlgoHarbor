package com.ly.subject.infra.basic.mapper;

import com.ly.subject.infra.basic.entity.SubjectRadio;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 单选题选项 Mapper，SQL 维护在 SubjectRadioMapper.xml 中。
 */
@Mapper
public interface SubjectRadioMapper {

    /**
     * 批量新增单选题选项。
     */
    void batchInsert(List<SubjectRadio> radioList);

    /**
     * 根据题目 ID 查询单选题选项。
     */
    List<SubjectRadio> queryBySubjectId(@Param("subjectId") Long subjectId);
}
