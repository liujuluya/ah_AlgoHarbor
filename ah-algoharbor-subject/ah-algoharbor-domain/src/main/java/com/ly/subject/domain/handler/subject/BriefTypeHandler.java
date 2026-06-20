package com.ly.subject.domain.handler.subject;

import com.ly.subject.common.enums.SubjectInfoTypeEnum;
import com.ly.subject.domain.entity.SubjectBo;
import com.ly.subject.domain.entity.SubjectInfoBo;
import com.ly.subject.infra.basic.entity.SubjectBrief;
import com.ly.subject.infra.basic.service.SubjectBriefService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * 简答题目的策略类
 */
@Component
public class BriefTypeHandler implements SubjectTypeHandler {

    @Resource
    private SubjectBriefService subjectBriefService;

    @Override
    public SubjectInfoTypeEnum getHandlerType() {
        return SubjectInfoTypeEnum.BRIFE;
    }

    @Override
    public void add(SubjectInfoBo subjectInfoBo) {
        // 简答题目的插入
        LocalDateTime now = LocalDateTime.now();
        SubjectBrief subjectBrief = new SubjectBrief();
        subjectBrief.setSubjectId(subjectInfoBo.getId());
        subjectBrief.setSubjectAnswer(subjectInfoBo.getSubjectAnswer());
        subjectBrief.setCreatedTime(now);
        subjectBrief.setUpdatedTime(now);
        subjectBriefService.save(subjectBrief);
    }

    @Override
    public SubjectBo query(Long subjectId) {
        SubjectBrief subjectBrief = subjectBriefService.queryBySubjectId(Long.valueOf(subjectId));
        SubjectBo subjectBo = new SubjectBo();
        if (subjectBrief != null) {
            subjectBo.setSubjectAnswer(subjectBrief.getSubjectAnswer());
        }
        return subjectBo;
    }
}
