package com.ly.subject.infra.basic.service;

import com.ly.subject.infra.basic.entity.SubjectMultiple;

import java.util.List;

/**
 * 多选题选项基础服务。
 */
public interface SubjectMultipleService {

    /**
     * 批量新增多选题选项。
     */
    Boolean batchSave(List<SubjectMultiple> multipleList);

    /**
     * 根据题目 ID 查询多选题选项。
     */
    List<SubjectMultiple> queryBySubjectId(Long subjectId);
}
