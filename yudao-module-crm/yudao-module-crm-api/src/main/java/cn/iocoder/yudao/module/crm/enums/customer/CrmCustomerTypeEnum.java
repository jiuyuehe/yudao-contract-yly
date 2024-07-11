package cn.iocoder.yudao.module.crm.enums.customer;

import cn.iocoder.yudao.framework.common.core.IntArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * CRM 客户类型
 * 直接客户 与 渠道客户
 *
 * @author Wanwan
 */
@Getter
@AllArgsConstructor
public enum CrmCustomerTypeEnum implements IntArrayValuable {

    DIRECT(0, "直接客户"),
    CHANNEL(1, "渠道客户"),
    GOLDCH(2, "金牌代理"),
    BAICH(3, "白金代理");

    public static final int[] ARRAYS = Arrays.stream(values()).mapToInt(CrmCustomerTypeEnum::getLevel).toArray();

    /**
     * 状态
     */
    private final Integer level;
    /**
     * 状态名
     */
    private final String name;

    @Override
    public int[] array() {
        return ARRAYS;
    }

}
