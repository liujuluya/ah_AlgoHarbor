package com.ly.subject.domain.convert;

import com.ly.subject.domain.entity.SubjectBo;
import com.ly.subject.domain.entity.SubjectInfoBo;
import com.ly.subject.infra.basic.entity.SubjectInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 题目信息领域对象转换器。
 */
@Mapper
public interface SubjectInfoConverter {

    /**
     * MapStruct 生成的转换器实例。
     */
    SubjectInfoConverter INSTANCE = Mappers.getMapper(SubjectInfoConverter.class);

    /**
     * 将领域层 BO 转换为题目主表实体。
     */
    SubjectInfo convertBoToInfo(SubjectInfoBo subjectInfoBo);

    SubjectInfoBo convertSubjectBoToInfoBo(SubjectBo subjectBo);

    SubjectInfoBo convertSubjectBoandSubjectInfoBo(SubjectBo subjectBo, SubjectInfo subjectInfo);

    List<SubjectInfoBo> convertListToBo(List<SubjectInfo> subjectInfoList);
}
