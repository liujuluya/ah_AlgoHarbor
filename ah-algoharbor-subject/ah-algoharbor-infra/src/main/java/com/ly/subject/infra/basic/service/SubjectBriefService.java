package com.ly.subject.infra.basic.service;

import com.ly.subject.infra.basic.entity.SubjectBrief;

/**
 * 简答题基础服务。
 */
public interface SubjectBriefService {

    /**
     * 新增简答题答案。
     */
    Boolean save(SubjectBrief subjectBrief);

    /**
     * 根据题目 ID 查询简答题答案。
     */
    SubjectBrief queryBySubjectId(Long subjectId);
}
