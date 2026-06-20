package com.ly.subject.application.controller;

import com.alibaba.fastjson.JSON;
import com.google.common.base.Preconditions;
import com.ly.subject.application.convert.SubjectLabelDTOConverter;
import com.ly.subject.application.dto.SubjectLabelDTO;
import com.ly.subject.common.entity.Result;
import com.ly.subject.domain.entity.SubjectLabelBo;
import com.ly.subject.domain.service.SubjectLabelDomainService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * 题目标签模块
 */
@RestController
@RequestMapping("/subject/label")
@Slf4j
public class SubjectLabelController {

    @Resource
    private SubjectLabelDomainService subjectLabelDomainService;

    /**
     * 新增标签。
     */
    @PostMapping("/add")
    public Result<Boolean> add(@RequestBody SubjectLabelDTO subjectLabelDTO) {
        try {
            if (log.isInfoEnabled()) {
                log.info("SubjectLabelController.add.dto:{}", JSON.toJSONString(subjectLabelDTO));
            }
            Preconditions.checkArgument(StringUtils.hasText(subjectLabelDTO.getLabelName()), "标签名称不能为空");
            Preconditions.checkNotNull(subjectLabelDTO.getSortNum(), "排序号不能为空");

            SubjectLabelBo subjectLabelBo = SubjectLabelDTOConverter.INSTANCE.convertDtoToBo(subjectLabelDTO);
            Boolean result = subjectLabelDomainService.add(subjectLabelBo);
            return Result.success(result);
        } catch (Exception e) {
            log.error("SubjectLabelController.add.error:{}", e.getMessage(), e);
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 更新标签。
     */
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody SubjectLabelDTO subjectLabelDTO) {
        try {
            if (log.isInfoEnabled()) {
                log.info("SubjectLabelController.update.dto:{}", JSON.toJSONString(subjectLabelDTO));
            }
            Preconditions.checkNotNull(subjectLabelDTO.getId(), "标签ID不能为空");
            Preconditions.checkArgument(StringUtils.hasText(subjectLabelDTO.getLabelName()), "标签名称不能为空");
            Preconditions.checkNotNull(subjectLabelDTO.getSortNum(), "排序号不能为空");

            SubjectLabelBo subjectLabelBo = SubjectLabelDTOConverter.INSTANCE.convertDtoToBo(subjectLabelDTO);
            Boolean result = subjectLabelDomainService.update(subjectLabelBo);
            return Result.success(result);
        } catch (Exception e) {
            log.error("SubjectLabelController.update.error:{}", e.getMessage(), e);
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 删除标签。
     */
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestBody SubjectLabelDTO subjectLabelDTO) {
        try {
            if (log.isInfoEnabled()) {
                log.info("SubjectLabelController.delete.dto:{}", JSON.toJSONString(subjectLabelDTO));
            }
            Preconditions.checkNotNull(subjectLabelDTO.getId(), "标签ID不能为空");

            SubjectLabelBo subjectLabelBo = SubjectLabelDTOConverter.INSTANCE.convertDtoToBo(subjectLabelDTO);
            Boolean result = subjectLabelDomainService.delete(subjectLabelBo);
            return Result.success(result);
        } catch (Exception e) {
            log.error("SubjectLabelController.delete.error:{}", e.getMessage(), e);
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 根据分类查询标签。
     */
    @PostMapping("/queryLabelByCategoryId")
    public Result<List<SubjectLabelDTO>> queryLabelByCategoryId(@RequestBody SubjectLabelDTO subjectLabelDTO) {
        try {
            if (log.isInfoEnabled()) {
                log.info("SubjectLabelController.queryLabelByCategoryId.dto:{}", JSON.toJSONString(subjectLabelDTO));
            }
            Preconditions.checkNotNull(subjectLabelDTO.getCategoryId(), "分类ID不能为空");

            SubjectLabelBo subjectLabelBo = SubjectLabelDTOConverter.INSTANCE.convertDtoToBo(subjectLabelDTO);
            List<SubjectLabelBo> resultList = subjectLabelDomainService.queryLabelByCategoryId(subjectLabelBo);
            List<SubjectLabelDTO> subjectLabelDTOS = SubjectLabelDTOConverter.INSTANCE.convertBoToDtoList(resultList);
            return Result.success(subjectLabelDTOS);
        } catch (Exception e) {
            log.error("SubjectLabelController.queryLabelByCategoryId.error:{}", e.getMessage(), e);
            return Result.fail("查询分类下标签失败");
        }
    }
}