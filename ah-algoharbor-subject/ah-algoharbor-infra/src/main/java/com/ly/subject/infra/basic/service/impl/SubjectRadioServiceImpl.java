package com.ly.subject.infra.basic.service.impl;

import com.ly.subject.infra.basic.entity.SubjectRadio;
import com.ly.subject.infra.basic.mapper.SubjectRadioMapper;
import com.ly.subject.infra.basic.service.SubjectRadioService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 单选题选项基础服务实现。
 */
@Service
@Slf4j
public class SubjectRadioServiceImpl implements SubjectRadioService {

    private final SubjectRadioMapper subjectRadioMapper;

    public SubjectRadioServiceImpl(SubjectRadioMapper subjectRadioMapper) {
        this.subjectRadioMapper = subjectRadioMapper;
    }

    @Override
    public void batchInsert(List<SubjectRadio> subjectRadioList) {
        this.subjectRadioMapper.batchInsert(subjectRadioList);
    }

    @Override
    public List<SubjectRadio> queryBySubjectId(Long subjectId) {
        return subjectRadioMapper.queryBySubjectId(subjectId);
    }
}
