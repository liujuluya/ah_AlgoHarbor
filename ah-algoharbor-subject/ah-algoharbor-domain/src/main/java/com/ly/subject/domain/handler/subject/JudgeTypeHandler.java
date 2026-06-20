package com.ly.subject.domain.handler.subject;

import com.ly.subject.common.enums.SubjectInfoTypeEnum;
import com.ly.subject.domain.entity.SubjectBo;
import com.ly.subject.domain.entity.SubjectInfoBo;
import com.ly.subject.infra.basic.entity.SubjectJudge;
import com.ly.subject.infra.basic.service.SubjectJudgeService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * 判断题目的策略类
 */
@Component
public class JudgeTypeHandler implements SubjectTypeHandler {

    @Resource
    private SubjectJudgeService subjectJudgeService;

    @Override
    public SubjectInfoTypeEnum getHandlerType() {
        return SubjectInfoTypeEnum.JUDGE;
    }

    @Override
    public void add(SubjectInfoBo subjectInfoBo) {
        // 判断题目的插入
        LocalDateTime now = LocalDateTime.now();
        SubjectJudge subjectJudge = new SubjectJudge();
        subjectJudge.setSubjectId(subjectInfoBo.getId());
        subjectJudge.setIsCorrect(subjectInfoBo.getIsCorrect());
        subjectJudge.setCreatedTime(now);
        subjectJudge.setUpdatedTime(now);
        subjectJudgeService.save(subjectJudge);
    }

    @Override
    public SubjectBo query(Long subjectId) {
        SubjectJudge subjectJudge = subjectJudgeService.queryBySubjectId(Long.valueOf(subjectId));
        SubjectBo subjectBo = new SubjectBo();
        if (subjectJudge != null) {
            subjectBo.setIsCorrect(subjectJudge.getIsCorrect());
        }
        return subjectBo;
    }
}
