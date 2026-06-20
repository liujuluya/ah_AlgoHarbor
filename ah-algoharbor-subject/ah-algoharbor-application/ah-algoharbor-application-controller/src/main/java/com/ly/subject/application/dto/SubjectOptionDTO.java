package com.ly.subject.application.dto;

import lombok.Data;

/**
 * 题目选项接口传输对象。
 */
@Data
public class SubjectOptionDTO {

    /**
     * 选项类型：1 A，2 B，3 C，4 D，5 E，6 F。
     */
    private Integer optionType;

    /**
     * 选项内容。
     */
    private String optionContent;

    /**
     * 是否正确：0 否，1 是。
     */
    private Integer isCorrect;
}
