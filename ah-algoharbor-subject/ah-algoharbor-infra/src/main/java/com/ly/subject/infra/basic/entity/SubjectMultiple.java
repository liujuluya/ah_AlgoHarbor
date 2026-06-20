package com.ly.subject.infra.basic.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 多选题选项实体，对应 subject_multiple 表。
 */
@Data
public class SubjectMultiple {

    /**
     * 主键 ID。
     */
    private Long id;

    /**
     * 题目 ID。
     */
    private Long subjectId;

    /**
     * 选项类型。
     */
    private Integer optionType;

    /**
     * 选项内容。
     */
    private String optionContent;

    /**
     * 是否正确。
     */
    private Integer isCorrect;

    /**
     * 创建人。
     */
    private String createdBy;

    /**
     * 创建时间。
     */
    private LocalDateTime createdTime;

    /**
     * 更新人。
     */
    private String updatedBy;

    /**
     * 更新时间。
     */
    private LocalDateTime updatedTime;

    /**
     * 删除状态  0未删除  1已删除
     */
    private Integer isDeleted;
}
