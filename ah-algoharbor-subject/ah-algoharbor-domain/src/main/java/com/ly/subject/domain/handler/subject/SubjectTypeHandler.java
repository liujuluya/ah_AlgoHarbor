package com.ly.subject.domain.handler.subject;

import com.ly.subject.common.enums.SubjectInfoTypeEnum;
import com.ly.subject.domain.entity.SubjectBo;
import com.ly.subject.domain.entity.SubjectInfoBo;

public interface SubjectTypeHandler {
    /**
     * 枚举身份的识别
     * @return
     */
    SubjectInfoTypeEnum getHandlerType();

    /**
     * 实际的题目的插入
     * @param subjectInfoBo
     */
    void add(SubjectInfoBo subjectInfoBo);

    SubjectBo query(Long subjectId);
}
