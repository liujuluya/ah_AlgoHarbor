package com.ly.subject.infra.basic.service.impl;

import com.alibaba.fastjson.JSON;
import com.ly.subject.infra.basic.entity.SubjectMultiple;
import com.ly.subject.infra.basic.mapper.SubjectMultipleMapper;
import com.ly.subject.infra.basic.service.SubjectMultipleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 多选题选项基础服务实现。
 */
@Service
@Slf4j
public class SubjectMultipleServiceImpl implements SubjectMultipleService {

    private final SubjectMultipleMapper subjectMultipleMapper;

    public SubjectMultipleServiceImpl(SubjectMultipleMapper subjectMultipleMapper) {
        this.subjectMultipleMapper = subjectMultipleMapper;
    }

    @Override
    public Boolean batchSave(List<SubjectMultiple> multipleList) {
        if (log.isInfoEnabled()) {
            log.info("SubjectMultipleService.batchSave.multipleList:{}", JSON.toJSONString(multipleList));
        }
        return subjectMultipleMapper.batchInsert(multipleList) > 0;
    }

    @Override
    public List<SubjectMultiple> queryBySubjectId(Long subjectId) {
        return subjectMultipleMapper.queryBySubjectId(subjectId);
    }
}
