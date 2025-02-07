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

ALTER TABLE `crm_receivable`
    ADD COLUMN `invoice_issued` BIT(1) NOT NULL DEFAULT b'0' COMMENT '发票是否开具';
ALTER TABLE `crm_receivable_plan`
    ADD COLUMN `invoice_issued` BIT(1) NOT NULL DEFAULT b'0' COMMENT '发票是否开具';

ALTER TABLE crm_contract ADD COLUMN is_paid_off BOOLEAN DEFAULT FALSE;
ALTER TABLE crm_contract ADD COLUMN contract_type INT DEFAULT 1;


SET FOREIGN_KEY_CHECKS = 1;
