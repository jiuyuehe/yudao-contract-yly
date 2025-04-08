package cn.iocoder.yudao.module.crm.dal.dataobject.lic;

import cn.iocoder.yudao.module.crm.dal.dataobject.business.CrmBusinessDO;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 授权lic管理 DO
 *
 * @author manbuzhiwu
 */
@TableName("crm_lic")
@KeySequence("crm_lic_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LicDO extends BaseDO {

    /**
     * 主键,自增
     */
    @TableId
    private Long id;
    /**
     * 关联产品id
     */
    private Long productId;
    /**
     * 授权对象
     */
    private String name;
    /**
     * 授权用户数
     */
    private Integer user;
    /**
     * 授权类型
     */
    private Integer type;
    /**
     * 安装时间
     */
    private LocalDateTime install;
    /**
     * 到期时间
     */
    private LocalDateTime expiry;
    /**
     * 备注
     */
    private String remark;
    /**
     * 授权编号
     */
    private String ysn;
    /**
     * 是否vip
     */
    private Boolean vip;
    /**
     * Vip 到期时间
     */
    private LocalDateTime vipExpiry;
    /**
     *  状态
     *
     * 枚举 {@link TODO crm_lic_status 对应的类}
     */
    private Integer status;
    /**
     * 授权版本
     *
     * 枚举 {@link TODO crm_lic_type 对应的类}
     */
    private String version;
    /**
     * 授权码
     */
    private String code;

    /**
     * 商机编号，非必须
     *
     * 关联 {@link CrmBusinessDO#getId()}
     */
    private Long businessId;

}
