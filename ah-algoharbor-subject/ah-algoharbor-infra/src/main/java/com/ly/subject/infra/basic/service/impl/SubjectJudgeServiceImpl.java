package com.ly.subject.infra.basic.service.impl;

import com.alibaba.fastjson.JSON;
import com.ly.subject.infra.basic.entity.SubjectJudge;
import com.ly.subject.infra.basic.mapper.SubjectJudgeMapper;
import com.ly.subject.infra.basic.service.SubjectJudgeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 判断题基础服务实现。
 */
@Service
@Slf4j
public class SubjectJudgeServiceImpl implements SubjectJudgeService {

    private final SubjectJudgeMapper subjectJudgeMapper;

    public SubjectJudgeServiceImpl(SubjectJudgeMapper subjectJudgeMapper) {
        this.subjectJudgeMapper = subjectJudgeMapper;
    }

    @Override
    public Boolean save(SubjectJudge subjectJudge) {
        if (log.isInfoEnabled()) {
            log.info("SubjectJudgeService.save.judge:{}", JSON.toJSONString(subjectJudge));
        }
        return subjectJudgeMapper.insert(subjectJudge) > 0;
    }

    @Override
    public SubjectJudge queryBySubjectId(Long subjectId) {
        return subjectJudgeMapper.queryBySubjectId(subjectId);
    }
}
