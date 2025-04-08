package cn.iocoder.yudao.module.crm.controller.admin.lic.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mzt.logapi.starter.annotation.DiffLogField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 授权lic管理新增/修改 Request VO")
@Data
public class LicSaveReqVO {

    @Schema(description = "主键,自增", requiredMode = Schema.RequiredMode.REQUIRED, example = "9994")
    private Long id;

    @Schema(description = "关联产品id", example = "18807")
    private Long productId;

    @Schema(description = "授权对象", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "授权对象不能为空")
    @DiffLogField(name = "授权对象")
    private String name;

    @Schema(description = "授权用户数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "授权用户数不能为空")
    private Integer user;

    @Schema(description = "授权类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "授权类型不能为空")
    private Integer type;

    @Schema(description = "安装时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "安装时间不能为空")
    private LocalDateTime install;

    @Schema(description = "到期时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "到期时间不能为空")
    private LocalDateTime expiry;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "授权编号")
    @DiffLogField(name = "授权编号")
    private String ysn;

    @Schema(description = "是否vip")
    private Boolean vip;

    @Schema(description = "Vip 到期时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime vipExpiry;

    @Schema(description = " 状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @NotNull(message = " 状态不能为空")
    private Integer status;

    @Schema(description = "授权版本")
    private String version;

    @Schema(description = "授权码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "授权码不能为空")
    private String code;

    @Schema(description = "商机id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "授权码不能为空")
    private Integer businessId;

}
