/*
 Navicat Premium Data Transfer

 Source Server         : 本地MySQL
 Source Server Type    : MySQL
 Source Server Version : 80023 (8.0.23)
 Source Host           : localhost:3306
 Source Schema         : db_vaccination_system

 Target Server Type    : MySQL
 Target Server Version : 80023 (8.0.23)
 File Encoding         : 65001

 Date: 15/04/2025 21:44:03
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for menu
-- ----------------------------
DROP TABLE IF EXISTS `menu`;
CREATE TABLE `menu`  (
  `menu_id` bigint NOT NULL AUTO_INCREMENT,
  `path` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `menu_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `menu_key` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `menu_url` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `parent_id` int NULL DEFAULT NULL,
  `menu_style` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `is_visible` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 7 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of menu
-- ----------------------------
INSERT INTO `menu` VALUES (1, '/User.vue', '用户查询', '', '/user', NULL, NULL, NULL, NULL);
INSERT INTO `menu` VALUES (2, '/user/add', '用户新增', '', '/user/add', NULL, NULL, NULL, NULL);
INSERT INTO `menu` VALUES (3, '/user/delete', '用户删除', '', '/user/delete', NULL, NULL, NULL, NULL);
INSERT INTO `menu` VALUES (4, '/user/update', '用户修改', '', '/user/update', NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for role
-- ----------------------------
DROP TABLE IF EXISTS `role`;
CREATE TABLE `role`  (
  `role_id` bigint NOT NULL AUTO_INCREMENT,
  `role_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `role_key` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`role_id`) USING BTREE,
  UNIQUE INDEX `UK_iubw515ff0ugtm28p8g3myt0h`(`role_name`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 9 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of role
-- ----------------------------
INSERT INTO `role` VALUES (1, '管理员', '', NULL);
INSERT INTO `role` VALUES (2, '普通角色', '', NULL);

-- ----------------------------
-- Table structure for role_menu
-- ----------------------------
DROP TABLE IF EXISTS `role_menu`;
CREATE TABLE `role_menu`  (
  `role_id` bigint NOT NULL,
  `menu_id` bigint NOT NULL,
  PRIMARY KEY (`role_id`, `menu_id`) USING BTREE,
  INDEX `FKpqv80xdrcdaa2m6x6r5uv6t2m`(`menu_id`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = FIXED;

-- ----------------------------
-- Records of role_menu
-- ----------------------------
INSERT INTO `role_menu` VALUES (1, 2);
INSERT INTO `role_menu` VALUES (2, 1);
INSERT INTO `role_menu` VALUES (2, 2);
INSERT INTO `role_menu` VALUES (8, 1);
INSERT INTO `role_menu` VALUES (8, 2);

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `password` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `username` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `status` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `real_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `id_card` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '身份证',
  `phone` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `email` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `UK_sb8bbouer5wak8vyiiy4pf2bx`(`username`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 35 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (12, '12345', '12345', 'success', NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (7, 'admin', 'admin', 'success', NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (6, '$2a$10$L1hY2somjCzT/hLwwN2pKeeLaxLa3OIbfrjvGQFuyVt2HtH3xltqC', 'user', 'success', NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (9, '$2a$10$0DnpN2I3xfjrxRUVEWhhKO14I8rrsCpaZmbYjki14I2wJX5blPnVm', 'yonghu', 'success', NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (30, '', '11111', 'success', NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (31, '', '111111', 'false', NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (32, '111111', '111111111', 'success', '111', '321213198810089999', '15051941176', NULL);
INSERT INTO `user` VALUES (33, '111111', 'user123', 'success', '111', '321213198810089999', '18862833701', NULL);
INSERT INTO `user` VALUES (34, 'user1234', 'user1234', 'success', '张三', '321213198810089999', '18862833701', 'hc4zcw3wqn@hotmail.com');

-- ----------------------------
-- Table structure for user_role
-- ----------------------------
DROP TABLE IF EXISTS `user_role`;
CREATE TABLE `user_role`  (
  `user_id` bigint NOT NULL,
  `role_id` bigint NOT NULL,
  PRIMARY KEY (`user_id`, `role_id`) USING BTREE,
  INDEX `FKrhfovtciq1l558cw6udg0h0d3`(`role_id`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = FIXED;

-- ----------------------------
-- Records of user_role
-- ----------------------------
INSERT INTO `user_role` VALUES (1, 1);
INSERT INTO `user_role` VALUES (6, 1);
INSERT INTO `user_role` VALUES (7, 1);
INSERT INTO `user_role` VALUES (7, 2);
INSERT INTO `user_role` VALUES (9, 2);
INSERT INTO `user_role` VALUES (12, 1);
INSERT INTO `user_role` VALUES (30, 1);
INSERT INTO `user_role` VALUES (31, 1);
INSERT INTO `user_role` VALUES (31, 2);

-- ----------------------------
-- Table structure for vaccination_registration
-- ----------------------------
DROP TABLE IF EXISTS `vaccination_registration`;
CREATE TABLE `vaccination_registration`  (
  `registration_id` int NOT NULL AUTO_INCREMENT COMMENT '登记ID',
  `vaccination_number` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '接种单号',
  `schedule_a_vaccine_appointment` int NULL DEFAULT NULL COMMENT '预约疫苗',
  `full_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `cellphone_number` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `vaccination_time` datetime NULL DEFAULT NULL COMMENT '接种时间',
  `next_vaccination_time` datetime NULL DEFAULT NULL COMMENT '下次接种时间',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  `id_card` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '身份证',
  `site` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '接种地点',
  PRIMARY KEY (`registration_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '接种登记' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of vaccination_registration
-- ----------------------------
INSERT INTO `vaccination_registration` VALUES (2, '124123123123', 2, '张三', '14987656789', '2025-04-08 11:38:21', '2025-04-08 11:39:56', NULL, NULL, NULL, '3213123131314121', '2');

-- ----------------------------
-- Table structure for vaccine_appointment
-- ----------------------------
DROP TABLE IF EXISTS `vaccine_appointment`;
CREATE TABLE `vaccine_appointment`  (
  `appointment_number` int NOT NULL AUTO_INCREMENT COMMENT '预约编号',
  `reservation_site` int NULL DEFAULT NULL COMMENT '预约站点',
  `schedule_a_vaccine_appointment` int NULL DEFAULT NULL COMMENT '预约疫苗',
  `full_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `id_card` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '身份证',
  `cellphone_number` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `appointment_user` int NULL DEFAULT NULL COMMENT '预约用户',
  `time_of_appointment` datetime NULL DEFAULT NULL COMMENT '预约时间',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  PRIMARY KEY (`appointment_number`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '疫苗预约' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of vaccine_appointment
-- ----------------------------
INSERT INTO `vaccine_appointment` VALUES (3, 2, 1, '张三', '328909198901112242', '15100900021', 7, '2025-03-11 11:50:39', NULL, NULL, NULL);
INSERT INTO `vaccine_appointment` VALUES (4, 2, 1, '123', '321213198810089999', '1', 34, '2025-04-13 13:35:19', NULL, NULL, NULL);
INSERT INTO `vaccine_appointment` VALUES (5, 2, 1, '1', '321213198810089999', '1', 34, '2025-04-14 13:36:30', NULL, NULL, NULL);
INSERT INTO `vaccine_appointment` VALUES (6, 4, 1, '123', '321213198810089999', '1', 34, '2025-04-15 13:37:20', NULL, NULL, NULL);
INSERT INTO `vaccine_appointment` VALUES (7, 4, 1, '123', '321213198810089999', '1', 34, '2025-04-16 13:38:19', NULL, NULL, NULL);
INSERT INTO `vaccine_appointment` VALUES (8, 4, 2, '123', '321213198810089999', '1', 34, '2025-04-16 13:39:01', NULL, NULL, NULL);
INSERT INTO `vaccine_appointment` VALUES (9, 4, 1, '123', '321213198810089999', '1', 34, '2025-04-17 13:40:40', NULL, NULL, NULL);

-- ----------------------------
-- Table structure for vaccine_information
-- ----------------------------
DROP TABLE IF EXISTS `vaccine_information`;
CREATE TABLE `vaccine_information`  (
  `news_id` int NOT NULL AUTO_INCREMENT COMMENT '资讯ID',
  `news_title` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '资讯标题',
  `news_cover` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '资讯封面',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  `publisher` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '发布人',
  `information_content` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '资讯内容',
  `information_tags` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '资讯标签',
  PRIMARY KEY (`news_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '疫苗资讯' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of vaccine_information
-- ----------------------------
INSERT INTO `vaccine_information` VALUES (1, '国际最新医学研究称，带状疱疹疫苗或可降低痴呆症风险', 'http://localhost:9999/uploads/db5d31dd-3ba4-47bc-9dd8-4a6b43bcf039.jpg', NULL, NULL, '', '管理员', '中新网北京4月5日电 (记者 孙自法)国际知名学术期刊《自然》最新发表一篇医学论文称，一项针对英国威尔士人群的大规模研究指出，带状疱疹疫苗能在7年里将痴呆症新增诊断病例的概率降低约1/5，显示带状疱疹疫苗或是预防或延缓痴呆症的一个成本效益不错的策略。 不过，研究人员也提醒，后续仍需开展进一步研究确定观察到的效应是否确实为因果效应，并理解保护是如何形成的。 该论文介绍，近期研究发现疱疹病毒感染与痴呆症(包括阿尔茨海默症)发病风险上升之间的关联，并提出疫苗接种是否具有保护效果的疑问。不过，测试这个假说很难，需要大规模、匹配的疫苗受试者和对照个体，以及很长的随访期。', '新闻');

-- ----------------------------
-- Table structure for vaccine_inventory
-- ----------------------------
DROP TABLE IF EXISTS `vaccine_inventory`;
CREATE TABLE `vaccine_inventory`  (
  `inventory_id` int NOT NULL AUTO_INCREMENT COMMENT '库存ID',
  `vaccines` int NULL DEFAULT NULL COMMENT '疫苗',
  `site` int NULL DEFAULT NULL COMMENT '站点',
  `stock` int NULL DEFAULT NULL COMMENT '库存',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  PRIMARY KEY (`inventory_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '疫苗库存' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of vaccine_inventory
-- ----------------------------
INSERT INTO `vaccine_inventory` VALUES (2, 1, 2, 10, NULL, NULL, '');

-- ----------------------------
-- Table structure for vaccine_station
-- ----------------------------
DROP TABLE IF EXISTS `vaccine_station`;
CREATE TABLE `vaccine_station`  (
  `site_id` int NOT NULL AUTO_INCREMENT COMMENT '站点ID',
  `site_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '站点名称',
  `site_location` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '站点位置',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  `contact_number` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '联系电话',
  `business_hours` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '营业时间',
  PRIMARY KEY (`site_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '疫苗站点' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of vaccine_station
-- ----------------------------
INSERT INTO `vaccine_station` VALUES (2, '市中心医院门诊部一楼', '市中心医院门诊部一楼', NULL, NULL, '', '0571-88888888', '周一至周五 8:30-17:00');
INSERT INTO `vaccine_station` VALUES (4, '社区卫生服务中心预防接种点', '和平社区卫生服务中心', NULL, NULL, '', '0571-66666666', '周一至周五 9:00-16:00');
INSERT INTO `vaccine_station` VALUES (5, '妇幼保健院预防接种门诊', '市妇幼保健院一楼东侧', NULL, NULL, '', '0571-77777777', '周一至周日 8:00-17:30');

-- ----------------------------
-- Table structure for vaccines
-- ----------------------------
DROP TABLE IF EXISTS `vaccines`;
CREATE TABLE `vaccines`  (
  `vaccine_id` int NOT NULL AUTO_INCREMENT COMMENT '疫苗ID',
  `vaccine_number` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '疫苗编号',
  `vaccine_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '疫苗名称',
  `types_of_vaccines` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '疫苗种类',
  `site_name` int NULL DEFAULT NULL COMMENT '站点名称',
  `picture` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片',
  `date_of_manufacture` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生产日期',
  `needle_count` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '针数',
  `quality_guarantee_period` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '保质期',
  `manufacturer` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生产厂商',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  PRIMARY KEY (`vaccine_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '疫苗' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of vaccines
-- ----------------------------
INSERT INTO `vaccines` VALUES (1, '123141231', '新冠疫苗', '甲类', 2, 'http://localhost:9999/uploads/d6625c60-1b5e-4519-82cf-1d735d2454e8.jpg', '2025-04-08T05:14:42.258Z', '3', '36个月', '北京科兴', NULL, NULL, NULL);
INSERT INTO `vaccines` VALUES (2, '112313123', '乙肝疫苗', '甲类', 4, 'http://localhost:9999/uploads/f0634c65-be34-4b2c-89b1-e823958bc3f5.jpg', '2025-04-08T05:14:50.292Z', '1', '12个月', '北京生物', NULL, NULL, NULL);

SET FOREIGN_KEY_CHECKS = 1;
