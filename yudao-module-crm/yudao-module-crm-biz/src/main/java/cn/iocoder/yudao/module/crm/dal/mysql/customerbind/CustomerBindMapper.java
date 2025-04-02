package cn.iocoder.yudao.module.crm.dal.mysql.customerbind;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.crm.dal.dataobject.customerbind.CustomerBindDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.crm.controller.admin.customerbind.vo.*;

/**
 * CRM 渠道总代绑定普通渠道 Mapper
 *
 * @author manbuzhiwu
 */
@Mapper
public interface CustomerBindMapper extends BaseMapperX<CustomerBindDO> {

    default PageResult<CustomerBindDO> selectPage(CustomerBindPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CustomerBindDO>()
                .eqIfPresent(CustomerBindDO::getMasterCustomerId, reqVO.getMasterCustomerId())
                .eqIfPresent(CustomerBindDO::getCustomerId, reqVO.getCustomerId())
                .orderByDesc(CustomerBindDO::getId));
    }

}