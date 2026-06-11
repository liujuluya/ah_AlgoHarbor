package com.ly.subject.application.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;

import java.io.Serializable;

/**
 * 题目分类实体，对应数据库表 subject_category。
 */
@Data
public class SubjectCategoryDTO implements Serializable {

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

    private Integer isDeleted;
}

