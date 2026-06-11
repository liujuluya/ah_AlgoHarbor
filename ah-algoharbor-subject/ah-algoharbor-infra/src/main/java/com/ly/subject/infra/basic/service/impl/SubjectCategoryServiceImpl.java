package com.ly.subject.infra.basic.service.impl;

import com.alibaba.fastjson.JSON;
import com.ly.subject.infra.basic.entity.SubjectCategory;
import com.ly.subject.infra.basic.mapper.SubjectCategoryMapper;
import com.ly.subject.infra.basic.service.SubjectCategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 题目分类基础服务实现。
 */
@Service
@Slf4j
public class SubjectCategoryServiceImpl implements SubjectCategoryService {

    private final SubjectCategoryMapper subjectCategoryMapper;

    public SubjectCategoryServiceImpl(SubjectCategoryMapper subjectCategoryMapper) {
        this.subjectCategoryMapper = subjectCategoryMapper;
    }

    /**
     * 查询分类(查询大类下的分类)
     * @param subjectCategory
     * @return
     */
    @Override
    public List<SubjectCategory> queryCategory(SubjectCategory subjectCategory) {
        return subjectCategoryMapper.queryCategory(subjectCategory);
    }

    /**
     * 新增分类
     * @param subjectCategory
     * @return
     */
    @Override
    public boolean save(SubjectCategory subjectCategory) {
        if (log.isInfoEnabled()) {
            log.info("SubjectCategoryController.add.subjectCategory:{}", JSON.toJSONString(subjectCategory));
        }
        return subjectCategoryMapper.insert(subjectCategory) > 0;
    }

    /**
     * 更新分类
     * @param subjectCategory
     * @return
     */
    @Override
    public int update(SubjectCategory subjectCategory) {
        return subjectCategoryMapper.update(subjectCategory);
    }


}