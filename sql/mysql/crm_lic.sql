/*
 Navicat Premium Data Transfer

 Source Server         : local
 Source Server Type    : MySQL
 Source Server Version : 80032
 Source Host           : localhost:3306
 Source Schema         : ruoyi-vue-pro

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
