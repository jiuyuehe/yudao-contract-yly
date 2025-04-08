package cn.iocoder.yudao.module.crm.controller.admin.lic.vo;

import com.mzt.logapi.starter.annotation.DiffLogField;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 授权lic管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class LicRespVO {

    @Schema(description = "主键,自增", requiredMode = Schema.RequiredMode.REQUIRED, example = "9994")
    @ExcelProperty("主键,自增")
    private Long id;

    @Schema(description = "授权对象", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("授权对象")
    private String name;

    @Schema(description = "授权用户数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("授权用户数")
    private Integer user;

    @Schema(description = "授权类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("授权类型")
    private Integer type;

    @Schema(description = "安装时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("安装时间")
    private LocalDateTime install;

    @Schema(description = "到期时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("到期时间")
    private LocalDateTime expiry;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = " 状态",  example = "0")
    @ExcelProperty("状态")
    private Integer status;

    @Schema(description = "授权编号")
    @ExcelProperty("授权编号")
    private String ysn;

    @Schema(description = "授权版本")
    @ExcelProperty(value = "授权版本", converter = DictConvert.class)
    @DictFormat("crm_lic_type") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String version;

    @Schema(description = "授权码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("授权码")
    private String code;

    @Schema(description = "商机名称")
    private String businessName;

    @Schema(description = "商机id")
    private Integer businessId;

}
