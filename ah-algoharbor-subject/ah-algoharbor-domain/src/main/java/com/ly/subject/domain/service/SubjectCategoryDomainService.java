package com.ly.subject.domain.service;

import com.ly.subject.domain.entity.SubjectCategoryBo;

import java.util.List;

public interface SubjectCategoryDomainService {

    /**
     * 新增题目分类。
     */
    void add(SubjectCategoryBo subjectCategoryBo);

    /**
     * 查询题目分类(查询大类下的分类)。
     */
    List<SubjectCategoryBo> queryCategory(SubjectCategoryBo subjectCategoryBo);

    /**
     * 更新分类
     * @param subjectCategoryBo
     * @return
     */
    Boolean update(SubjectCategoryBo subjectCategoryBo);

    /**
     * 删除分类
     * @param subjectCategoryBo
     * @return
     */
    Boolean delete(SubjectCategoryBo subjectCategoryBo);
}
