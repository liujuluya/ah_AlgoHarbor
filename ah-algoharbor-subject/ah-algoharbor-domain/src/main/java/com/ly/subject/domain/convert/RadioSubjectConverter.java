package com.ly.subject.domain.convert;

import com.ly.subject.domain.entity.SubjectCategoryBo;
import com.ly.subject.domain.entity.SubjectInfoBo;
import com.ly.subject.domain.entity.SubjectOptionBo;
import com.ly.subject.infra.basic.entity.SubjectCategory;
import com.ly.subject.infra.basic.entity.SubjectInfo;
import com.ly.subject.infra.basic.entity.SubjectRadio;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface RadioSubjectConverter {


    RadioSubjectConverter INSTANCE = Mappers.getMapper(RadioSubjectConverter.class);

    SubjectRadio converBoToEntity(SubjectOptionBo subjectOptionBo);

}
