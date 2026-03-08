package cn.iocoder.yudao.module.crm.service.certification;

import cn.iocoder.yudao.module.crm.dal.dataobject.customer.CrmCustomerDO;
import cn.iocoder.yudao.module.crm.dal.mysql.customer.CrmCustomerMapper;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.crm.controller.admin.certification.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.certification.CertificationDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.crm.dal.mysql.certification.CertificationMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.crm.enums.ErrorCodeConstants.*;
import static cn.iocoder.yudao.module.crm.enums.LogRecordConstants.*;

/**
 * 合作伙伴认证 Service 实现类
 *
 * @author manbuzhiwu
 */
@Service
@Validated
public class CertificationServiceImpl implements CertificationService {

    @Resource
    private CertificationMapper certificationMapper;

    @Resource
    private CrmCustomerMapper customerMapper;

    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CUSTOMER_TYPE, subType = CRM_CUSTOMER_UPDATE_SUB_TYPE, bizNo = "{{#createReqVO.id}}",
            success = CRM_CUSTOMER_UPDATE_SUCCESS)
    @Override
    public Long createCertification(CertificationSaveReqVO createReqVO) {

        CrmCustomerDO customer = customerMapper.selectById(createReqVO.getCustomerId());
        if (customer == null) {
            throw new IllegalArgumentException("Customer not found");
        }

        // Validate contact exists and has email
        // Assume contactService is available to get contact details
//        CrmContactDO contact = contactService.getContact(createReqVO.getCustomerContactId());
//        if (contact == null || contact.getEmail() == null) {
//            throw new IllegalArgumentException("Contact not found or email not provided");
//        }

        // Update customer type and other details
        customer.setType(createReqVO.getCooperationType().intValue()); // Set

        // 插入
        CertificationDO certification = BeanUtils.toBean(createReqVO, CertificationDO.class);
        certificationMapper.insert(certification);

        customerMapper.updateById(customer);
        LogRecordContext.putVariable("customerName", customer.getName());

        // 返回
        return certification.getId();
    }

    @Override
    public void updateCertification(CertificationSaveReqVO updateReqVO) {
        // 校验存在
        validateCertificationExists(updateReqVO.getId());
        // 更新
        CertificationDO updateObj = BeanUtils.toBean(updateReqVO, CertificationDO.class);
        certificationMapper.updateById(updateObj);
    }

    @Override
    public void deleteCertification(Long id) {
        // 校验存在
        validateCertificationExists(id);
        // 删除
        certificationMapper.deleteById(id);
    }

    private void validateCertificationExists(Long id) {
        if (certificationMapper.selectById(id) == null) {
            throw exception(CERTIFICATION_NOT_EXISTS);
        }
    }

    @Override
    public CertificationDO getCertification(Long id) {
        return certificationMapper.selectById(id);
    }

    @Override
    public PageResult<CertificationDO> getCertificationPage(CertificationPageReqVO pageReqVO) {
        return certificationMapper.selectPage(pageReqVO);
    }

}