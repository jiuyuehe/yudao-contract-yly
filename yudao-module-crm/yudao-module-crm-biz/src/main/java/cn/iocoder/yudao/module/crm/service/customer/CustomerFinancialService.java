package cn.iocoder.yudao.module.crm.service.customer;

import cn.iocoder.yudao.module.crm.controller.admin.customer.vo.customer.CrmCustomerFinancialSummaryRespVO;

/**
 * @author : jiuyuehe in Administrator
 * 2024/8/12 14:14
 * @description :统计客户往来费用与合同
 **/
public interface CustomerFinancialService {

    CrmCustomerFinancialSummaryRespVO getCustomerFinancialSummary(Long customerId);
}
