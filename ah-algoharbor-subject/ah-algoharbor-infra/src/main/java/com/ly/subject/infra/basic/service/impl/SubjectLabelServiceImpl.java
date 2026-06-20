package com.ly.subject.infra.basic.service.impl;

import com.alibaba.fastjson.JSON;
import com.ly.subject.infra.basic.entity.SubjectLabel;
import com.ly.subject.infra.basic.entity.SubjectMapping;
import com.ly.subject.infra.basic.mapper.SubjectLabelMapper;
import com.ly.subject.infra.basic.service.SubjectLabelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * 题目标签基础服务实现。
 */
@Service
@Slf4j
public class SubjectLabelServiceImpl implements SubjectLabelService {

    private final SubjectLabelMapper subjectLabelMapper;

    public SubjectLabelServiceImpl(SubjectLabelMapper subjectLabelMapper) {
        this.subjectLabelMapper = subjectLabelMapper;
    }

    @Override
    public boolean save(SubjectLabel subjectLabel) {
        if (log.isInfoEnabled()) {
            log.info("SubjectLabelService.save.label:{}", JSON.toJSONString(subjectLabel));
        }
        return subjectLabelMapper.insert(subjectLabel) > 0;
    }

    @Override
    public int update(SubjectLabel subjectLabel) {
        if (log.isInfoEnabled()) {
            log.info("SubjectLabelService.update.label:{}", JSON.toJSONString(subjectLabel));
        }
        return subjectLabelMapper.update(subjectLabel);
    }

    @Override
    public List<SubjectMapping> queryLabelByCategoryId(SubjectMapping subjectMapping) {
        return subjectLabelMapper.queryLabelByCategoryId(subjectMapping);
    }


    @Override
    public List<SubjectLabel> batchQueryById(List<Long> labelIdList) {
        return subjectLabelMapper.batchQueryById(labelIdList);
    }
}