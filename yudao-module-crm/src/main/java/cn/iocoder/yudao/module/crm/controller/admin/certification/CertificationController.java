package cn.iocoder.yudao.module.crm.controller.admin.certification;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.crm.controller.admin.certification.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.certification.CertificationDO;
import cn.iocoder.yudao.module.crm.service.certification.CertificationService;

@Tag(name = "管理后台 - 合作伙伴认证")
@RestController
@RequestMapping("/crm/certification")
@Validated
public class CertificationController {

    @Resource
    private CertificationService certificationService;

    @PostMapping("/create")
    @Operation(summary = "创建合作伙伴认证")
    @PreAuthorize("@ss.hasPermission('crm:certification:create')")
    public CommonResult<Long> createCertification(@Valid @RequestBody CertificationSaveReqVO createReqVO) {
        return success(certificationService.createCertification(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新合作伙伴认证")
    @PreAuthorize("@ss.hasPermission('crm:certification:update')")
    public CommonResult<Boolean> updateCertification(@Valid @RequestBody CertificationSaveReqVO updateReqVO) {
        certificationService.updateCertification(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除合作伙伴认证")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('crm:certification:delete')")
    public CommonResult<Boolean> deleteCertification(@RequestParam("id") Long id) {
        certificationService.deleteCertification(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得合作伙伴认证")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('crm:certification:query')")
    public CommonResult<CertificationRespVO> getCertification(@RequestParam("id") Long id) {
        CertificationDO certification = certificationService.getCertification(id);
        return success(BeanUtils.toBean(certification, CertificationRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得合作伙伴认证分页")
    @PreAuthorize("@ss.hasPermission('crm:certification:query')")
    public CommonResult<PageResult<CertificationRespVO>> getCertificationPage(@Valid CertificationPageReqVO pageReqVO) {
        PageResult<CertificationDO> pageResult = certificationService.getCertificationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CertificationRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出合作伙伴认证 Excel")
    @PreAuthorize("@ss.hasPermission('crm:certification:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCertificationExcel(@Valid CertificationPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CertificationDO> list = certificationService.getCertificationPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "合作伙伴认证.xls", "数据", CertificationRespVO.class,
                        BeanUtils.toBean(list, CertificationRespVO.class));
    }

}