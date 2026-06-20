package com.ly.subject.domain.handler.subject;

import com.ly.subject.common.enums.IsDeletedFlagEnum;
import com.ly.subject.common.enums.SubjectInfoTypeEnum;
import com.ly.subject.domain.convert.RadioSubjectConverter;
import com.ly.subject.domain.entity.SubjectBo;
import com.ly.subject.domain.entity.SubjectInfoBo;
import com.ly.subject.domain.entity.SubjectOptionBo;
import com.ly.subject.infra.basic.entity.SubjectRadio;
import com.ly.subject.infra.basic.service.SubjectRadioService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;

/**
 * 单选题目的策略类
 */
@Component
public class RadioTypeHandler implements SubjectTypeHandler {

    @Resource
    private SubjectRadioService subjectRadioService;

    @Override
    public SubjectInfoTypeEnum getHandlerType() {
        return SubjectInfoTypeEnum.RADIO;
    }

    @Override
    public void add(SubjectInfoBo subjectInfoBo) {
        // 单选题目的插入
        LocalDateTime now = LocalDateTime.now();
        List<SubjectRadio> subjectRadioList = new LinkedList<SubjectRadio>();
        List<SubjectOptionBo> optionList = subjectInfoBo.getOptionList();
        for (SubjectOptionBo option : optionList) {
            SubjectRadio subjectRadio = RadioSubjectConverter.INSTANCE.converBoToEntity(option);
            subjectRadio.setSubjectId(subjectInfoBo.getId());
            subjectRadio.setIsDeleted(IsDeletedFlagEnum.UN_DELETED.getCode());
            subjectRadio.setCreatedTime(now);
            subjectRadio.setUpdatedTime(now);
            subjectRadioList.add(subjectRadio);
        }
        subjectRadioService.batchInsert(subjectRadioList);
    }

    @Override
    public SubjectBo query(Long subjectId) {
        List<SubjectRadio> subjectRadioList = subjectRadioService.queryBySubjectId(Long.valueOf(subjectId));
        List<SubjectOptionBo> optionList = new LinkedList<SubjectOptionBo>();
        for (SubjectRadio subjectRadio : subjectRadioList) {
            SubjectOptionBo optionBo = new SubjectOptionBo();
            optionBo.setOptionType(subjectRadio.getOptionType());
            optionBo.setOptionContent(subjectRadio.getOptionContent());
            optionBo.setIsCorrect(subjectRadio.getIsCorrect());
            optionList.add(optionBo);
        }
        SubjectBo subjectBo = new SubjectBo();
        subjectBo.setOptionList(optionList);
        return subjectBo;
    }
}
