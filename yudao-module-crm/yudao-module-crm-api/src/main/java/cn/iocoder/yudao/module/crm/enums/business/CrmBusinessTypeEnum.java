package cn.iocoder.yudao.module.crm.enums.business;

import cn.iocoder.yudao.framework.common.core.IntArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * 商机类型状态
 *
 * @author jiuyuehe
 */
@RequiredArgsConstructor
@Getter
public enum CrmBusinessTypeEnum implements IntArrayValuable {

    DIRECT(1, "直客"),
    CHANNEL(2, "渠道"),
    OTHER(3, "其他");

    public static final int[] ARRAYS = Arrays.stream(values()).mapToInt(CrmBusinessTypeEnum::getStatus).toArray();

    /**
     * 场景类型
     */
    private final Integer status;
    /**
     * 场景名称
     */
    private final String name;

    @Override
    public int[] array() {
        return ARRAYS;
    }

    public static CrmBusinessTypeEnum fromStatus(Integer status) {
        return Arrays.stream(values())
                .filter(value -> value.getStatus().equals(status))
                .findFirst()
                .orElse(null);
    }

}
