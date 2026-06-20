package com.ly.subject.infra.basic.service;

import com.ly.subject.infra.basic.entity.SubjectJudge;

/**
 * 判断题基础服务。
 */
public interface SubjectJudgeService {

    /**
     * 新增判断题答案。
     */
    Boolean save(SubjectJudge subjectJudge);

    /**
     * 根据题目 ID 查询判断题答案。
     */
    SubjectJudge queryBySubjectId(Long subjectId);
}
