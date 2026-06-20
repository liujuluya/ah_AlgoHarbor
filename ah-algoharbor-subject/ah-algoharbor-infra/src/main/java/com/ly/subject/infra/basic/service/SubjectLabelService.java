package com.ly.subject.infra.basic.service;

import com.ly.subject.infra.basic.entity.SubjectLabel;
import com.ly.subject.infra.basic.entity.SubjectMapping;

import java.util.List;

/**
 * 题目标签基础服务。
 */
public interface SubjectLabelService {

    /**
     * 新增题目标签。
     */
    boolean save(SubjectLabel subjectLabel);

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