package com.ly.subject.domain.service.impl;

import com.alibaba.fastjson.JSON;
import com.ly.subject.common.enums.IsDeletedFlagEnum;
import com.ly.subject.domain.convert.SubjectLabelConverter;
import com.ly.subject.domain.entity.SubjectLabelBo;
import com.ly.subject.domain.service.SubjectLabelDomainService;
import com.ly.subject.infra.basic.entity.SubjectLabel;
import com.ly.subject.infra.basic.entity.SubjectMapping;
import com.ly.subject.infra.basic.service.SubjectLabelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 棰樼洰鏍囩棰嗗煙鏈嶅姟瀹炵幇銆? */
@Service
@Slf4j
public class SubjectLabelDomainServiceImpl implements SubjectLabelDomainService {

    @Resource
    private SubjectLabelService subjectLabelService;
    @Override
    public Boolean add(SubjectLabelBo subjectLabelBo) {
        if (log.isInfoEnabled()) {
            log.info("SubjectLabelDomainService.add.bo:{}", JSON.toJSONString(subjectLabelBo));
        }
        SubjectLabel subjectLabel = SubjectLabelConverter.INSTANCE.convertBoToLabel(subjectLabelBo);
        subjectLabel.setIsDeleted(IsDeletedFlagEnum.UN_DELETED.getCode());
        return subjectLabelService.save(subjectLabel);
    }

    @Override
    public Boolean update(SubjectLabelBo subjectLabelBo) {
        if (log.isInfoEnabled()) {
            log.info("SubjectLabelDomainService.update.bo:{}", JSON.toJSONString(subjectLabelBo));
        }
        SubjectLabel subjectLabel = SubjectLabelConverter.INSTANCE.convertBoToLabel(subjectLabelBo);
        return subjectLabelService.update(subjectLabel) > 0;
    }

    @Override
    public Boolean delete(SubjectLabelBo subjectLabelBo) {
        if (log.isInfoEnabled()) {
            log.info("SubjectLabelDomainService.delete.bo:{}", JSON.toJSONString(subjectLabelBo));
        }
        SubjectLabel subjectLabel = SubjectLabelConverter.INSTANCE.convertBoToLabel(subjectLabelBo);
        subjectLabel.setIsDeleted(IsDeletedFlagEnum.DELETED.getCode());
        return subjectLabelService.update(subjectLabel) > 0;
    }

    @Override
    public List<SubjectLabelBo> queryLabelByCategoryId(SubjectLabelBo subjectLabelBo) {
        Long categoryId = subjectLabelBo.getCategoryId();
        SubjectMapping subjectMapping = new SubjectMapping();
        subjectMapping.setCategoryId(categoryId);
        subjectMapping.setIsDeleted(IsDeletedFlagEnum.UN_DELETED.getCode());
        List<SubjectMapping> mappingList = subjectLabelService.queryLabelByCategoryId(subjectMapping);
       if (CollectionUtils.isEmpty(mappingList)) {
           return Collections.emptyList();
       }
       List<Long> labelIdList = mappingList.stream().map(SubjectMapping::getLabelId).collect(Collectors.toList());
       List<SubjectLabel> labelList =  subjectLabelService.batchQueryById(labelIdList);
       List<SubjectLabelBo> boList = new LinkedList<>();
       labelList.forEach(label -> {
           SubjectLabelBo bo = new SubjectLabelBo();
           bo.setId(label.getId());
           bo.setLabelName(label.getLabelName());
           bo.setCategoryId(categoryId);
           boList.add(bo);
       });
       return boList;
    }
}