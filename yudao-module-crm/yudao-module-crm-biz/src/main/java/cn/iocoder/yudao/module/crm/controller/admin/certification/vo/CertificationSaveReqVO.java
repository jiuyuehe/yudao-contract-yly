package cn.iocoder.yudao.module.crm.controller.admin.certification.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 合作伙伴认证新增/修改 Request VO")
@Data
public class CertificationSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "26423")
    private Long id;

    @Schema(description = "客户", example = "3156")
    private Integer customerId;

    @Schema(description = "合作级别", example = "1")
    private Long cooperationType;

    @Schema(description = "合作地区", example = "21684")
    private Long cooperationAreaId;

    @Schema(description = "开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "开始时间不能为空")
    private LocalDateTime cooperationStartTime;

    @Schema(description = "结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "结束时间不能为空")
    private LocalDateTime cooperationEndTime;

    @Schema(description = "合作联系人", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "对方负责人不能为空")
    private Integer customerContactId;

    @Schema(description = "合作合同")
    private String cooperationContractAttachment;

    @Schema(description = "我方负责人", example = "25710")
    private Long ownerUserId;

}