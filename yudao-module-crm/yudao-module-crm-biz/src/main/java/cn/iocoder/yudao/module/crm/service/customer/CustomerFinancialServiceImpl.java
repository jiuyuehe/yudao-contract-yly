package cn.iocoder.yudao.module.crm.service.customer;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.crm.controller.admin.contract.vo.contract.CrmContractPageReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.customer.vo.customer.CrmCustomerFinancialSummaryRespVO;
import cn.iocoder.yudao.module.crm.controller.admin.receivable.vo.receivable.CrmReceivablePageReqVO;
import cn.iocoder.yudao.module.crm.dal.dataobject.contract.CrmContractDO;
import cn.iocoder.yudao.module.crm.dal.dataobject.receivable.CrmReceivableDO;
import cn.iocoder.yudao.module.crm.service.contract.CrmContractService;
import cn.iocoder.yudao.module.crm.service.receivable.CrmReceivableService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author : jiuyuehe in Administrator
 * 2024/8/12 14:18
 * @description :
 **/
@Service
@Validated
@Slf4j
public class CustomerFinancialServiceImpl implements CustomerFinancialService{

    @Resource
    private CrmContractService contractService;
    @Resource
    private CrmReceivableService receivableService;

    @Override
    public CrmCustomerFinancialSummaryRespVO getCustomerFinancialSummary(Long customerId) {
        CrmCustomerFinancialSummaryRespVO summary = new CrmCustomerFinancialSummaryRespVO();

        // 1. 创建请求对象，并设置客户ID
        CrmContractPageReqVO pageReqVO = new CrmContractPageReqVO();
        pageReqVO.setCustomerId(customerId);
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE); // 设置不分页，获取所有合同

        // 2. 获取客户的所有合同
        PageResult<CrmContractDO> contractPageResult = contractService.getContractPageByCustomerId(pageReqVO);
        List<CrmContractDO> contracts = contractPageResult.getList();
        summary.setTotalContracts((long) contracts.size());

        // 3. 计算合同的总金额
        BigDecimal totalContractAmount = contracts.stream()
                .map(CrmContractDO::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        summary.setTotalContractAmount(totalContractAmount);

        // 4. 创建收款请求对象，并设置客户ID
        CrmReceivablePageReqVO receivablePageReqVO = new CrmReceivablePageReqVO();
        receivablePageReqVO.setCustomerId(customerId);
        receivablePageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE); // 设置不分页，获取所有收款记录

        // 5. 获取客户的所有收款记录
        PageResult<CrmReceivableDO> receivablePageResult = receivableService.getReceivablePageByCustomerId(receivablePageReqVO);
        List<CrmReceivableDO> receivables = receivablePageResult.getList();

        // 6. 计算总收款金额
        BigDecimal totalReceivable = receivables.stream()
                .map(CrmReceivableDO::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        summary.setTotalReceivable(totalReceivable);

        // 7. 计算未收款金额
        BigDecimal totalUnpaid = totalContractAmount.subtract(totalReceivable);
        summary.setTotalUnpaid(totalUnpaid);

        // 8. 计算总开票金额
        BigDecimal totalInvoiced = receivables.stream()
                .filter(CrmReceivableDO::getInvoiceIssued)
                .map(CrmReceivableDO::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        summary.setTotalInvoiced(totalInvoiced);

        // 9. 计算未开票金额
        BigDecimal totalUninvoiced = totalContractAmount.subtract(totalInvoiced);
        summary.setTotalUninvoiced(totalUninvoiced);


        return summary;
    }
}
