package cn.iocoder.yudao.module.crm.controller.admin.customer.vo.customer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
/**
 * @author : jiuyuehe in Administrator
 * 2024/8/12 13:35
 * @description :
 **/
@Schema(description = "管理后台 - CRM 客户费用汇总 Response VO")
@Data
public class CrmCustomerFinancialSummaryRespVO {

    @Schema(description = "总合同数", example = "5")
    private Long totalContracts;

    @Schema(description = "总合同金额", example = "100000.00")
    private BigDecimal totalContractAmount;

    @Schema(description = "总收款", example = "80000.00")
    private BigDecimal totalReceivable;

    @Schema(description = "总未收款", example = "20000.00")
    private BigDecimal totalUnpaid;

    @Schema(description = "总开票", example = "50000.00")
    private BigDecimal totalInvoiced;

    @Schema(description = "未开票", example = "30000.00")
    private BigDecimal totalUninvoiced;
}
