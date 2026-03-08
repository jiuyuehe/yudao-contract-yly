package cn.iocoder.yudao.module.crm.controller.admin.customerbind.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Schema(description = "管理后台 - CRM 渠道总代绑定普通渠道 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CustomerBindRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "153")
    @ExcelProperty("主键")
    private Integer id;

    @Schema(description = "总代id", example = "20797")
    @ExcelProperty("总代id")
    private Integer masterCustomerId;

    @Schema(description = "总代发展渠道id", example = "2497")
    @ExcelProperty("总代发展渠道id")
    private Integer customerId;

}