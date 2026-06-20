package com.ly.subject.domain.entity;

import com.ly.subject.common.entity.PageInfo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class SubjectBo extends PageInfo implements Serializable {
    /**
     * 题目答案
     */
    private String subjectAnswer;

    private Integer isCorrect;

    private List<SubjectOptionBo> optionList;
}
