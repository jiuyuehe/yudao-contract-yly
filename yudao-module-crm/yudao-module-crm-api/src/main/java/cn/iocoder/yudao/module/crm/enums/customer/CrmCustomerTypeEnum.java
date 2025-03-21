package cn.iocoder.yudao.module.crm.enums.customer;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import cn.iocoder.yudao.module.crm.enums.contract.CrmContractTypeEnum;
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
public enum CrmCustomerTypeEnum implements ArrayValuable<Integer> {

    DIRECT(0, "直接客户"),
    CHANNEL(1, "金牌渠道客户"),
    GOLDCH(2, "行业总代理战略合作"),
    BAICH(3, "区域总代理战略合作"),
    PARTNERS(4, "生态合作伙伴");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(CrmCustomerTypeEnum::getLevel).toArray(Integer[]::new);
    /**
     * 状态
     */
    private final Integer level;
    /**
     * 状态名
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

}
