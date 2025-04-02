package cn.iocoder.yudao.module.crm.service.customerbind;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.crm.controller.admin.customerbind.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.customerbind.CustomerBindDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.crm.dal.mysql.customerbind.CustomerBindMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.crm.enums.ErrorCodeConstants.*;

/**
 * CRM 渠道总代绑定普通渠道 Service 实现类
 *
 * @author manbuzhiwu
 */
@Service
@Validated
public class CustomerBindServiceImpl implements CustomerBindService {

    @Resource
    private CustomerBindMapper customerBindMapper;

    @Override
    public Integer createCustomerBind(CustomerBindSaveReqVO createReqVO) {
        // 插入
        CustomerBindDO customerBind = BeanUtils.toBean(createReqVO, CustomerBindDO.class);
        customerBindMapper.insert(customerBind);
        // 返回
        return customerBind.getId();
    }

    @Override
    public void updateCustomerBind(CustomerBindSaveReqVO updateReqVO) {
        // 校验存在
        validateCustomerBindExists(updateReqVO.getId());
        // 更新
        CustomerBindDO updateObj = BeanUtils.toBean(updateReqVO, CustomerBindDO.class);
        customerBindMapper.updateById(updateObj);
    }

    @Override
    public void deleteCustomerBind(Integer id) {
        // 校验存在
        validateCustomerBindExists(id);
        // 删除
        customerBindMapper.deleteById(id);
    }

    private void validateCustomerBindExists(Integer id) {
        if (customerBindMapper.selectById(id) == null) {
            throw exception(CUSTOMER_BIND_NOT_EXISTS);
        }
    }

    @Override
    public CustomerBindDO getCustomerBind(Integer id) {
        return customerBindMapper.selectById(id);
    }

    @Override
    public PageResult<CustomerBindDO> getCustomerBindPage(CustomerBindPageReqVO pageReqVO) {
        return customerBindMapper.selectPage(pageReqVO);
    }

}