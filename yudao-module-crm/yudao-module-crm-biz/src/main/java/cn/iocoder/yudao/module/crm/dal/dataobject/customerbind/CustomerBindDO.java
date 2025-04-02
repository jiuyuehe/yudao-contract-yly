package cn.iocoder.yudao.module.crm.dal.dataobject.customerbind;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * CRM 渠道总代绑定普通渠道 DO
 *
 * @author manbuzhiwu
 */
@TableName("crm_customer_bind")
@KeySequence("crm_customer_bind_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerBindDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Integer id;
    /**
     * 总代id
     */
    private Integer masterCustomerId;
    /**
     * 总代发展渠道id
     */
    private Integer customerId;

}