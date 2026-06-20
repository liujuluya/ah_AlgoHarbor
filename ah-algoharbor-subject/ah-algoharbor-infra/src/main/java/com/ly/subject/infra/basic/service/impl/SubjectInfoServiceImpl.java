package com.ly.subject.infra.basic.service.impl;

import com.alibaba.fastjson.JSON;
import com.ly.subject.infra.basic.entity.SubjectInfo;
import com.ly.subject.infra.basic.mapper.SubjectInfoMapper;
import com.ly.subject.infra.basic.service.SubjectInfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class SubjectInfoServiceImpl implements SubjectInfoService {

    private final SubjectInfoMapper subjectInfoMapper;

    public SubjectInfoServiceImpl(SubjectInfoMapper subjectInfoMapper) {
        this.subjectInfoMapper = subjectInfoMapper;
    }

    @Override
    public Boolean save(SubjectInfo subjectInfo) {
        if (log.isInfoEnabled()) {
            log.info("SubjectInfoService.save.info:{}", JSON.toJSONString(subjectInfo));
        }
        return subjectInfoMapper.insert(subjectInfo) > 0;
    }

    @Override
    public void insert(SubjectInfo subjectInfo) {
        if (log.isInfoEnabled()) {
            log.info("SubjectInfoService.insert.info:{}", JSON.toJSONString(subjectInfo));
        }
        subjectInfoMapper.insert(subjectInfo);
    }

    @Override
    public List<SubjectInfo> querySubjectList(SubjectInfo subjectInfo, Long categoryId, Long labelId, int start, Integer pageSize) {
        return subjectInfoMapper.querySubjectList(subjectInfo, categoryId, labelId, start, pageSize);
    }

    @Override
    public int countByCondition(SubjectInfo subjectInfo, Long categoryId, Long labelId) {
        return this.subjectInfoMapper.countByCondition(subjectInfo, categoryId, labelId);
    }

    @Override
    public SubjectInfo querySubjectInfo(Long id) {
        return subjectInfoMapper.querySubjectInfo(id);
    }
}
