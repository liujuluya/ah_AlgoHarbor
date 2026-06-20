package com.ly.subject.domain.handler.subject;

import com.ly.subject.common.enums.SubjectInfoTypeEnum;
import com.ly.subject.domain.entity.SubjectBo;
import com.ly.subject.domain.entity.SubjectInfoBo;
import com.ly.subject.domain.entity.SubjectOptionBo;
import com.ly.subject.infra.basic.entity.SubjectMultiple;
import com.ly.subject.infra.basic.service.SubjectMultipleService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;

/**
 * 多选题目的策略类
 */
@Component
public class MultipleTypeHandler implements SubjectTypeHandler {

    @Resource
    private SubjectMultipleService subjectMultipleService;

    @Override
    public SubjectInfoTypeEnum getHandlerType() {
        return SubjectInfoTypeEnum.MULTIPLE;
    }

    @Override
    public void add(SubjectInfoBo subjectInfoBo) {
        // 多选题目的插入
        LocalDateTime now = LocalDateTime.now();
        List<SubjectMultiple> subjectMultipleList = new LinkedList<SubjectMultiple>();
        List<SubjectOptionBo> optionList = subjectInfoBo.getOptionList();
        for (SubjectOptionBo option : optionList) {
            SubjectMultiple subjectMultiple = new SubjectMultiple();
            subjectMultiple.setSubjectId(subjectInfoBo.getId());
            subjectMultiple.setOptionType(option.getOptionType());
            subjectMultiple.setOptionContent(option.getOptionContent());
            subjectMultiple.setIsCorrect(option.getIsCorrect());
            subjectMultiple.setCreatedTime(now);
            subjectMultiple.setUpdatedTime(now);
            subjectMultipleList.add(subjectMultiple);
        }
        subjectMultipleService.batchSave(subjectMultipleList);
    }

    @Override
    public SubjectBo query(Long subjectId) {
        List<SubjectMultiple> subjectMultipleList = subjectMultipleService.queryBySubjectId(Long.valueOf(subjectId));
        List<SubjectOptionBo> optionList = new LinkedList<SubjectOptionBo>();
        for (SubjectMultiple subjectMultiple : subjectMultipleList) {
            SubjectOptionBo optionBo = new SubjectOptionBo();
            optionBo.setOptionType(subjectMultiple.getOptionType());
            optionBo.setOptionContent(subjectMultiple.getOptionContent());
            optionBo.setIsCorrect(subjectMultiple.getIsCorrect());
            optionList.add(optionBo);
        }
        SubjectBo subjectBo = new SubjectBo();
        subjectBo.setOptionList(optionList);
        return subjectBo;
    }
}
