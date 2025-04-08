package cn.iocoder.yudao.module.crm.service.lic;

import java.util.*;

import cn.iocoder.yudao.module.crm.dal.dataobject.lic.LicDetailDO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.crm.controller.admin.lic.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.lic.LicDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 授权lic管理 Service 接口
 *
 * @author manbuzhiwu
 */
public interface LicService {

    /**
     * 创建授权lic管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createLic(@Valid LicSaveReqVO createReqVO);

    /**
     * 更新授权lic管理
     *
     * @param updateReqVO 更新信息
     */
    void updateLic(@Valid LicSaveReqVO updateReqVO);

    /**
     * 删除授权lic管理
     *
     * @param id 编号
     */
    void deleteLic(Long id);

    /**
     * 获得授权lic管理
     *
     * @param id 编号
     * @return 授权lic管理
     */
    LicDO getLic(Long id);

    /**
     * 获得授权lic管理分页
     *
     * @param pageReqVO 分页查询
     * @return 授权lic管理分页
     */
    PageResult<LicDetailDO> getLicPage(LicPageReqVO pageReqVO);

    /**
     * 获得授权lic管理分页
     *
     * @param pageReqVO 分页查询
     * @return 授权lic管理分页
     */
    PageResult<LicDO> exportLicPage(LicPageReqVO pageReqVO);

}
