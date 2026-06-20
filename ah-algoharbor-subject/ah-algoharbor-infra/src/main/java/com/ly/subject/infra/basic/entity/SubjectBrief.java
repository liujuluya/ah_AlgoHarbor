package com.ly.subject.infra.basic.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 简答题实体，对应 subject_brief 表。
 */
@Data
public class SubjectBrief {

    /**
     * 主键 ID。
     */
    private Long id;

    /**
     * 题目 ID。
     */
    private Long subjectId;

    /**
     * 简答题答案。
     */
    private String subjectAnswer;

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
