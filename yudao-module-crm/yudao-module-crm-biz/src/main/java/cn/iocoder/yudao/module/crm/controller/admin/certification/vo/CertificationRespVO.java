package cn.iocoder.yudao.module.crm.controller.admin.certification.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 合作伙伴认证 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CertificationRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "26423")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "客户", example = "3156")
    @ExcelProperty("客户")
    private Integer customerId;

    @Schema(description = "合作级别", example = "1")
    @ExcelProperty(value = "合作级别", converter = DictConvert.class)
    @DictFormat("crm_customer_type") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Long cooperationType;

    @Schema(description = "合作地区", example = "21684")
    @ExcelProperty("合作地区")
    private Long cooperationAreaId;

    @Schema(description = "开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("开始时间")
    private LocalDateTime cooperationStartTime;

    @Schema(description = "结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("结束时间")
    private LocalDateTime cooperationEndTime;

    @Schema(description = "合作联系人", example = "24210")
    @ExcelProperty("合作联系人")
    private Integer customerContactId;

    @Schema(description = "合作合同", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("合作合同")
    private String cooperationContractAttachment;

    @Schema(description = "我方负责人", example = "25710")
    @ExcelProperty("我方负责人")
    private Long ownerUserId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}