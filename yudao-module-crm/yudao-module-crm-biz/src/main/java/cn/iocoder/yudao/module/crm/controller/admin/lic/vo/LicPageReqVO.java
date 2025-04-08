package cn.iocoder.yudao.module.crm.controller.admin.lic.vo;

import com.mzt.logapi.starter.annotation.DiffLogField;
import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 授权lic管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class LicPageReqVO extends PageParam {

    @Schema(description = "关联产品id", example = "18807")
    private Long productId;

    @Schema(description = "授权对象", requiredMode = Schema.RequiredMode.REQUIRED, example = "一粒云")
    private String name;

    @Schema(description = "授权用户数")
    private Integer user;

    @Schema(description = "授权类型", example = "2")
    private Integer type;

    @Schema(description = "安装时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime install;

    @Schema(description = "到期时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime expiry;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "授权编号")
    private String ysn;

    @Schema(description = "授权版本")
    private String version;

    @Schema(description = "授权码")
    private String code;

    @Schema(description = "商机名称")
    private String businessName;

    @Schema(description = "商机id")
    private Integer businessId;

}
