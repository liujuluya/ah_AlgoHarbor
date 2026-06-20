package com.ly.subject.infra.basic.service.impl;

import com.alibaba.fastjson.JSON;
import com.ly.subject.infra.basic.entity.SubjectMapping;
import com.ly.subject.infra.basic.mapper.SubjectMappingMapper;
import com.ly.subject.infra.basic.service.SubjectMappingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 题目、分类、标签关系基础服务实现。
 */
@Service
@Slf4j
public class SubjectMappingServiceImpl implements SubjectMappingService {

    private final SubjectMappingMapper subjectMappingMapper;

    public SubjectMappingServiceImpl(SubjectMappingMapper subjectMappingMapper) {
        this.subjectMappingMapper = subjectMappingMapper;
    }



    @Override
    public void batchInsert(List<SubjectMapping> mappingList) {
        this.subjectMappingMapper.insertBatch(mappingList);
    }
}
