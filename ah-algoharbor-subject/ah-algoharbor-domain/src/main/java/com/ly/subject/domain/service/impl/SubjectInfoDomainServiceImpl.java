package com.ly.subject.domain.service.impl;

import com.alibaba.fastjson.JSON;
import com.ly.subject.common.entity.PageResult;
import com.ly.subject.common.enums.IsDeletedFlagEnum;
import com.ly.subject.domain.convert.SubjectInfoConverter;
import com.ly.subject.domain.entity.SubjectBo;
import com.ly.subject.domain.entity.SubjectInfoBo;
import com.ly.subject.domain.entity.SubjectLabelBo;
import com.ly.subject.domain.handler.subject.SubjectTypeHandler;
import com.ly.subject.domain.handler.subject.SubjectTypeHandlerFactory;
import com.ly.subject.domain.service.SubjectInfoDomainService;
import com.ly.subject.infra.basic.entity.SubjectInfo;
import com.ly.subject.infra.basic.entity.SubjectMapping;
import com.ly.subject.infra.basic.service.SubjectInfoService;
import com.ly.subject.infra.basic.service.SubjectMappingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import static javafx.scene.input.KeyCode.L;

@Service
@Slf4j
public class SubjectInfoDomainServiceImpl implements SubjectInfoDomainService {

    @Resource
    private SubjectTypeHandlerFactory subjectTypeHandlerFactory;

    @Resource
    private SubjectInfoService subjectInfoService;

    @Resource
    private SubjectMappingService subjectMappingService;

    /**
     * 新增题目
     * @param subjectInfoBo
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(SubjectInfoBo subjectInfoBo) {
        if (log.isDebugEnabled()) {
            log.debug("SubjectInfoDomainServiceImpl.add.bo:{}", JSON.toJSONString(subjectInfoBo));
        }
        LocalDateTime now = LocalDateTime.now();
        SubjectInfo subjectInfo = SubjectInfoConverter.INSTANCE.convertBoToInfo(subjectInfoBo);
        subjectInfo.setCreatedTime(now);
        subjectInfo.setUpdatedTime(now);
        subjectInfoService.insert(subjectInfo);
        subjectInfoBo.setId(subjectInfo.getId());

        SubjectTypeHandler handler = subjectTypeHandlerFactory.getHandler(subjectInfo.getSubjectType());
        if (handler == null) {
            throw new IllegalArgumentException("题目类型不正确");
        }
        handler.add(subjectInfoBo);

        List<Long> categoryIds = subjectInfoBo.getCategoryIds();
        List<Long> labelIds = subjectInfoBo.getLabelIds();
        List<SubjectMapping> mappingList = new LinkedList<SubjectMapping>();
        for (Long categoryId : categoryIds) {
            for (Long labelId : labelIds) {
                SubjectMapping subjectMapping = new SubjectMapping();
                subjectMapping.setSubjectId(subjectInfo.getId());
                subjectMapping.setCategoryId(categoryId);
                subjectMapping.setLabelId(labelId);
                subjectMapping.setIsDeleted(IsDeletedFlagEnum.UN_DELETED.getCode());
                subjectMapping.setCreatedTime(now);
                subjectMapping.setUpdatedTime(now);
                mappingList.add(subjectMapping);
            }
        }
        subjectMappingService.batchInsert(mappingList);
    }

    /**
     * 查询题目列表
     * @param subjectInfoBo
     * @return
     */
    @Override
    public PageResult<SubjectInfoBo> querySubjectList(SubjectInfoBo subjectInfoBo) {
        PageResult<SubjectInfoBo> pageResult = new PageResult<SubjectInfoBo>();
        pageResult.setPageNo(subjectInfoBo.getPageNo());
        pageResult.setPageSize(subjectInfoBo.getPageSize());
        int start = (subjectInfoBo.getPageNo() - 1) * subjectInfoBo.getPageSize();
        SubjectInfo subjectInfo = SubjectInfoConverter.INSTANCE.convertBoToInfo(subjectInfoBo);
        int count = subjectInfoService.countByCondition(subjectInfo, subjectInfoBo.getCategoryId(), subjectInfoBo.getLabelId());
        if (count == 0) {
            return pageResult;
        }
        List<SubjectInfo> subjectInfoList = subjectInfoService.querySubjectList(subjectInfo, subjectInfoBo.getCategoryId(), subjectInfoBo.getLabelId(), start, subjectInfoBo.getPageSize());
        List<SubjectInfoBo> subjectInfoBos = SubjectInfoConverter.INSTANCE.convertListToBo(subjectInfoList);
        pageResult.setRecords(subjectInfoBos);
        pageResult.setTotal(count);
        return pageResult;
    }

    /**
     * 查询题目详情
     * @param subjectInfoBo
     * @return
     */
    @Override
    public SubjectInfoBo querySubjectInfo(SubjectInfoBo subjectInfoBo) {
        SubjectInfo subjectInfo = subjectInfoService.querySubjectInfo(subjectInfoBo.getId());
        Integer subjectType = subjectInfo.getSubjectType();
        SubjectTypeHandler handler = subjectTypeHandlerFactory.getHandler(subjectType);
        SubjectBo  i = handler.query(subjectInfo.getId());
        SubjectInfoBo bo =  SubjectInfoConverter.INSTANCE.convertSubjectBoandSubjectInfoBo(i,subjectInfo);
        List<String> labelNameList  = new ArrayList<>();
        //转换
        bo.setLabelNames(labelNameList);
        return bo;
    }
}