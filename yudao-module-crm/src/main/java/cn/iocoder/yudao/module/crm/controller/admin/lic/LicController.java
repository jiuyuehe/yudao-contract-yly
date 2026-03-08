package cn.iocoder.yudao.module.crm.controller.admin.lic;

import cn.iocoder.yudao.module.crm.dal.dataobject.lic.LicDetailDO;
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

import cn.iocoder.yudao.module.crm.controller.admin.lic.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.lic.LicDO;
import cn.iocoder.yudao.module.crm.service.lic.LicService;

@Tag(name = "管理后台 - 授权lic管理")
@RestController
@RequestMapping("/crm/lic")
@Validated
public class LicController {

    @Resource
    private LicService licService;

    @PostMapping("/create")
    @Operation(summary = "创建授权lic管理")
    @PreAuthorize("@ss.hasPermission('crm:lic:create')")
    public CommonResult<Long> createLic(@Valid @RequestBody LicSaveReqVO createReqVO) {
        return success(licService.createLic(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新授权lic管理")
    @PreAuthorize("@ss.hasPermission('crm:lic:update')")
    public CommonResult<Boolean> updateLic(@Valid @RequestBody LicSaveReqVO updateReqVO) {
        licService.updateLic(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除授权lic管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('crm:lic:delete')")
    public CommonResult<Boolean> deleteLic(@RequestParam("id") Long id) {
        licService.deleteLic(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得授权lic管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('crm:lic:query')")
    public CommonResult<LicRespVO> getLic(@RequestParam("id") Long id) {
        LicDO lic = licService.getLic(id);
        return success(BeanUtils.toBean(lic, LicRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得授权lic管理分页")
    @PreAuthorize("@ss.hasPermission('crm:lic:query')")
    public CommonResult<PageResult<LicRespVO>> getLicPage(@Valid LicPageReqVO pageReqVO) {
        PageResult<LicDetailDO> pageResult = licService.getLicPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, LicRespVO.class));
        //  return success(licService.getLicPage(pageReqVO));

    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出授权lic管理 Excel")
    @PreAuthorize("@ss.hasPermission('crm:lic:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportLicExcel(@Valid LicPageReqVO pageReqVO,
                               HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LicDO> list = licService.exportLicPage(pageReqVO).getList();
//         导出 Excel
        ExcelUtils.write(response, "授权lic管理.xls", "数据", LicRespVO.class,
                BeanUtils.toBean(list, LicRespVO.class));
    }

}
