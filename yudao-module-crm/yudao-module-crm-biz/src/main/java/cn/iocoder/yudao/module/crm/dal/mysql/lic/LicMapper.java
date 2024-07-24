package cn.iocoder.yudao.module.crm.dal.mysql.lic;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.crm.dal.dataobject.lic.LicDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.crm.controller.admin.lic.vo.*;

/**
 * 授权lic管理 Mapper
 *
 * @author manbuzhiwu
 */
@Mapper
public interface LicMapper extends BaseMapperX<LicDO> {

    default PageResult<LicDO> selectPage(LicPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LicDO>()
                .eqIfPresent(LicDO::getProductId, reqVO.getProductId())
                .likeIfPresent(LicDO::getName, reqVO.getName())
                .eqIfPresent(LicDO::getUser, reqVO.getUser())
                .eqIfPresent(LicDO::getType, reqVO.getType())
                .eqIfPresent(LicDO::getInstall, reqVO.getInstall())
                .eqIfPresent(LicDO::getExpiry, reqVO.getExpiry())
                .betweenIfPresent(LicDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(LicDO::getYsn, reqVO.getYsn())
                .eqIfPresent(LicDO::getVersion, reqVO.getVersion())
                .eqIfPresent(LicDO::getCode, reqVO.getCode())
                .orderByDesc(LicDO::getId));
    }

}
