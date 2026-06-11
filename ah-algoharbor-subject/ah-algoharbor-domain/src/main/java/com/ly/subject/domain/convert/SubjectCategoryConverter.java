package com.ly.subject.domain.convert;

import com.ly.subject.domain.entity.SubjectCategoryBo;
import com.ly.subject.infra.basic.entity.SubjectCategory;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SubjectCategoryConverter {


    SubjectCategoryConverter INSTANCE = Mappers.getMapper(SubjectCategoryConverter.class);

    SubjectCategory convertBoToCategory(SubjectCategoryBo subjectCategoryBo);


    List<SubjectCategoryBo> convertCategoryToBoList(List<SubjectCategory> subjectCategoryList);

}
