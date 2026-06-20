package com.ly.subject.infra.basic.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 题目信息实体，对应 subject_info 表。
 */
@Data
public class SubjectInfo {

    /**
     * 主键 ID。
     */
    private Long id;

    /**
     * 题目名称。
     */
    private String subjectName;

    /**
     * 题目难度。
     */
    private Integer subjectDifficult;

    /**
     * 出题人名称。
     */
    private String settleName;

    /**
     * 题目类型。
     */
    private Integer subjectType;

    /**
     * 题目分值。
     */
    private Integer subjectScore;

    /**
     * 题目解析。
     */
    private String subjectParse;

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
