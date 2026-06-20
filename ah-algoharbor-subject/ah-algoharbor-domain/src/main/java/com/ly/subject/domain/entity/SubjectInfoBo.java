package com.ly.subject.domain.entity;

import com.ly.subject.infra.basic.entity.SubjectInfo;
import lombok.Data;

import java.util.List;

/**
 * 题目信息业务对象。
 */
@Data
public class SubjectInfoBo extends SubjectInfo {

    /**
     * 题目 ID。
     */
    private Long id;

    /**
     * 题目名称。
     */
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
    private List<SubjectOptionBo> optionList;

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

    /**
     * 当前页码。
     */
    private Integer pageNo;

    /**
     * 每页数量。
     */
    private Integer pageSize;

    /**
     * MySQL 分页起始位置。
     */
    private Integer offset;
}
