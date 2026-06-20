package com.ly.subject.infra.basic.service;

import com.ly.subject.infra.basic.entity.SubjectRadio;

import java.util.List;

/**
 * 单选题选项基础服务。
 */
public interface SubjectRadioService {

    /**
     * 批量插入
     * @param subjectRadioList 单选题选项列表
     */
    void batchInsert(List<SubjectRadio> subjectRadioList);

    /**
     * 根据题目 ID 查询单选题选项。
     */
    List<SubjectRadio> queryBySubjectId(Long subjectId);
}
