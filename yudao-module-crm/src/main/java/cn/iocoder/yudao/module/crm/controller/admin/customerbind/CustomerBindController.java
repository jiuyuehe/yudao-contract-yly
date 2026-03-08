package cn.iocoder.yudao.module.crm.controller.admin.customerbind;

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

import cn.iocoder.yudao.module.crm.controller.admin.customerbind.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.customerbind.CustomerBindDO;
import cn.iocoder.yudao.module.crm.service.customerbind.CustomerBindService;

@Tag(name = "管理后台 - CRM 渠道总代绑定普通渠道")
@RestController
@RequestMapping("/crm/customer-bind")
@Validated
public class CustomerBindController {

    @Resource
    private CustomerBindService customerBindService;

    @PostMapping("/create")
    @Operation(summary = "创建CRM 渠道总代绑定普通渠道")
    @PreAuthorize("@ss.hasPermission('crm:customer-bind:create')")
    public CommonResult<Integer> createCustomerBind(@Valid @RequestBody CustomerBindSaveReqVO createReqVO) {
        return success(customerBindService.createCustomerBind(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新CRM 渠道总代绑定普通渠道")
    @PreAuthorize("@ss.hasPermission('crm:customer-bind:update')")
    public CommonResult<Boolean> updateCustomerBind(@Valid @RequestBody CustomerBindSaveReqVO updateReqVO) {
        customerBindService.updateCustomerBind(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除CRM 渠道总代绑定普通渠道")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('crm:customer-bind:delete')")
    public CommonResult<Boolean> deleteCustomerBind(@RequestParam("id") Integer id) {
        customerBindService.deleteCustomerBind(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得CRM 渠道总代绑定普通渠道")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('crm:customer-bind:query')")
    public CommonResult<CustomerBindRespVO> getCustomerBind(@RequestParam("id") Integer id) {
        CustomerBindDO customerBind = customerBindService.getCustomerBind(id);
        return success(BeanUtils.toBean(customerBind, CustomerBindRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得CRM 渠道总代绑定普通渠道分页")
    @PreAuthorize("@ss.hasPermission('crm:customer-bind:query')")
    public CommonResult<PageResult<CustomerBindRespVO>> getCustomerBindPage(@Valid CustomerBindPageReqVO pageReqVO) {
        PageResult<CustomerBindDO> pageResult = customerBindService.getCustomerBindPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CustomerBindRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出CRM 渠道总代绑定普通渠道 Excel")
    @PreAuthorize("@ss.hasPermission('crm:customer-bind:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCustomerBindExcel(@Valid CustomerBindPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CustomerBindDO> list = customerBindService.getCustomerBindPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "CRM 渠道总代绑定普通渠道.xls", "数据", CustomerBindRespVO.class,
                        BeanUtils.toBean(list, CustomerBindRespVO.class));
    }

}