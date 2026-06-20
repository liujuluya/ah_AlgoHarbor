package com.ly.subject.domain.convert;

import com.ly.subject.domain.entity.SubjectLabelBo;
import com.ly.subject.infra.basic.entity.SubjectLabel;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 题目标签领域对象转换器。
 */
@Mapper
public interface SubjectLabelConverter {

    /**
     * MapStruct 生成的转换器实例。
     */
    SubjectLabelConverter INSTANCE = Mappers.getMapper(SubjectLabelConverter.class);

    /**
     * 将领域层 BO 转换为基础设施层实体。
     */
    SubjectLabel convertBoToLabel(SubjectLabelBo subjectLabelBo);

    /**
     * 将基础设施层实体转换为领域层 BO。
     */
    SubjectLabelBo convertLabelToBo(SubjectLabel subjectLabel);

    /**
     * 将基础设施层实体列表转换为领域层 BO 列表。
     */
    List<SubjectLabelBo> convertLabelToBoList(List<SubjectLabel> subjectLabelList);
}
