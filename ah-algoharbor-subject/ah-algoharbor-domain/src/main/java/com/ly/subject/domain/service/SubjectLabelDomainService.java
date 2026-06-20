package com.ly.subject.domain.service;

import com.ly.subject.domain.entity.SubjectLabelBo;
import com.ly.subject.domain.entity.SubjectMappingBo;

import java.util.List;

/**
 * 题目标签领域服务。
 */
public interface SubjectLabelDomainService {

    /**
     * 新增标签。
     */
    Boolean add(SubjectLabelBo subjectLabelBo);

    /**
     * 更新标签。
     */
    Boolean update(SubjectLabelBo subjectLabelBo);

    /**
     * 删除标签。
     */
    Boolean delete(SubjectLabelBo subjectLabelBo);

    /**
     * 根据分类查询标签。
     */
    List<SubjectLabelBo> queryLabelByCategoryId(SubjectLabelBo subjectLabelBo);
}