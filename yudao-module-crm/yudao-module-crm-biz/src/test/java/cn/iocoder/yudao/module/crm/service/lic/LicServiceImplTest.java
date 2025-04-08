package cn.iocoder.yudao.module.crm.service.lic;

import cn.iocoder.yudao.module.crm.dal.dataobject.business.CrmBusinessDO;
import cn.iocoder.yudao.module.crm.dal.dataobject.lic.LicDetailDO;
import cn.iocoder.yudao.module.crm.dal.mysql.business.CrmBusinessMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import jakarta.annotation.Resource;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;

import cn.iocoder.yudao.module.crm.controller.admin.lic.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.lic.LicDO;
import cn.iocoder.yudao.module.crm.dal.mysql.lic.LicMapper;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

import jakarta.annotation.Resource;
import org.springframework.context.annotation.Import;
import java.util.*;
import java.time.LocalDateTime;

import static cn.hutool.core.util.RandomUtil.*;
import static cn.iocoder.yudao.module.crm.enums.ErrorCodeConstants.*;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.*;
import static cn.iocoder.yudao.framework.test.core.util.RandomUtils.*;
import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.*;
import static cn.iocoder.yudao.framework.common.util.object.ObjectUtils.*;
import static cn.iocoder.yudao.framework.common.util.date.DateUtils.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * {@link LicServiceImpl} 的单元测试类
 *
 * @author manbuzhiwu
 */
@Import(LicServiceImpl.class)
public class LicServiceImplTest extends BaseDbUnitTest {



    @Resource
    private LicServiceImpl licService;

    @Resource
    private LicMapper licMapper;

    @Resource
    private CrmBusinessMapper cbzMapper;

    @Test
    public void testCreateLic_success() {
        // 准备参数
        LicSaveReqVO createReqVO = randomPojo(LicSaveReqVO.class).setId(null);

        // 调用
        Long licId = licService.createLic(createReqVO);
        // 断言
        assertNotNull(licId);
        // 校验记录的属性是否正确
        LicDO lic = licMapper.selectById(licId);
        assertPojoEquals(createReqVO, lic, "id");
    }

    @Test
    public void testUpdateLic_success() {
        // mock 数据
        LicDO dbLic = randomPojo(LicDO.class);
        licMapper.insert(dbLic);// @Sql: 先插入出一条存在的数据
        // 准备参数
        LicSaveReqVO updateReqVO = randomPojo(LicSaveReqVO.class, o -> {
            o.setId(dbLic.getId()); // 设置更新的 ID
        });

        // 调用
        licService.updateLic(updateReqVO);
        // 校验是否更新正确
        LicDO lic = licMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, lic);
    }

    @Test
    public void testUpdateLic_notExists() {
        // 准备参数
        LicSaveReqVO updateReqVO = randomPojo(LicSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> licService.updateLic(updateReqVO), LIC_NOT_EXISTS);
    }

    @Test
    public void testDeleteLic_success() {
        // mock 数据
        LicDO dbLic = randomPojo(LicDO.class);
        licMapper.insert(dbLic);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbLic.getId();

        // 调用
        licService.deleteLic(id);
       // 校验数据不存在了
       assertNull(licMapper.selectById(id));
    }

    @Test
    public void testDeleteLic_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> licService.deleteLic(id), LIC_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetLicPage() {
       // mock 数据
       LicDO dbLic = randomPojo(LicDO.class, o -> { // 等会查询到
           o.setProductId(null);
           o.setName(null);
           o.setUser(null);
           o.setType(null);
           o.setInstall(null);
           o.setExpiry(null);
           o.setCreateTime(null);
           o.setYsn(null);
           o.setVersion(null);
           o.setCode(null);
       });
       licMapper.insert(dbLic);
       // 测试 productId 不匹配
       licMapper.insert(cloneIgnoreId(dbLic, o -> o.setProductId(null)));
       // 测试 name 不匹配
       licMapper.insert(cloneIgnoreId(dbLic, o -> o.setName(null)));
       // 测试 user 不匹配
       licMapper.insert(cloneIgnoreId(dbLic, o -> o.setUser(null)));
       // 测试 type 不匹配
       licMapper.insert(cloneIgnoreId(dbLic, o -> o.setType(null)));
       // 测试 install 不匹配
       licMapper.insert(cloneIgnoreId(dbLic, o -> o.setInstall(null)));
       // 测试 expiry 不匹配
       licMapper.insert(cloneIgnoreId(dbLic, o -> o.setExpiry(null)));
       // 测试 createTime 不匹配
       licMapper.insert(cloneIgnoreId(dbLic, o -> o.setCreateTime(null)));
       // 测试 ysn 不匹配
       licMapper.insert(cloneIgnoreId(dbLic, o -> o.setYsn(null)));
       // 测试 version 不匹配
       licMapper.insert(cloneIgnoreId(dbLic, o -> o.setVersion(null)));
       // 测试 code 不匹配
       licMapper.insert(cloneIgnoreId(dbLic, o -> o.setCode(null)));
       // 准备参数
       LicPageReqVO reqVO = new LicPageReqVO();
       reqVO.setProductId(null);
       reqVO.setName(null);
       reqVO.setUser(null);
       reqVO.setType(null);
       reqVO.setInstall(null);
       reqVO.setExpiry(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setYsn(null);
       reqVO.setVersion(null);
       reqVO.setCode(null);

       // 调用
       PageResult<LicDetailDO> pageResult = licService.getLicPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbLic, pageResult.getList().get(0));
    }


    @Test
    public void getLicPage_returnsCorrectPageResult() {
        // mock data
        LicDO dbLic = randomPojo(LicDO.class, o -> o.setBusinessId(1L));
        licMapper.insert(dbLic);
        // mock business data
        CrmBusinessDO dbBusiness = randomPojo(CrmBusinessDO.class, o -> o.setId(1L));
        // Assuming you have a business mapper to insert the business data
        cbzMapper.insert(dbBusiness);
        // prepare request
        LicPageReqVO reqVO = new LicPageReqVO();
        reqVO.setBusinessName("Test Business");

        // call
        PageResult<LicDetailDO> pageResult = licService.getLicPage(reqVO);

        // assert
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertEquals("Test Business", pageResult.getList().get(0).getBusinessName());
    }



}
