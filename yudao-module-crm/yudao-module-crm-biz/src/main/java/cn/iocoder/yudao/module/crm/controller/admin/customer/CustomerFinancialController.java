package cn.iocoder.yudao.module.crm.controller.admin.customer;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.crm.controller.admin.customer.vo.customer.CrmCustomerFinancialSummaryRespVO;
import cn.iocoder.yudao.module.crm.service.customer.CrmCustomerService;
import cn.iocoder.yudao.module.crm.service.customer.CustomerFinancialService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author : jiuyuehe in Administrator
 * 2024/8/12 14:12
 * @description :
 **/
@RestController
@RequestMapping("/crm/customer")
@Validated
public class CustomerFinancialController {

    @Resource
    private CustomerFinancialService customerFinancialService;

    @GetMapping("/financial-summary")
    @Operation(summary = "获取客户费用汇总信息")
    @Parameter(name = "customerId", description = "客户编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('crm:customer:query')")
    public CommonResult<CrmCustomerFinancialSummaryRespVO> getCustomerFinancialSummary(@RequestParam("customerId") Long customerId) {
        CrmCustomerFinancialSummaryRespVO summary = customerFinancialService.getCustomerFinancialSummary(customerId);
        return success(summary);
    }

}
