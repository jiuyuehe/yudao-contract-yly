package cn.iocoder.yudao.module.crm.service.lic;

import cn.iocoder.yudao.module.crm.dal.dataobject.contact.CrmContactDO;
import cn.iocoder.yudao.module.crm.dal.dataobject.contract.CrmContractDO;
import cn.iocoder.yudao.module.crm.dal.dataobject.lic.LicDetailDO;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import lombok.val;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

import cn.iocoder.yudao.module.crm.controller.admin.lic.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.lic.LicDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.crm.dal.mysql.lic.LicMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.crm.enums.ErrorCodeConstants.*;
import static cn.iocoder.yudao.module.crm.enums.LogRecordConstants.*;

/**
 * 授权lic管理 Service 实现类
 *
 * @author manbuzhiwu
 */
@Service
@Validated
public class LicServiceImpl implements LicService {

    @Resource
    private LicMapper licMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_LIC_TYPE, subType = CRM_LIC_CREATE_TYPE, bizNo = "{{#lic.id}}",
            success = CRM_LIC_CREATE_SUCCESS)
    public Long createLic(LicSaveReqVO createReqVO) {
        // 插入
        LicDO createLic = BeanUtils.toBean(createReqVO, LicDO.class);
        // 校验存在, ysn码一样的是同一个授权
        LicDO lic = licMapper.selectOne(LicDO::getYsn, createLic.getYsn());
        if(lic == null)
        {
            licMapper.insert(createLic);
        }else {
            createLic.setId(lic.getId());
            licMapper.updateById(createLic);
        }
        //  记录操作日志
        LogRecordContext.putVariable("lic", createLic);
        // 返回
        return createLic.getId();
    }

    @Override
    public void updateLic(LicSaveReqVO updateReqVO) {
        // 校验存在
        validateLicExists(updateReqVO.getId());
        // 更新
        LicDO updateObj = BeanUtils.toBean(updateReqVO, LicDO.class);
        licMapper.updateById(updateObj);
        LogRecordContext.putVariable("lic", updateObj);
    }

    @Override
    @LogRecord(type = CRM_LIC_TYPE, subType = CRM_LIC_DELETE_TYPE, bizNo = "{{#id}}",
            success = CRM_LIC_DELETE_SUCCESS)
    public void deleteLic(Long id) {
        // 校验存在
        LicDO licSaveReqVO =validateLicExists(id);
        // 删除
        licMapper.deleteById(id);
        // 记录操作日志上下文
        LogRecordContext.putVariable("lic", licSaveReqVO);
    }

    private LicDO validateLicExists(Long id) {
        LicDO licDO = licMapper.selectById(id);
        if (licDO == null) {
            throw exception(LIC_NOT_EXISTS);
        }
        return licDO;
    }

    @Override
    public LicDO getLic(Long id) {
        return licMapper.selectById(id);
    }

    @Override
    public PageResult<LicDetailDO> getLicPage(LicPageReqVO pageReqVO) {
      return licMapper.selectPageByBizName(pageReqVO);
    }

    @Override
    public PageResult<LicDO> exportLicPage(LicPageReqVO pageReqVO) {
        return licMapper.selectPage(pageReqVO);
    }

}
