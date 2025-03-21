CREATE TABLE `crm_customer_certification`  (    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
                                               `customer_id` int NULL DEFAULT NULL COMMENT '客户ID',
                                               `cooperation_type` bigint NULL DEFAULT NULL COMMENT '合作级别',
                                               `cooperation_area_id` bigint NULL DEFAULT NULL COMMENT '合作地区id',
                                               `cooperation_start_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '合作开始时间',
                                               `cooperation_end_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '合作结束时间',
                                               `core_contact_id` bigint NULL DEFAULT NULL COMMENT '联系人ID',
                                               `cooperation_contract_attachment` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '合作合同',
                                               `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
                                               `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                               `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
                                               `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                                               `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
                                               `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
                                               PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 71 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'CRM 合作伙伴认证' ROW_FORMAT = DYNAMIC;


-- 菜单 SQL
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status, component_name
)
VALUES (
           'CRM 合作伙伴认证管理', '', 2, 0, 2391,
           'customer-certification', '', 'crm/customercertification/index', 0, 'CustomerCertification'
       );

-- 按钮父菜单ID
-- 暂时只支持 MySQL。如果你是 Oracle、PostgreSQL、SQLServer 的话，需要手动修改 @parentId 的部分的代码
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           'CRM 合作伙伴认证查询', 'crm:customer-certification:query', 3, 1, @parentId,
           '', '', '', 0
       );
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           'CRM 合作伙伴认证创建', 'crm:customer-certification:create', 3, 2, @parentId,
           '', '', '', 0
       );
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           'CRM 合作伙伴认证更新', 'crm:customer-certification:update', 3, 3, @parentId,
           '', '', '', 0
       );
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           'CRM 合作伙伴认证删除', 'crm:customer-certification:delete', 3, 4, @parentId,
           '', '', '', 0
       );
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
           'CRM 合作伙伴认证导出', 'crm:customer-certification:export', 3, 5, @parentId,
           '', '', '', 0
       );