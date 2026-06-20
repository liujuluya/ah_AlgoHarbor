package com.ly.subject.infra.basic.mapper;

import com.ly.subject.infra.basic.entity.SubjectLabel;
import com.ly.subject.infra.basic.entity.SubjectMapping;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 题目标签 Mapper，SQL 维护在 SubjectLabelMapper.xml 中。
 */
@Mapper
public interface SubjectLabelMapper {

    /**
     * 新增题目标签。
     */
    int insert(SubjectLabel subjectLabel);

    /**
     * 更新题目标签。
     */
    int update(SubjectLabel subjectLabel);

    /**
     * 根据分类查询标签。
     */
    List<SubjectMapping> queryLabelByCategoryId(SubjectMapping subjectMapping);


    List<SubjectLabel> batchQueryById(List<Long> labelIdList);
}