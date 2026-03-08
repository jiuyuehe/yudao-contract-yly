package cn.iocoder.yudao.module.crm.controller.admin.customerbind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - CRM 渠道总代绑定普通渠道新增/修改 Request VO")
@Data
public class CustomerBindSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "153")
    private Integer id;

    @Schema(description = "总代id", example = "20797")
    private Integer masterCustomerId;

    @Schema(description = "总代发展渠道id", example = "2497")
    private Integer customerId;

}