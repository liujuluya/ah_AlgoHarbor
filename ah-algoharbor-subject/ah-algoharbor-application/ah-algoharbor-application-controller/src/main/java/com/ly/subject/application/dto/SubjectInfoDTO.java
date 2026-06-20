package com.ly.subject.application.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.ly.subject.common.entity.PageInfo;
import lombok.Data;

import java.util.List;

/**
 * 题目信息接口传输对象，用于新增题目和查询题目列表。
 */
@Data
public class SubjectInfoDTO extends PageInfo {

    /**
     * 题目 ID。
     */
    @JsonAlias({"subjectId", "subjeckId"})
    private Long id;

    /**
     * 题目名称。
     */
    @JsonAlias("subjeckName")
    private String subjectName;

    /**
     * 题目难度：1 简单，2 中等，3 困难。
     */
    private Integer subjectDifficult;

    /**
     * 查询题目列表时使用的难度字段，兼容接口文档中的 difficulty。
     */
    private Integer difficulty;

    /**
     * 出题人名称。
     */
    private String settleName;

    /**
     * 题目类型：1 单选，2 多选，3 判断，4 简答。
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
     * 新增题目时绑定的分类 ID 列表。
     */
    @JsonAlias("categiryIds")
    private List<Long> categoryIds;

    /**
     * 查询题目列表时使用的单个分类 ID。
     */
    private Long categoryId;

    /**
     * 新增题目时绑定的标签 ID 列表。
     */
    private List<Long> labelIds;

    /**
     * 查询题目列表时使用的单个标签 ID。
     */
    private Long labelId;

    /**
     * 单选题、多选题选项列表。
     */
    private List<SubjectOptionDTO> optionList;

    /**
     * 简答题答案。
     */
    private String subjectAnswer;

    /**
     * 判断题答案：0 错误，1 正确。
     */
    private Integer isCorrect;

    /**
     * 删除状态：0 未删除，1 已删除。
     */
    private Integer isDeleted;

    /**
     * 查询题目列表响应中的标签名称集合。
     */
    private List<String> labelNames;
}
