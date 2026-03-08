package cn.iocoder.yudao.module.crm.dal.dataobject.certification;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 合作伙伴认证 DO
 *
 * @author manbuzhiwu
 */
@TableName("crm_customer_certification")
@KeySequence("crm_customer_certification_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificationDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 客户
     */
    private Integer customerId;
    /**
     * 合作级别
     *
     * 枚举 {@link TODO crm_customer_type 对应的类}
     */
    private Long cooperationType;
    /**
     * 合作地区
     */
    private Long cooperationAreaId;
    /**
     * 开始时间
     */
    private LocalDateTime cooperationStartTime;
    /**
     * 结束时间
     */
    private LocalDateTime cooperationEndTime;
    /**
     * 合作联系人
     */
    private Integer customerContactId;
    /**
     * 合作合同
     */
    private String cooperationContractAttachment;
    /**
     * 我方负责人
     */
    private Long ownerUserId;

}