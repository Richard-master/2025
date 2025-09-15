/*
 Navicat Premium Data Transfer

 Source Server         : 本地MySQL
 Source Server Type    : MySQL
 Source Server Version : 80023 (8.0.23)
 Source Host           : localhost:3306
 Source Schema         : db_civil_servant_question_bank_system

 Target Server Type    : MySQL
 Target Server Version : 80023 (8.0.23)
 File Encoding         : 65001

 Date: 27/10/2024 23:52:45
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for exam_question
-- ----------------------------
DROP TABLE IF EXISTS `exam_question`;
CREATE TABLE `exam_question`  (
  `exam_id` bigint NOT NULL,
  `question_id` bigint NOT NULL,
  PRIMARY KEY (`exam_id`, `question_id`) USING BTREE,
  INDEX `FKhnksbqbc8ij10xtsvh8yf2ihe`(`question_id`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Fixed;

-- ----------------------------
-- Records of exam_question
-- ----------------------------
INSERT INTO `exam_question` VALUES (1, 1);
INSERT INTO `exam_question` VALUES (1, 2);
INSERT INTO `exam_question` VALUES (1, 3);
INSERT INTO `exam_question` VALUES (1, 4);
INSERT INTO `exam_question` VALUES (1, 5);

-- ----------------------------
-- Table structure for menu
-- ----------------------------
DROP TABLE IF EXISTS `menu`;
CREATE TABLE `menu`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `path` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `menu_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `menu_key` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `menu_style` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `parent_id` bigint NULL DEFAULT 0,
  `is_visible` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 12 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of menu
-- ----------------------------
INSERT INTO `menu` VALUES (1, '', '系统管理', '/system', '目录', 0, 'success');
INSERT INTO `menu` VALUES (2, 'user/UserManagement', '用户管理', '/users', '菜单', 1, 'success');
INSERT INTO `menu` VALUES (3, 'role/RoleManagement', '角色管理', '/roles', '菜单', 1, 'success');
INSERT INTO `menu` VALUES (4, 'menu/MenuManagement', '菜单管理', '/menus', '菜单', 1, 'success');
INSERT INTO `menu` VALUES (7, 'sysknowledge/SysKnowledgeManagement', '知识点管理', '/knowledge', '菜单', 0, 'success');
INSERT INTO `menu` VALUES (8, 'sysquestion/SysQuestionManagement', '题目管理', '/question', '菜单', 0, 'success');
INSERT INTO `menu` VALUES (9, 'sysexam/SysExamManagement', '试卷管理', '/exam', '菜单', 0, 'success');
INSERT INTO `menu` VALUES (10, 'DoExam', '试卷预览', '/doexam', '菜单', 0, 'false');
INSERT INTO `menu` VALUES (11, 'StatisticalChart', '统计图表', '/chart', '菜单', 0, 'false');

-- ----------------------------
-- Table structure for role
-- ----------------------------
DROP TABLE IF EXISTS `role`;
CREATE TABLE `role`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `role_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `role_key` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `UK_iubw515ff0ugtm28p8g3myt0h`(`role_name`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 9 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of role
-- ----------------------------
INSERT INTO `role` VALUES (1, '管理员', NULL);
INSERT INTO `role` VALUES (2, '考官', 'examiner');

-- ----------------------------
-- Table structure for role_menus
-- ----------------------------
DROP TABLE IF EXISTS `role_menus`;
CREATE TABLE `role_menus`  (
  `role_id` bigint NOT NULL,
  `menu_id` bigint NOT NULL,
  PRIMARY KEY (`role_id`, `menu_id`) USING BTREE,
  INDEX `FKpqv80xdrcdaa2m6x6r5uv6t2m`(`menu_id`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = FIXED;

-- ----------------------------
-- Records of role_menus
-- ----------------------------
INSERT INTO `role_menus` VALUES (1, 1);
INSERT INTO `role_menus` VALUES (1, 2);
INSERT INTO `role_menus` VALUES (1, 3);
INSERT INTO `role_menus` VALUES (1, 4);
INSERT INTO `role_menus` VALUES (2, 7);
INSERT INTO `role_menus` VALUES (2, 8);
INSERT INTO `role_menus` VALUES (2, 9);
INSERT INTO `role_menus` VALUES (2, 10);
INSERT INTO `role_menus` VALUES (2, 11);
INSERT INTO `role_menus` VALUES (8, 1);
INSERT INTO `role_menus` VALUES (8, 2);

-- ----------------------------
-- Table structure for sys_exam
-- ----------------------------
DROP TABLE IF EXISTS `sys_exam`;
CREATE TABLE `sys_exam`  (
  `exam_id` bigint NOT NULL AUTO_INCREMENT,
  `exam_hard_level` bigint NULL DEFAULT NULL,
  `exam_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `exam_type` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `question_count` bigint NULL DEFAULT NULL,
  `question` bigint NULL DEFAULT NULL,
  PRIMARY KEY (`exam_id`) USING BTREE,
  INDEX `FKcyq9ydu08muwl83qagm8f84ia`(`question`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_exam
-- ----------------------------
INSERT INTO `sys_exam` VALUES (1, 3, '行测考试测试', '申论', 5, NULL);

-- ----------------------------
-- Table structure for sys_knowledge
-- ----------------------------
DROP TABLE IF EXISTS `sys_knowledge`;
CREATE TABLE `sys_knowledge`  (
  `knowledge_point_id` bigint NOT NULL AUTO_INCREMENT,
  `knowledge_hard_level` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `knowledge_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`knowledge_point_id`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 6 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_knowledge
-- ----------------------------
INSERT INTO `sys_knowledge` VALUES (1, '3', '逻辑推理');
INSERT INTO `sys_knowledge` VALUES (2, '4', '图形推理');
INSERT INTO `sys_knowledge` VALUES (3, '5', '数学计算');
INSERT INTO `sys_knowledge` VALUES (4, '3', '语句表达');
INSERT INTO `sys_knowledge` VALUES (5, '2', '选词填空');

-- ----------------------------
-- Table structure for sys_question
-- ----------------------------
DROP TABLE IF EXISTS `sys_question`;
CREATE TABLE `sys_question`  (
  `question_id` bigint NOT NULL AUTO_INCREMENT,
  `optiona` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `optionb` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `optionc` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `optiond` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `question_title` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `question_type` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `right_key` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `knowledge_points` bigint NULL DEFAULT NULL,
  `question_hard_level` bigint NULL DEFAULT NULL,
  PRIMARY KEY (`question_id`) USING BTREE,
  INDEX `FKd58fgc5bgahtdpcgqfuqi5nnl`(`knowledge_points`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 7 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_question
-- ----------------------------
INSERT INTO `sys_question` VALUES (1, '10.1', '8.1', '1.1', '9.10', '我国的国庆节是哪一天( )？', '选择题', '10.1', 1, 3);
INSERT INTO `sys_question` VALUES (2, '70', '75', '60', '65', '今年是我国建国第( )周年？', '选择题', '75', 1, 2);
INSERT INTO `sys_question` VALUES (3, '吴承恩', '曹雪芹', '罗贯中', '施耐庵', '西游记的作者是()？', '选择题', '吴承恩', 2, 3);
INSERT INTO `sys_question` VALUES (4, '2024', '2023', '2022', '2021', '今天是哪一年？', '选择题', '2024', 5, 1);
INSERT INTO `sys_question` VALUES (5, '2', '3', '4', '5', '1+1=()?', '选择题', '2', 3, 1);
INSERT INTO `sys_question` VALUES (6, '社会主义', '资本主义', '封建主义', '帝国主义', '我国是人民当家做主的()国家？', '选择题', '社会主义', 5, 3);

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `password` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `username` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `status` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `UK_sb8bbouer5wak8vyiiy4pf2bx`(`username`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 16 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (12, '$2a$10$F6wvwB78G.wMxDaCGQexk.xD8Iy3SI7q6BH.VGyNKSstZAEt0L5pu', 'admin', 'success');
INSERT INTO `user` VALUES (7, '$2a$10$oJxnqlko7vXPGD2wBQ8Wd..6eR4c0o8uu0Sed7RcfdgmctPu/VxXW', 'superadmin', 'success');
INSERT INTO `user` VALUES (6, '$2a$10$IMbN66cZko.Aw4vU6NcFz.XlUgrjoxESQgc97qkcgoET3CMVvfp/K', 'examiner', 'success');

-- ----------------------------
-- Table structure for user_roles
-- ----------------------------
DROP TABLE IF EXISTS `user_roles`;
CREATE TABLE `user_roles`  (
  `user_id` bigint NOT NULL,
  `role_id` bigint NOT NULL,
  PRIMARY KEY (`user_id`, `role_id`) USING BTREE,
  INDEX `FKrhfovtciq1l558cw6udg0h0d3`(`role_id`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = FIXED;

-- ----------------------------
-- Records of user_roles
-- ----------------------------
INSERT INTO `user_roles` VALUES (1, 1);
INSERT INTO `user_roles` VALUES (6, 2);
INSERT INTO `user_roles` VALUES (7, 1);
INSERT INTO `user_roles` VALUES (7, 2);
INSERT INTO `user_roles` VALUES (12, 1);

SET FOREIGN_KEY_CHECKS = 1;
