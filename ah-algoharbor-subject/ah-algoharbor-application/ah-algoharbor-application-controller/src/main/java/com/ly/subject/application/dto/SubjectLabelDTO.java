package com.ly.subject.application.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;

/**
 * 题目标签接口传输对象。
 */
@Data
public class SubjectLabelDTO {

    /**
     * 标签 ID。
     */
    @JsonAlias("labelId")
    private Long id;

    /**
     * 分类id
     */
    private Long categoryId;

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
}