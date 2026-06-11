package com.ly.subject.infra.basic.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 题目分类实体，对应数据库表 subject_category。
 */
@Data
public class SubjectCategory {

    /**
     * 分类ID。
     */
    private Long id;

    /**
     * 分类名称。
     */
    private String categoryName;

    /**
     * 分类类型。
     */
    private Integer categoryType;

    /**
     * 分类图标链接。
     */
    private String imageUrl;

    /**
     * 父分类ID，0表示一级分类。
     */
    private Long parentId;

    /**
     * 创建人ID。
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
