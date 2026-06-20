package com.ly.subject.infra.basic.mapper;

import com.ly.subject.infra.basic.entity.SubjectInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SubjectInfoMapper {

    int insert(SubjectInfo subjectInfo);

    List<SubjectInfo> querySubjectList(@Param("subjectInfo") SubjectInfo subjectInfo,
                                       @Param("categoryId") Long categoryId,
                                       @Param("labelId") Long labelId,
                                       @Param("start") int start,
                                       @Param("pageSize") Integer pageSize);

    int countByCondition(@Param("subjectInfo") SubjectInfo subjectInfo,
                         @Param("categoryId") Long categoryId,
                         @Param("labelId") Long labelId);

    SubjectInfo querySubjectInfo(@Param("id") Long id);
}
