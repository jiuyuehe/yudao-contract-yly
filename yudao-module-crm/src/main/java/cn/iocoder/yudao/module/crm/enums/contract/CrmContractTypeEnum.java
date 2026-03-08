package cn.iocoder.yudao.module.crm.enums.contract;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * 合同类型
 *
 * @author jiuyuehe
 */
@RequiredArgsConstructor
@Getter
public enum CrmContractTypeEnum implements ArrayValuable<Integer> {

    NEW(1, "新签合同"),
    MAINTENANCE(2, "维保合同"),
    OTHER(3, "其他合同");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(CrmContractTypeEnum::getStatus).toArray(Integer[]::new);

    /**
     * 场景类型
     */
    private final Integer status;
    /**
     * 场景名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static CrmContractTypeEnum fromStatus(Integer status) {
        return Arrays.stream(values())
                .filter(value -> value.getStatus().equals(status))
                .findFirst()
                .orElse(null);
    }

}
