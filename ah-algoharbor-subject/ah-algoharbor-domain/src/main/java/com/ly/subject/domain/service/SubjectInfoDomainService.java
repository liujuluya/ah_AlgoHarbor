package com.ly.subject.domain.service;

import com.ly.subject.common.entity.PageResult;
import com.ly.subject.domain.entity.SubjectInfoBo;

public interface SubjectInfoDomainService {
    /**
     * 新增题目
     * @param subjectInfoBo
     */
    void add(SubjectInfoBo subjectInfoBo);

    /**
     * 查询题目列表
     * @param subjectInfoBo
     * @return
     */
    PageResult<SubjectInfoBo> querySubjectList(SubjectInfoBo subjectInfoBo);

    /**
     * 查询题目详情
     * @param subjectInfoBo
     * @return
     */
    SubjectInfoBo querySubjectInfo(SubjectInfoBo subjectInfoBo);
}