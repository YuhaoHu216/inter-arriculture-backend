/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80027 (8.0.27)
 Source Host           : localhost:3306
 Source Schema         : inter_agriculture

 Target Server Type    : MySQL
 Target Server Version : 80027 (8.0.27)
 File Encoding         : 65001

 Date: 17/03/2025 23:33:05
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for achievement
-- ----------------------------
DROP TABLE IF EXISTS `achievement`;
CREATE TABLE `achievement`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL COMMENT '学号',
  `achievement_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '期刊名或专利名',
  `impact_factor` varchar(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '影响因子',
  `type` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '类型或专利',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of achievement
-- ----------------------------
INSERT INTO `achievement` VALUES (2, 202205904, '基于电脑的后端开发研究创新', '10.1', 'SCI一区期刊');
INSERT INTO `achievement` VALUES (3, 202205904, '基于电脑的后端开发研究创新', '10.1', 'SCI一区期刊');
INSERT INTO `achievement` VALUES (4, 202205904, '基于电脑的后端开发研究创新', '10.1', 'SCI一区期刊');
INSERT INTO `achievement` VALUES (5, 2022059044, '基于我的前端开发研究创新', '2.1', 'SCI二区期刊');
INSERT INTO `achievement` VALUES (6, 202205908, '基于我的前端开发研究创新', '2.1', 'SCI二区期刊');
INSERT INTO `achievement` VALUES (7, 202205909, '基于我的前端开发研究创新', '2.1', 'SCI二区期刊');

-- ----------------------------
-- Table structure for admin
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `account` int NOT NULL COMMENT '账号',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '密码',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of admin
-- ----------------------------
INSERT INTO `admin` VALUES (1, 202205904, '4297f44b13955235245b2497399d7a93');
INSERT INTO `admin` VALUES (3, 20101010, 'e10adc3949ba59abbe56e057f20f883e');

-- ----------------------------
-- Table structure for competition
-- ----------------------------
DROP TABLE IF EXISTS `competition`;
CREATE TABLE `competition`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '自增id',
  `competition_name` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '比赛名字',
  `achievement` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '比赛结果',
  `participant` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '参与者',
  `attend_time` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '参加时间',
  `picture` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '比赛图片',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of competition
-- ----------------------------
INSERT INTO `competition` VALUES (9, '第100届世界街舞大赛', '世界100强', '蔡徐坤、王俊凯', '2024-01-10', '9.png');

-- ----------------------------
-- Table structure for data
-- ----------------------------
DROP TABLE IF EXISTS `data`;
CREATE TABLE `data`  (
  `data_id` int NOT NULL AUTO_INCREMENT COMMENT '自增id',
  `data_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '资料名字',
  `outside_chain` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '资料外链',
  `data_info` varchar(55) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '资料基本信息',
  `type` tinyint(3) UNSIGNED ZEROFILL NOT NULL COMMENT '资料类型：1：深度学习 2：后端 3：前端 4考研/其他',
  PRIMARY KEY (`data_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of data
-- ----------------------------
INSERT INTO `data` VALUES (1, 'java基础后端开发（宋红康）', 'www.bilibili.com', '基础教程，适合初学者', 002);

-- ----------------------------
-- Table structure for journalism
-- ----------------------------
DROP TABLE IF EXISTS `journalism`;
CREATE TABLE `journalism`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `title` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '新闻标题',
  `time` datetime NULL DEFAULT NULL COMMENT '新闻发布',
  `label` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '新闻标注',
  `uploader` int NOT NULL COMMENT '上传之人账号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of journalism
-- ----------------------------
INSERT INTO `journalism` VALUES (1, '特大喜讯，快来看', '2024-11-14 16:28:30', '作者：刘涛涛', 202205904);

-- ----------------------------
-- Table structure for journalism_main
-- ----------------------------
DROP TABLE IF EXISTS `journalism_main`;
CREATE TABLE `journalism_main`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `journalism_id` int NOT NULL COMMENT 'journalism主键id，外键，绑定对应的正文',
  `main_body` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '部分正文',
  `picture` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '对应照片',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of journalism_main
-- ----------------------------
INSERT INTO `journalism_main` VALUES (1, 1, 'abc', 'xx');
INSERT INTO `journalism_main` VALUES (2, 1, 'hhh', 'dd');
INSERT INTO `journalism_main` VALUES (3, 1, 'ddd', 's');
INSERT INTO `journalism_main` VALUES (6, 1, 'nihao世界', '6.png');

-- ----------------------------
-- Table structure for project
-- ----------------------------
DROP TABLE IF EXISTS `project`;
CREATE TABLE `project`  (
  `project_id` int NOT NULL AUTO_INCREMENT COMMENT '自增项目id',
  `project_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '项目名',
  `main_people` varchar(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '主研人名字',
  `member` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '团队成员名字',
  `start_time` date NULL DEFAULT NULL COMMENT '开始时间',
  `status` tinyint NULL DEFAULT NULL COMMENT '项目状态 0：进行中 1：已结题 2：已获奖',
  `end_time` date NULL DEFAULT NULL COMMENT '结束时间',
  PRIMARY KEY (`project_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of project
-- ----------------------------
INSERT INTO `project` VALUES (1, '一个线上网站的开发', '刘d', '你好呀', '2024-11-12', 0, NULL);

-- ----------------------------
-- Table structure for studio_info
-- ----------------------------
DROP TABLE IF EXISTS `studio_info`;
CREATE TABLE `studio_info`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '自增id',
  `brief_introduction` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '简介',
  `picture` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '地图，图片',
  `address` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id` DESC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of studio_info
-- ----------------------------
INSERT INTO `studio_info` VALUES (1, '好好好', '1.png', '新区20舍');

-- ----------------------------
-- Table structure for teaher_info
-- ----------------------------
DROP TABLE IF EXISTS `teaher_info`;
CREATE TABLE `teaher_info`  (
  `teacher_id` int NOT NULL,
  `teacher_name` char(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '名字',
  `title` char(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '职称',
  `essential_info` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '基本信息',
  `picture` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '照片',
  PRIMARY KEY (`teacher_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of teaher_info
-- ----------------------------

-- ----------------------------
-- Table structure for user_info
-- ----------------------------
DROP TABLE IF EXISTS `user_info`;
CREATE TABLE `user_info`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '自增id',
  `student_id` int NULL DEFAULT NULL COMMENT '用户id，学生填学号',
  `name` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '姓名',
  `specialty` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '专业：物联网2022',
  `email` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `qq` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'qq账号',
  `picture` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '图片',
  `blog` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '博客地址',
  `direction` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '学习方向',
  `bri_info` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '研究生在读、去向：电子科技大学读研、已毕业',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `student_unique`(`student_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 21 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_info
-- ----------------------------
INSERT INTO `user_info` VALUES (2, 123455, '张三', '物联网2022', '123456@qq.com', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `user_info` VALUES (3, 202205906, '张三', '物联网2022', '123456@qq.com', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `user_info` VALUES (4, 202205912, '二老', '物联网2024', '3234450@qq.com', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `user_info` VALUES (5, 202205908, '张三', '物联网2022', '123456@qq.com', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `user_info` VALUES (6, 202205909, '王五', '物联网2023', '123450@qq.com', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `user_info` VALUES (7, 202205907, '李白', '物联网2023', '123450@qq.com', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `user_info` VALUES (8, 202205911, '刘涛', '物联网2023', '1234450@qq.com', NULL, '202205911.png', 'xsdasd', NULL, NULL);
INSERT INTO `user_info` VALUES (9, 202205913, '赵群', '物联网2025', '3234050@qq.com', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `user_info` VALUES (17, 202205980, '黄后悔', NULL, NULL, NULL, '202205980.png', 'xsdasdsdass', NULL, '已毕业；去向：保研至电子科技大学研究');
INSERT INTO `user_info` VALUES (18, 202205101, '李清照', NULL, NULL, NULL, NULL, 'xsdasdsdass', NULL, '已毕业；去向：腾讯科技 后端开发');
INSERT INTO `user_info` VALUES (20, 202205886, '李白', NULL, NULL, NULL, '202205886.png', 'xsdasdsdas2', NULL, '物联网202203');

SET FOREIGN_KEY_CHECKS = 1;
