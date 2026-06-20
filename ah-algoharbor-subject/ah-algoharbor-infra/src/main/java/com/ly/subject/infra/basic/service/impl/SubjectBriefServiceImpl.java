package com.ly.subject.infra.basic.service.impl;

import com.alibaba.fastjson.JSON;
import com.ly.subject.infra.basic.entity.SubjectBrief;
import com.ly.subject.infra.basic.mapper.SubjectBriefMapper;
import com.ly.subject.infra.basic.service.SubjectBriefService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 简答题基础服务实现。
 */
@Service
@Slf4j
public class SubjectBriefServiceImpl implements SubjectBriefService {

    private final SubjectBriefMapper subjectBriefMapper;

    public SubjectBriefServiceImpl(SubjectBriefMapper subjectBriefMapper) {
        this.subjectBriefMapper = subjectBriefMapper;
    }

    @Override
    public Boolean save(SubjectBrief subjectBrief) {
        if (log.isInfoEnabled()) {
            log.info("SubjectBriefService.save.brief:{}", JSON.toJSONString(subjectBrief));
        }
        return subjectBriefMapper.insert(subjectBrief) > 0;
    }

    @Override
    public SubjectBrief queryBySubjectId(Long subjectId) {
        return subjectBriefMapper.queryBySubjectId(subjectId);
    }
}
