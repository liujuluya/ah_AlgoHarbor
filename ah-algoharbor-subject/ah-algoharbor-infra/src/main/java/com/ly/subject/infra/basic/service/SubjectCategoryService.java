package com.ly.subject.infra.basic.service;

import com.ly.subject.infra.basic.entity.SubjectCategory;

import java.util.List;

/**
 * 题目分类基础服务。
 */
public interface SubjectCategoryService {

    /**
     * 查询分类(查询大类下的分类)。
     */
    List<SubjectCategory> queryCategory(SubjectCategory subjectCategory);

    /**
     * 新增题目分类。
     */
    boolean save(SubjectCategory subjectCategory);

    /**
     * 修改分类
     * @param subjectCategory
     * @return
     */
    int update(SubjectCategory subjectCategory);


}