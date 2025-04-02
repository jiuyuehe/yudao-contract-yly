package cn.iocoder.yudao.module.crm.dal.mysql.certification;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.crm.dal.dataobject.certification.CertificationDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.crm.controller.admin.certification.vo.*;

/**
 * 合作伙伴认证 Mapper
 *
 * @author manbuzhiwu
 */
@Mapper
public interface CertificationMapper extends BaseMapperX<CertificationDO> {

    default PageResult<CertificationDO> selectPage(CertificationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CertificationDO>()
                .eqIfPresent(CertificationDO::getCustomerId, reqVO.getCustomerId())
                .eqIfPresent(CertificationDO::getCooperationType, reqVO.getCooperationType())
                .eqIfPresent(CertificationDO::getCooperationAreaId, reqVO.getCooperationAreaId())
                .betweenIfPresent(CertificationDO::getCooperationStartTime, reqVO.getCooperationStartTime())
                .betweenIfPresent(CertificationDO::getCooperationEndTime, reqVO.getCooperationEndTime())
                .eqIfPresent(CertificationDO::getCustomerContactId, reqVO.getCustomerContactId())
                .eqIfPresent(CertificationDO::getOwnerUserId, reqVO.getOwnerUserId())
                .betweenIfPresent(CertificationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CertificationDO::getId));
    }

}