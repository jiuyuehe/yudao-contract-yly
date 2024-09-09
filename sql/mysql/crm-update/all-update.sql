/*
 Navicat Premium Data Transfer

 Source Server         : local
 Source Server Type    : MySQL
 Source Server Version : 80032
 Source Host           : localhost:3306
 Source Schema         : yudao-crm-lic

 Target Server Type    : MySQL
 Target Server Version : 80032
 File Encoding         : 65001

 Date: 18/07/2024 11:55:34
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for crm_lic
-- ----------------------------
DROP TABLE IF EXISTS `crm_lic`;
CREATE TABLE `crm_lic` (
                           `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号,主键自增',
                           `name` varchar(128) NOT NULL COMMENT '客户名称',
                           `product_id` bigint DEFAULT NULL COMMENT '产品id',
                           `user` int NOT NULL COMMENT '授权用户数',
                           `type` int NOT NULL COMMENT '授权类型',
                           `install` datetime NOT NULL COMMENT '安装时间',
                           `expiry` datetime NOT NULL COMMENT '过期时间',
                           `creator` varchar(64) DEFAULT NULL,
                           `create_time` datetime NOT NULL,
                           `update_time` datetime NOT NULL,
                           `updater` varchar(64) DEFAULT NULL,
                           `remark` varchar(255) NOT NULL,
                           `deleted` bit(1) NOT NULL COMMENT '删除状态',
                           `ysn` text COMMENT '授权编号',
                           `vip` bit(1) NOT NULL COMMENT '是否vip',
                           `vip_expiry` datetime DEFAULT NULL COMMENT 'vip到期时间',
                           `status` bit(1) DEFAULT NULL COMMENT '状态\n',
                           `version` varchar(64) DEFAULT NULL COMMENT '授权版本',
                           `code` text NOT NULL COMMENT '授权码',
                           `tenant_id` bigint DEFAULT NULL COMMENT '租户id',
                           PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

SET FOREIGN_KEY_CHECKS = 1;


INSERT INTO `yudao-crm-lic`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES (2758, '授权管理', '', 2, 2, 2397, 'lic', 'ep:avatar', 'crm/lic/index', 'CrmLic', 0, b'1', b'1', b'1', '1', '2024-07-18 12:04:30', '1', '2024-07-18 12:04:30', b'0');
INSERT INTO `yudao-crm-lic`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES (2759, '查询', 'crm:lic:query', 3, 0, 2758, '', '', '', '', 0, b'1', b'1', b'1', '1', '2024-07-19 11:44:56', '1', '2024-07-19 11:48:05', b'0');
INSERT INTO `yudao-crm-lic`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES (2760, '新增', 'crm:lic:create', 3, 1, 2758, '', '', '', '', 0, b'1', b'1', b'1', '1', '2024-07-19 11:45:26', '1', '2024-07-19 11:48:13', b'0');
INSERT INTO `yudao-crm-lic`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES (2761, '更新', 'crm:lic:update', 3, 2, 2758, '', '', '', '', 0, b'1', b'1', b'1', '1', '2024-07-19 11:45:46', '1', '2024-07-19 11:48:29', b'0');
INSERT INTO `yudao-crm-lic`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES (2762, '删除', 'crm:lic:delete', 3, 1, 2758, '', '', '', '', 0, b'1', b'1', b'1', '1', '2024-07-19 11:46:08', '1', '2024-07-19 11:48:23', b'0');



INSERT INTO `yudao-crm-lic`.`system_dict_type` (`id`, `name`, `type`, `status`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `deleted_time`) VALUES (621, '授权类型', 'crm_lic_type', 0, '', '1', '2024-07-18 11:56:48', '1', '2024-07-18 11:56:48', b'0', '1970-01-01 00:00:00');
INSERT INTO `yudao-crm-lic`.`system_dict_type` (`id`, `name`, `type`, `status`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `deleted_time`) VALUES (622, '授权状态', 'crm_lic_status', 0, '', '1', '2024-07-18 11:56:59', '1', '2024-07-18 11:56:59', b'0', '1970-01-01 00:00:00');
INSERT INTO `yudao-crm-lic`.`system_dict_type` (`id`, `name`, `type`, `status`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `deleted_time`) VALUES (623, '授权版本', 'crm_lic_version', 0, '', '1', '2024-07-18 11:57:20', '1', '2024-07-18 03:58:26', b'0', '2024-07-18 11:57:27');


INSERT INTO `yudao-crm-lic`.`system_dict_data` (`id`, `sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES (1539, 0, '文档云V4.8及以上', 'cv48', 'crm_lic_version', 0, '', '', '', '1', '2024-07-18 12:06:25', '1', '2024-07-18 12:06:25', b'0');
INSERT INTO `yudao-crm-lic`.`system_dict_data` (`id`, `sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES (1540, 0, '飞天云V6.0', 'fv60', 'crm_lic_version', 0, '', '', '', '1', '2024-07-18 12:06:46', '1', '2024-07-18 12:06:46', b'0');
INSERT INTO `yudao-crm-lic`.`system_dict_data` (`id`, `sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES (1541, 0, '账号数', '0', 'crm_lic_type', 0, '', '', '', '1', '2024-07-19 14:47:58', '1', '2024-07-19 14:47:58', b'0');
INSERT INTO `yudao-crm-lic`.`system_dict_data` (`id`, `sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES (1542, 1, '并发数', '1', 'crm_lic_type', 0, '', '', '', '1', '2024-07-19 14:48:09', '1', '2024-07-19 14:48:09', b'0');


SET FOREIGN_KEY_CHECKS = 0;

ALTER TABLE `crm_receivable`
    ADD COLUMN `invoice_issued` BIT(1) NOT NULL DEFAULT b'0' COMMENT '发票是否开具';
ALTER TABLE `crm_receivable_plan`
    ADD COLUMN `invoice_issued` BIT(1) NOT NULL DEFAULT b'0' COMMENT '发票是否开具';

ALTER TABLE crm_contract ADD COLUMN is_paid_off BOOLEAN DEFAULT FALSE;
ALTER TABLE crm_contract ADD COLUMN contract_type INT DEFAULT 1;

SET FOREIGN_KEY_CHECKS = 1;
