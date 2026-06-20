package com.ly.subject.infra.basic.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 题目标签实体，对应 subject_label 表。
 */
@Data
public class SubjectLabel {

    /**
     * 标签ID。
     */
    private Long id;

    /**
     * 标签名称。
     */
    private String labelName;
    /**
     * 排序号。
     */
    private Integer sortNum;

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
     * 删除状态：0 未删除，1 已删除。
     */
    private Integer isDeleted;
}
