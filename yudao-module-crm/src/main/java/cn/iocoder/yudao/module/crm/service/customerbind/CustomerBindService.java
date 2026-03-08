package cn.iocoder.yudao.module.crm.service.customerbind;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.crm.controller.admin.customerbind.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.customerbind.CustomerBindDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * CRM 渠道总代绑定普通渠道 Service 接口
 *
 * @author manbuzhiwu
 */
public interface CustomerBindService {

    /**
     * 创建CRM 渠道总代绑定普通渠道
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createCustomerBind(@Valid CustomerBindSaveReqVO createReqVO);

    /**
     * 更新CRM 渠道总代绑定普通渠道
     *
     * @param updateReqVO 更新信息
     */
    void updateCustomerBind(@Valid CustomerBindSaveReqVO updateReqVO);

    /**
     * 删除CRM 渠道总代绑定普通渠道
     *
     * @param id 编号
     */
    void deleteCustomerBind(Integer id);

    /**
     * 获得CRM 渠道总代绑定普通渠道
     *
     * @param id 编号
     * @return CRM 渠道总代绑定普通渠道
     */
    CustomerBindDO getCustomerBind(Integer id);

    /**
     * 获得CRM 渠道总代绑定普通渠道分页
     *
     * @param pageReqVO 分页查询
     * @return CRM 渠道总代绑定普通渠道分页
     */
    PageResult<CustomerBindDO> getCustomerBindPage(CustomerBindPageReqVO pageReqVO);

}