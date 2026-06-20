package com.ly.subject.application.convert;

import com.ly.subject.application.dto.SubjectInfoDTO;
import com.ly.subject.domain.entity.SubjectInfoBo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * 题目信息 DTO 转换器。
 */
@Mapper
public interface SubjectInfoDTOConverter {

    /**
     * MapStruct 生成的转换器实例。
     */
    SubjectInfoDTOConverter INSTANCE = Mappers.getMapper(SubjectInfoDTOConverter.class);

    /**
     * 将接口层 DTO 转换为领域层 BO。
     */
    SubjectInfoBo convertDtoToBo(SubjectInfoDTO subjectInfoDTO);

    SubjectInfoDTO convertBoToDto(SubjectInfoBo subjectInfoBo);
}
