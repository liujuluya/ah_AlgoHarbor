package com.ly.subject.infra.basic.mapper;

import com.ly.subject.infra.basic.entity.SubjectCategory;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 题目分类 Mapper，SQL 维护在 SubjectCategoryMapper.xml 中。
 */
@Mapper
public interface SubjectCategoryMapper {

    /**
     * 根据条件查询题目分类。
     */
    List<SubjectCategory> queryCategory(SubjectCategory subjectCategory);

    /**
     * 新增题目分类。
     */
    int insert(SubjectCategory subjectCategory);

    /**
     * 更新分类
     * @param subjectCategory
     * @return
     */
    int update(SubjectCategory subjectCategory);


}