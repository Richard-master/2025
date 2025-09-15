/*
 Navicat Premium Data Transfer

 Source Server         : 本地MySQL
 Source Server Type    : MySQL
 Source Server Version : 80023 (8.0.23)
 Source Host           : localhost:3306
 Source Schema         : db_questionnaire_analysis_system

 Target Server Type    : MySQL
 Target Server Version : 80023 (8.0.23)
 File Encoding         : 65001

 Date: 20/04/2025 21:07:26
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for menu
-- ----------------------------
DROP TABLE IF EXISTS `menu`;
CREATE TABLE `menu`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `path` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `menu_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `menu_key` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `menu_url` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `parent_id` int NULL DEFAULT NULL,
  `menu_style` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'menu_style',
  `is_visible` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 9 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of menu
-- ----------------------------
INSERT INTO `menu` VALUES (1, '/user', '用户查询', '', '', NULL, 0, NULL, 'success');
INSERT INTO `menu` VALUES (2, '/user/add', '用户新增', '', '', NULL, 0, NULL, NULL);
INSERT INTO `menu` VALUES (3, '/user/delete', '用户删除', '', '', NULL, 0, NULL, NULL);
INSERT INTO `menu` VALUES (4, '/user/update', '用户修改', '', '', NULL, 0, NULL, NULL);
INSERT INTO `menu` VALUES (7, '/root', '根目录', '根目录', 'root', 'root', NULL, NULL, NULL);

-- ----------------------------
-- Table structure for questionnaire
-- ----------------------------
DROP TABLE IF EXISTS `questionnaire`;
CREATE TABLE `questionnaire`  (
  `questionnaire_id` int NOT NULL AUTO_INCREMENT COMMENT '问卷ID',
  `questionnaire_title` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '问卷标题',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  `questionnaire_images` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '问卷图片',
  `publisher` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '发布人',
  `questionnaire_type` int NULL DEFAULT NULL COMMENT '问卷类型',
  PRIMARY KEY (`questionnaire_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '问卷' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of questionnaire
-- ----------------------------
INSERT INTO `questionnaire` VALUES (1, '员工满意问卷调查', '2025-04-19 22:08:35', NULL, '', 'http://localhost:9999/uploads/16e9d6e8-f10b-412e-81c3-1abef7fc7bd9.jpg', '张三', 1);
INSERT INTO `questionnaire` VALUES (3, '消费市场调查问卷', '2025-04-10 14:36:25', NULL, '', 'http://localhost:9999/uploads/537e8f58-a9c7-4db8-b776-485298b975db.jpg', '张三', 1);
INSERT INTO `questionnaire` VALUES (4, '优秀员工评选投票', '2025-04-19 14:37:12', NULL, '', 'http://localhost:9999/uploads/1a7e7e72-603c-4786-8ae5-c400d439669e.jpg', '张三', 2);

-- ----------------------------
-- Table structure for questionnaire_classification
-- ----------------------------
DROP TABLE IF EXISTS `questionnaire_classification`;
CREATE TABLE `questionnaire_classification`  (
  `classification_id` int NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `classification_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '分类名称',
  `category_cover` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '分类封面',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  PRIMARY KEY (`classification_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '问卷分类' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of questionnaire_classification
-- ----------------------------
INSERT INTO `questionnaire_classification` VALUES (1, '满意度调查', '', '2025-04-19 21:18:55', NULL, '');
INSERT INTO `questionnaire_classification` VALUES (2, '评选投票', '', '2025-04-19 13:19:15', NULL, '');

-- ----------------------------
-- Table structure for questionnaire_questions
-- ----------------------------
DROP TABLE IF EXISTS `questionnaire_questions`;
CREATE TABLE `questionnaire_questions`  (
  `problem_id` int NOT NULL AUTO_INCREMENT COMMENT '问题ID',
  `question_title` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '问题标题',
  `problem_type` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '问题类型',
  `questionnaire_id` int NULL DEFAULT NULL COMMENT '问卷ID',
  `answer_options` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '答案选项',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  `option_count` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '答案个数',
  PRIMARY KEY (`problem_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '问卷问题' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of questionnaire_questions
-- ----------------------------
INSERT INTO `questionnaire_questions` VALUES (2, '您进入公司多长时间了?', '单选', 1, '[\"1年\",\"2年\",\"3年\"]', NULL, NULL, '', '3');
INSERT INTO `questionnaire_questions` VALUES (3, '您认为工作最重要的是？', '单选', 1, '[\"薪资报酬\",\"工作环境\",\"个人能力\",\"同事关系\"]', '2025-04-16 14:40:17', NULL, '', '4');

-- ----------------------------
-- Table structure for role
-- ----------------------------
DROP TABLE IF EXISTS `role`;
CREATE TABLE `role`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `role_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `role_key` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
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
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `password` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
  `username` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户名',
  `status` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'success' COMMENT '状态',
  `email` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `age` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '年龄',
  `phone` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电话',
  `sex` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '性别',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `UK_sb8bbouer5wak8vyiiy4pf2bx`(`username`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 21 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (12, '$2a$10$k1f4HEjdJVsM28ENHIac8.EC1sewQ63exsIU1FTM0GhFKCGAe680m', '123456', 'success', NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (7, '$2a$10$7gvdFnOxXCeFfDyLPV7CN.83ybrSrbeQBvO4iV0HoRDUYHNTMlgDS', 'admin', 'success', NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (6, 'user', 'user', 'success', '11111', '66', '2222222', '女');
INSERT INTO `user` VALUES (9, '$2a$10$0DnpN2I3xfjrxRUVEWhhKO14I8rrsCpaZmbYjki14I2wJX5blPnVm', 'yonghu', 'success', NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (16, 'admin123', 'admin123', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (18, '123456', '1234567', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (19, '1234567', '12345678', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (20, '123456', '123456789', NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for user_feedback
-- ----------------------------
DROP TABLE IF EXISTS `user_feedback`;
CREATE TABLE `user_feedback`  (
  `feedback_id` int NOT NULL AUTO_INCREMENT COMMENT '反馈ID',
  `feedback_to_users` int NULL DEFAULT NULL COMMENT '反馈用户',
  `feedback_questionnaire` int NULL DEFAULT NULL COMMENT '反馈问卷',
  `user_suggestion` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户建议',
  `user_rating` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户评分',
  `processing_status` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '处理状态',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  PRIMARY KEY (`feedback_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户反馈' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_feedback
-- ----------------------------
INSERT INTO `user_feedback` VALUES (1, 12, 1, '华而不实', '5', '拒绝处理', '2025-04-20 17:47:36', NULL, NULL);
INSERT INTO `user_feedback` VALUES (4, 6, 3, '多发工资', '4', '已处理', '2025-04-20 03:20:03', NULL, NULL);

-- ----------------------------
-- Table structure for user_response
-- ----------------------------
DROP TABLE IF EXISTS `user_response`;
CREATE TABLE `user_response`  (
  `answer_id` int NOT NULL AUTO_INCREMENT COMMENT '回答ID',
  `answer_users` int NULL DEFAULT NULL COMMENT '回答用户',
  `answer_the_questionnaire` int NULL DEFAULT NULL COMMENT '回答问卷',
  `answer_questions` int NULL DEFAULT NULL COMMENT '回答问题',
  `answer_content` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '回答内容',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  PRIMARY KEY (`answer_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户回答' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_response
-- ----------------------------
INSERT INTO `user_response` VALUES (2, 6, 1, 3, '薪资报酬', '2025-04-20 02:37:27', NULL, NULL);
INSERT INTO `user_response` VALUES (3, 6, 1, 2, '2年', '2025-04-20 02:37:27', NULL, NULL);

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

SET FOREIGN_KEY_CHECKS = 1;
