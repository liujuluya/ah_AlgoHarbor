package com.ly.subject.infra.basic.service;

import com.ly.subject.infra.basic.entity.SubjectInfo;

import java.util.List;

public interface SubjectInfoService {

    Boolean save(SubjectInfo subjectInfo);

    void insert(SubjectInfo subjectInfo);

    List<SubjectInfo> querySubjectList(SubjectInfo subjectInfo, Long categoryId, Long labelId, int start, Integer pageSize);

    int countByCondition(SubjectInfo subjectInfo, Long categoryId, Long labelId);

    SubjectInfo querySubjectInfo(Long id);
}
