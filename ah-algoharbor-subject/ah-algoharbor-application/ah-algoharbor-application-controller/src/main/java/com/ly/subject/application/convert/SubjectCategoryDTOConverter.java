package com.ly.subject.application.convert;

import com.ly.subject.application.dto.SubjectCategoryDTO;
import com.ly.subject.domain.entity.SubjectCategoryBo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 题目分类 DTO 转换器。
 *
 * <p>这个接口使用 MapStruct 生成实现类，主要负责 application 层 DTO
 * 和 domain 层 BO 之间的数据转换。</p>
 *
 * <p>DTO 面向接口请求和响应，BO 面向领域业务逻辑。通过转换器隔离两层对象，
 * 可以避免 Controller 直接依赖领域对象的细节，也方便后续接口字段和业务字段分开演进。</p>
 */
@Mapper
public interface SubjectCategoryDTOConverter {

    /**
     * MapStruct 生成的转换器实例。
     *
     * <p>编译后 MapStruct 会自动生成 SubjectCategoryDTOConverterImpl，
     * 这里通过 Mappers.getMapper 获取生成类的对象。</p>
     */
    SubjectCategoryDTOConverter INSTANCE = Mappers.getMapper(SubjectCategoryDTOConverter.class);

    /**
     * 将接口层的 SubjectCategoryDTO 转换成领域层的 SubjectCategoryBo。
     *
     * <p>常用于 Controller 接收到前端请求后，把请求参数交给 domain 层处理。</p>
     *
     * @param subjectCategoryDTO 题目分类接口传输对象
     * @return 题目分类领域业务对象
     */
    SubjectCategoryBo convertBoToCategory(SubjectCategoryDTO subjectCategoryDTO);

    /**
     * 将领域层的 SubjectCategoryBo 列表转换成接口层的 SubjectCategoryDTO 列表。
     *
     * <p>常用于 domain 层查询出业务结果后，Controller 再转换成接口响应对象返回给前端。</p>
     *
     * @param subjectCategoryDTO 题目分类领域业务对象列表
     * @return 题目分类接口传输对象列表
     */
    List<SubjectCategoryDTO> convertBoToCategoryDTOList(List<SubjectCategoryBo> subjectCategoryDTO);

}
