package com.ly.subject.infra.basic.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 题目、分类、标签关联实体，对应 subject_mapping 表。
 */
@Data
public class SubjectMapping {

    /**
     * 主键 ID。
     */
    private Long id;

    /**
     * 题目 ID。
     */
    private Long subjectId;

    /**
     * 分类 ID。
     */
    private Long categoryId;

    /**
     * 标签 ID。
     */
    private Long labelId;

    /**
     * 创建人 ID。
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
     * 删除状态：0 未删除，1 已删除。
     */
    private Integer isDeleted;
}