package cn.iocoder.yudao.module.crm.service.certification;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.crm.controller.admin.certification.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.certification.CertificationDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 合作伙伴认证 Service 接口
 *
 * @author manbuzhiwu
 */
public interface CertificationService {

    /**
     * 创建合作伙伴认证
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCertification(@Valid CertificationSaveReqVO createReqVO);

    /**
     * 更新合作伙伴认证
     *
     * @param updateReqVO 更新信息
     */
    void updateCertification(@Valid CertificationSaveReqVO updateReqVO);

    /**
     * 删除合作伙伴认证
     *
     * @param id 编号
     */
    void deleteCertification(Long id);

    /**
     * 获得合作伙伴认证
     *
     * @param id 编号
     * @return 合作伙伴认证
     */
    CertificationDO getCertification(Long id);

    /**
     * 获得合作伙伴认证分页
     *
     * @param pageReqVO 分页查询
     * @return 合作伙伴认证分页
     */
    PageResult<CertificationDO> getCertificationPage(CertificationPageReqVO pageReqVO);

}