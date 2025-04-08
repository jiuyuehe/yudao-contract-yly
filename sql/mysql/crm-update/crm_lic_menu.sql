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


INSERT INTO `yly-crm-lic-202504`.`system_menu` (`name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES ('授权管理', '', 2, 2, 2397, 'lic', 'ep:avatar', 'crm/lic/index', 'CrmLic', 0, b'1', b'1', b'1', '1', '2024-07-18 12:04:30', '1', '2024-07-18 12:04:30', b'0');
-- 按钮父菜单ID
-- 暂时只支持 MySQL。如果你是 Oracle、PostgreSQL、SQLServer 的话，需要手动修改 @parentId 的部分的代码
SELECT @parentId := LAST_INSERT_ID();

INSERT INTO `yly-crm-lic-202504`.`system_menu` (`name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES ('查询', 'crm:lic:query', 3, 0, @parentId, '', '', '', '', 0, b'1', b'1', b'1', '1', '2024-07-19 11:44:56', '1', '2024-07-19 11:48:05', b'0');
INSERT INTO `yly-crm-lic-202504`.`system_menu` (`name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES ('新增', 'crm:lic:create', 3, 1, @parentId, '', '', '', '', 0, b'1', b'1', b'1', '1', '2024-07-19 11:45:26', '1', '2024-07-19 11:48:13', b'0');
INSERT INTO `yly-crm-lic-202504`.`system_menu` (`name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES ('更新', 'crm:lic:update', 3, 2, @parentId, '', '', '', '', 0, b'1', b'1', b'1', '1', '2024-07-19 11:45:46', '1', '2024-07-19 11:48:29', b'0');
INSERT INTO `yly-crm-lic-202504`.`system_menu` (`name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES ('删除', 'crm:lic:delete', 3, 1, @parentId, '', '', '', '', 0, b'1', b'1', b'1', '1', '2024-07-19 11:46:08', '1', '2024-07-19 11:48:23', b'0');



INSERT INTO `yly-crm-lic-202504`.`system_dict_type` (`name`, `type`, `status`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `deleted_time`) VALUES ('授权类型', 'crm_lic_type', 0, '', '1', '2024-07-18 11:56:48', '1', '2024-07-18 11:56:48', b'0', '1970-01-01 00:00:00');
INSERT INTO `yly-crm-lic-202504`.`system_dict_type` (`name`, `type`, `status`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `deleted_time`) VALUES ('授权状态', 'crm_lic_status', 0, '', '1', '2024-07-18 11:56:59', '1', '2024-07-18 11:56:59', b'0', '1970-01-01 00:00:00');
INSERT INTO `yly-crm-lic-202504`.`system_dict_type` (`name`, `type`, `status`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `deleted_time`) VALUES ('授权版本', 'crm_lic_version', 0, '', '1', '2024-07-18 11:57:20', '1', '2024-07-18 03:58:26', b'0', '2024-07-18 11:57:27');

INSERT INTO `yly-crm-lic-202504`.`system_dict_data` (`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES (0, '文档云V4.8及以上', 'cv48', 'crm_lic_version', 0, '', '', '', '1', '2024-07-18 12:06:25', '1', '2024-07-18 12:06:25', b'0');
INSERT INTO `yly-crm-lic-202504`.`system_dict_data` (`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES (0, '飞天云V6.0', 'fv60', 'crm_lic_version', 0, '', '', '', '1', '2024-07-18 12:06:46', '1', '2024-07-18 12:06:46', b'0');
INSERT INTO `yly-crm-lic-202504`.`system_dict_data` (`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES (0, '账号数', '0', 'crm_lic_type', 0, '', '', '', '1', '2024-07-19 14:47:58', '1', '2024-07-19 14:47:58', b'0');
INSERT INTO `yly-crm-lic-202504`.`system_dict_data` (`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES (1, '并发数', '1', 'crm_lic_type', 0, '', '', '', '1', '2024-07-19 14:48:09', '1', '2024-07-19 14:48:09', b'0');
