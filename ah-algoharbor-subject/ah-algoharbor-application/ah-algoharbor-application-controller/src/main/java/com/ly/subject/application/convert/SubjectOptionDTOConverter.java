package com.ly.subject.application.convert;

import com.ly.subject.application.dto.SubjectInfoDTO;
import com.ly.subject.application.dto.SubjectOptionDTO;
import com.ly.subject.domain.entity.SubjectInfoBo;
import com.ly.subject.domain.entity.SubjectOptionBo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 题目信息 DTO 转换器。
 */
@Mapper
public interface SubjectOptionDTOConverter {

    /**
     * MapStruct 生成的转换器实例。
     */
    SubjectOptionDTOConverter INSTANCE = Mappers.getMapper(SubjectOptionDTOConverter.class);

    /**
     * 将接口层 DTO 转换为领域层 BO。
     */
    List<SubjectOptionBo> convertOptionDTOToBo(List<SubjectOptionDTO> dtoList);
}
