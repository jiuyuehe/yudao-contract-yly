package cn.iocoder.yudao.module.crm.dal.mysql.lic;


import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.crm.controller.admin.customerbind.vo.CustomerBindPageReqVO;
import cn.iocoder.yudao.module.crm.dal.dataobject.business.CrmBusinessDO;
import cn.iocoder.yudao.module.crm.dal.dataobject.customerbind.CustomerBindDO;
import cn.iocoder.yudao.module.crm.dal.dataobject.lic.LicDO;
import cn.iocoder.yudao.module.crm.dal.dataobject.lic.LicDetailDO;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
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
       return selectPage(reqVO,
                new LambdaQueryWrapperX<LicDO>()
                        .eqIfPresent(LicDO::getName, reqVO.getName())
                        .eqIfPresent(LicDO::getUser, reqVO.getUser())
                        .eqIfPresent(LicDO::getVersion,reqVO.getVersion())
                        .orderByDesc(LicDO::getId));
    }



    /***
     * 返回分页后的授权和商机名称；
     * @param reqVO
     * @return
     */
    default PageResult<LicDetailDO> selectPageByBizName(LicPageReqVO reqVO) {
       return selectJoinPage(reqVO,LicDetailDO.class,
                new MPJLambdaWrapperX<LicDO>()
                        .selectAll(LicDO.class)
                        .selectAs(CrmBusinessDO::getName, LicDetailDO::getBusinessName)
                        .eqIfPresent(LicDO::getName, reqVO.getName())
                        .eqIfPresent(LicDO::getUser, reqVO.getUser())
                        .eqIfPresent(LicDO::getBusinessId, reqVO.getBusinessId())
                        .eqIfPresent(LicDO::getVersion,reqVO.getVersion())
                        .leftJoin(CrmBusinessDO.class, CrmBusinessDO::getId, LicDO::getBusinessId)

        );
    }
}
