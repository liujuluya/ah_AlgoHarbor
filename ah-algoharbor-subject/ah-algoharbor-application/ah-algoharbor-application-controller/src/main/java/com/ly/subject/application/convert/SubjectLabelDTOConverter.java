package com.ly.subject.application.convert;

import com.ly.subject.application.dto.SubjectLabelDTO;
import com.ly.subject.domain.entity.SubjectLabelBo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 题目标签 DTO 转换器。
 *
 * <p>负责 application 层 DTO 和 domain 层 BO 之间的数据转换。</p>
 */
@Mapper
public interface SubjectLabelDTOConverter {

    /**
     * MapStruct 生成的转换器实例。
     */
    SubjectLabelDTOConverter INSTANCE = Mappers.getMapper(SubjectLabelDTOConverter.class);

    /**
     * 将接口层 DTO 转换为领域层 BO。
     */
    SubjectLabelBo convertDtoToBo(SubjectLabelDTO subjectLabelDTO);



    /**
     * 将领域层 BO 列表转换为接口层 DTO 列表。
     */
    List<SubjectLabelDTO> convertBoToDtoList(List<SubjectLabelBo> boList);
}
