package com.ly.subject.infra.basic.service;

import com.ly.subject.infra.basic.entity.SubjectMapping;

import java.util.List;

/**
 * 题目、分类、标签关系基础服务。
 */
public interface SubjectMappingService {

    /**
     * 批量插入
     * @param mappingList
     */

    void batchInsert(List<SubjectMapping> mappingList);
}
