package cn.iocoder.yudao.module.crm.controller.admin.customerbind.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - CRM 渠道总代绑定普通渠道分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CustomerBindPageReqVO extends PageParam {

    @Schema(description = "总代id", example = "20797")
    private Integer masterCustomerId;

    @Schema(description = "总代发展渠道id", example = "2497")
    private Integer customerId;

}