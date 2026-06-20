package com.ly.subject.domain.entity;

import lombok.Data;

/**
 * 题目标签业务对象。
 */
@Data
public class SubjectLabelBo {

    /**
     * 标签 ID。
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
     * 删除状态：0 未删除，1 已删除。
     */
    private Integer isDeleted;

    /**
     * 分类id
     */
    private Long categoryId;
}