/*
 Navicat Premium Data Transfer

 Source Server         : 本地MySQL
 Source Server Type    : MySQL
 Source Server Version : 80023 (8.0.23)
 Source Host           : localhost:3306
 Source Schema         : db_hometown_featured_recommendation_system

 Target Server Type    : MySQL
 Target Server Version : 80023 (8.0.23)
 File Encoding         : 65001

 Date: 20/04/2025 23:41:35
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for characteristic
-- ----------------------------
DROP TABLE IF EXISTS `characteristic`;
CREATE TABLE `characteristic`  (
  `featured_id` int NOT NULL AUTO_INCREMENT COMMENT '特色ID',
  `featured_title` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '特色标题',
  `featured_cover` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '特色封面',
  `featured_classification` int NULL DEFAULT NULL COMMENT '特色分类',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  `featured_content` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '特色内容',
  `hometown_id` int NULL DEFAULT NULL COMMENT '家乡',
  PRIMARY KEY (`featured_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '特色' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of characteristic
-- ----------------------------
INSERT INTO `characteristic` VALUES (1, '桂林米粉', 'http://localhost:9999/uploads/212beece-9e6d-4947-b2de-fd094a883e09.jpg', 1, '2025-04-01 20:55:29', NULL, '', '<h3>传说</h3><p><span style=\"color: rgb(85, 85, 85);\">桂林米粉</span></p><p>传说讲<a href=\"https://baike.baidu.com/item/%E7%A7%A6%E5%A7%8B%E7%9A%87/6164?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">秦始皇</a>派<a href=\"https://baike.baidu.com/item/%E5%8F%B2%E7%A6%84/4980954?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">史禄</a>率民工开凿<a href=\"https://baike.baidu.com/item/%E7%81%B5%E6%B8%A0/599313?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">灵渠</a>，灵渠<a href=\"https://baike.baidu.com/item/%E4%BF%AE%E9%80%9A/1933533?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">修通</a>了，秦始皇由丞相<a href=\"https://baike.baidu.com/item/%E6%9D%8E%E6%96%AF/1322?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">李斯</a>陪同，微服游览<a href=\"https://baike.baidu.com/item/%E6%A1%82%E6%9E%97%E5%B1%B1%E6%B0%B4/5583?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">桂林山水</a>。秦始皇有个嗜好，爱用鲤鱼须、鱼肚来下酒。来到<a href=\"https://baike.baidu.com/item/%E6%BC%93%E6%B1%9F/118453?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">漓江</a>一看，哇，漓江里的鲤鱼用手就可以捞到，于是秦始皇叫船家赶快弄来了很多鱼，又给了很多钱。一餐不知道要用多少条鲤鱼才炒得出一碗，秦始皇在漓江上游了半个月，杀了成千上万条鲤鱼。急得<a href=\"https://baike.baidu.com/item/%E6%BC%93%E6%B1%9F/118453?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">漓江</a>里的鲤鱼王乱跳，发誓要把秦始皇的游船拱翻，让他葬身鱼腹，<a href=\"https://baike.baidu.com/item/%E6%B2%B3%E4%BC%AF/550620?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">河伯</a>知道了警告说：“帝王之事乱来不得，你赶紧另想办法吧”。鲤鱼王急中生智，用大米<a href=\"https://baike.baidu.com/item/%E7%A3%A8%E6%B5%86/3152518?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">磨浆</a>制成了鱼须（米粉）、<a href=\"https://baike.baidu.com/item/%E9%B1%BC%E8%82%9A/2012850?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">鱼肚</a>（切粉）。秦始皇吃了，拍案叫绝，从此桂林米粉就问世了。</p><p><br></p><p><br></p><h3>背景介绍</h3><p><a href=\"https://baike.baidu.com/pic/%E6%A1%82%E6%9E%97%E7%B1%B3%E7%B2%89/338384/1564539436/5beeba0f02e26fd4ab6457f7?fr=lemma&amp;fromModule=lemma_content-image\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">桂林米粉</a></p><p><a href=\"https://baike.baidu.com/pic/%E6%A1%82%E6%9E%97%E7%B1%B3%E7%B2%89/338384/1564539436/5beeba0f02e26fd4ab6457f7?fr=lemma&amp;fromModule=lemma_content-image\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: gray;\">(3张)</a></p><p>秦王<a href=\"https://baike.baidu.com/item/%E5%AC%B4%E6%94%BF/79009?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">嬴政</a>为了统一中国，派<a href=\"https://baike.baidu.com/item/%E5%B1%A0%E7%9D%A2/6026864?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">屠睢</a>率50万大军征战南越，紧接着又派<a href=\"https://baike.baidu.com/item/%E5%8F%B2%E7%A6%84/4980954?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">史禄</a>率民工开凿<a href=\"https://baike.baidu.com/item/%E7%81%B5%E6%B8%A0/599313?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">灵渠</a>，沟通<a href=\"https://baike.baidu.com/item/%E6%B9%98%E6%B1%9F/1710?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">湘江</a>、<a href=\"https://baike.baidu.com/item/%E6%BC%93%E6%B1%9F/0?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">漓江</a>，解决<a href=\"https://baike.baidu.com/item/%E8%BF%90%E8%BE%93%E9%97%AE%E9%A2%98/12734790?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">运输问题</a>。南越<a href=\"https://baike.baidu.com/item/%E5%B0%91%E6%95%B0%E6%B0%91%E6%97%8F/117663?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">少数民族</a>勇猛强悍，不服秦王。秦军三年不解甲，武器不离手，可见战斗之激烈。由于南越地处山区，交通不便，秦军水土不服，加上粮食供应困难，大量士兵经常挨饿、生病。这些西北将士，天生就是吃麦面长大的，西北的拉丝面、<a href=\"https://baike.baidu.com/item/%E5%88%80%E5%89%8A%E9%9D%A2/580074?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">刀削面</a>、<a href=\"https://baike.baidu.com/item/%E7%BE%8A%E8%82%89/809492?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">羊肉</a><a href=\"https://baike.baidu.com/item/%E6%9D%82%E7%A2%8E%E6%B1%A4/873400?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">杂碎汤</a><a href=\"https://baike.baidu.com/item/%E6%B3%A1%E9%A6%8D/630712?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">泡馍</a>馍，都是他们的美味佳肴。如今他们远离故土，征战南方，山高水深，粮食运不上来，人不可能空着肚子行军打仗，只有就地征粮，以解决食为天之大事。</p><p><br></p><p>但南方盛产大米，却不长麦子，这就叫一方水土养一方人。如何把大米演变成像麦面一样让秦军将士接受，<a href=\"https://baike.baidu.com/item/%E5%8F%B2%E7%A6%84/4980954?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">史禄</a>把任务交给军中伙夫们去完成。伙夫根据西北饸面制作的原理，先把大米泡胀，磨成米浆，滤<a href=\"https://baike.baidu.com/item/%E5%B9%B2%E6%B0%B4/10490759?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">干水</a>后，揉成<a href=\"https://baike.baidu.com/item/%E7%B2%89%E5%9B%A2/12008456?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">粉团</a>。然后把粉团蒸得半生熟，再拿到臼里<a href=\"https://baike.baidu.com/item/%E6%9D%B5%E8%88%82/1658997?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">杵舂</a>一阵，最后再用人力榨出粉条来，直接落到开水锅里煮熟食之。合面团不舂，而<a href=\"https://baike.baidu.com/item/%E7%B1%B3%E7%B2%89%E5%9B%A2/22231235?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">米粉团</a>通过舂 ，使榨出的粉条更有筋力，传说旧时桂林米粉从二楼悬吊一根拖地也不会断，其筋力可想而知。秦军郎中采用当地中草药，煎制成防疫药汤，让将士服用，解决水土不服的问题。为了保健，也是由于战争紧张，士兵们经常是米粉、药汤合在一起三口两口就扒完了。久而久之，就逐渐形成了<a href=\"https://baike.baidu.com/item/%E6%A1%82%E6%9E%97%E7%B1%B3%E7%B2%89%E5%8D%A4%E6%B0%B4/9693052?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">桂林米粉卤水</a>的雏形。后经历代卖米粉师傅的改进、加工，而成为风味独具的桂林米粉卤水。</p><p>卤水为什么能治疗“水土不服”的疾病呢，原来，<a href=\"https://baike.baidu.com/item/%E6%A1%82%E6%9E%97/7495?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">桂林</a>米粉卤水用了<a href=\"https://baike.baidu.com/item/%E8%8D%89%E6%9E%9C/2863688?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">草果</a>、<a href=\"https://baike.baidu.com/item/%E8%8C%B4%E9%A6%99/18719114?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">茴香</a>、花椒、陈皮、<a href=\"https://baike.baidu.com/item/%E6%A7%9F%E6%A6%94/584134?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">槟榔</a>、<a href=\"https://baike.baidu.com/item/%E6%A1%82%E7%9A%AE/755540?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">桂皮</a>、<a href=\"https://baike.baidu.com/item/%E4%B8%81%E9%A6%99/6069?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">丁香</a>、<a href=\"https://baike.baidu.com/item/%E6%A1%82%E6%9E%9D/644033?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">桂枝</a>、胡椒、<a href=\"https://baike.baidu.com/item/%E9%A6%99%E5%8F%B6/5395154?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">香叶</a>、甘草、<a href=\"https://baike.baidu.com/item/%E6%B2%99%E5%A7%9C/1339844?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">沙姜</a>、<a href=\"https://baike.baidu.com/item/%E5%85%AB%E8%A7%92/24736?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">八角</a>等多种<a href=\"https://baike.baidu.com/item/%E8%8D%89%E8%8D%AF/1854845?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">草药</a>和香料熬制，这些草药全是专治<a href=\"https://baike.baidu.com/item/%E8%84%98%E8%85%B9/3143857?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">脘腹</a>疼痛、<a href=\"https://baike.baidu.com/item/%E6%B6%88%E5%8C%96%E4%B8%8D%E8%89%AF/9401580?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">消化不良</a>、上吐下泻的。这就难怪桂林老年长寿者，都有爱吃米粉的嗜好了。</p><p><a href=\"https://baike.baidu.com/item/%E7%A7%A6%E5%A7%8B%E7%9A%87/6164?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">秦始皇</a>统一南方后，到汉元鼎六年建始安县（桂林城前身），大量北方移民陡迁到桂林，包括许多像<a href=\"https://baike.baidu.com/item/%E8%AF%B8%E8%91%9B%E4%BA%AE/21048?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">诸葛亮</a>、<a href=\"https://baike.baidu.com/item/%E9%9F%A9%E4%BF%A1/5321?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">韩信</a>、<a href=\"https://baike.baidu.com/item/%E9%99%B6%E6%B8%8A%E6%98%8E/53944?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">陶渊明</a>、<a href=\"https://baike.baidu.com/item/%E5%91%A8%E6%95%A6%E9%A2%90/327717?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">周敦颐</a>、<a href=\"https://baike.baidu.com/item/%E6%9D%8E%E4%B8%96%E6%B0%91/44058?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">李世民</a>、<a href=\"https://baike.baidu.com/item/%E8%B5%B5%E5%8C%A1%E8%83%A4/61716?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">赵匡胤</a>等等历史名人后裔，这些北方移民来到桂林，把米粉叫成“<a href=\"https://baike.baidu.com/item/%E7%B1%B3%E9%9D%A2/2965660?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">米面</a>”，这种称谓，一直延续到抗战桂林大疏散。</p><p>因此，桂林米粉，从<a href=\"https://baike.baidu.com/item/%E7%A7%A6%E7%8E%8B%E6%9C%9D/8932675?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">秦王朝</a>就开始产生和生产了，也就是说，桂林人吃米粉，已经吃了两千二百年啦。</p><p><br></p><p><br></p><h2>独特风味</h2><p><br></p><p><span style=\"color: rgb(136, 136, 136);\">播报</span></p><p><br></p><p>编辑</p><p>最传统正宗的桂林米粉，米粉以其白、嫩、爽、香的特点吸引了八方食客。米粉制作工艺源于传统，优于传统，以独创的米粉香滑、卤水香浓、佐料丰富等优势，这也是<a href=\"https://baike.baidu.com/item/%E6%AD%A3%E5%AE%97%E6%A1%82%E6%9E%97%E7%B1%B3%E7%B2%89/14211129?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">正宗桂林米粉</a>所要具备的独特口感优势。</p><p><br></p><h3>卤菜粉</h3><p>把烫热的米粉滤干，再配以<a href=\"https://baike.baidu.com/item/%E9%94%85%E7%83%A7/7136269?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">锅烧</a>（炸酥的<a href=\"https://baike.baidu.com/item/%E4%BA%94%E8%8A%B1%E8%82%89/4342?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">五花肉</a>）、<a href=\"https://baike.baidu.com/item/%E5%8D%A4%E7%89%9B%E8%82%89%E7%89%87/17077030?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">卤牛肉片</a>、<a href=\"https://baike.baidu.com/item/%E9%A6%99%E8%82%A0/1073943?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">香肠</a>、<a href=\"https://baike.baidu.com/item/%E5%8F%89%E7%83%A7/1381611?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">叉烧</a>等，加卤水、<a href=\"https://baike.baidu.com/item/%E8%8A%B1%E7%94%9F%E6%B2%B9/859600?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">花生油</a>、<a href=\"https://baike.baidu.com/item/%E9%85%A5%E9%BB%84%E8%B1%86/2255003?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">酥黄豆</a>，再根据<a href=\"https://baike.baidu.com/item/%E4%B8%AA%E4%BA%BA%E5%96%9C%E5%A5%BD/10071133?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">个人喜好</a>加入<a href=\"https://baike.baidu.com/item/%E8%BE%A3%E6%A4%92/48496?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">辣椒</a>、<a href=\"https://baike.baidu.com/item/%E8%92%9C%E8%93%89/7202876?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">蒜蓉</a>、葱花、各类<a href=\"https://baike.baidu.com/item/%E9%85%B8%E8%8F%9C/1157092?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">酸菜</a>等，搅拌入味。这种米粉吃起来呼呼作响，声色味俱全。</p><p><br></p><h3>汤粉</h3><p>把切好调味的猪<a href=\"https://baike.baidu.com/item/%E7%89%9B%E6%9D%82/8519886?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">牛杂</a>，放入小<a href=\"https://baike.baidu.com/item/%E9%93%81%E9%94%85/10477357?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">铁锅</a>中煮熟，倒进盛有米粉的碗中，加上葱花、味精、胡椒、<a href=\"https://baike.baidu.com/item/%E9%BA%BB%E6%B2%B9/1492414?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">麻油</a>。这种米粉味道十分鲜美。</p><p><br></p><h3>醋水米粉</h3><p>这是一种无肉的<a href=\"https://baike.baidu.com/item/%E7%B4%A0%E7%B2%89/17137820?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">素粉</a>，只加酸醋、酸<a href=\"https://baike.baidu.com/item/%E5%88%80%E8%B1%86/583527?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">刀豆</a>、<a href=\"https://baike.baidu.com/item/%E9%85%B8%E8%BE%A3%E6%A4%92/187499?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">酸辣椒</a>拌吃，酸辣爽口，妇女特别爱吃，夏天最受欢迎。</p><p><br></p><h3>马肉米粉</h3><p>桂林米粉有许多种，最有名的是<a href=\"https://baike.baidu.com/item/%E9%A9%AC%E8%82%89%E7%B1%B3%E7%B2%89/7175632?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">马肉米粉</a>。它用特制的红烧<a href=\"https://baike.baidu.com/item/%E9%A9%AC%E8%82%89/83159?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">马肉</a>作配料，马肉鲜嫩味香，<a href=\"https://baike.baidu.com/item/%E5%A3%AE%E9%98%B3%E8%A1%A5%E8%82%BE/7828811?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">壮阳补肾</a>。过去吃马肉米粉多用特制小碟来盛，米粉仅供一箸，上面有几片薄薄的马肉，再加以几粒油炸花生，拌以桂林<a href=\"https://baike.baidu.com/item/%E8%BE%A3%E9%85%B1/8314832?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">辣酱</a>，风味特佳。一人一口一碟，可吃二三十碟粉。现代已改用大碗，滋味不变。马肉米粉以城中老店“又益轩”米粉店的最为驰名，据说它开设于清代<a href=\"https://baike.baidu.com/item/%E9%81%93%E5%85%89/10953324?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">道光</a>年间，原来设备不足，店面不大，但生意非常兴隆，店主限定每日的出售量，以致后来的食客，只好等了。解放后则不同了，顾客日夜盈门。此外，桂林的街头巷尾都有米粉、米粉摊，游人逛了秀丽山水，再吃一碗桂林米粉，饱享眼嘴之福，实在是一大乐事。其实在桂林的大街小巷中都能吃到各式米粉，找一家当地人开的店。</p><p><br></p><h3>乌鱼青蒜米粉</h3><p>【材料】新鲜<a href=\"https://baike.baidu.com/item/%E4%B9%8C%E9%B1%BC/10186767?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">乌鱼</a>1条，姜片，麻油，青<a href=\"https://baike.baidu.com/item/%E8%92%9C%E8%8B%97/638129?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">蒜苗</a>，<a href=\"https://baike.baidu.com/item/%E7%B1%B3%E9%85%92/280071?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">米酒</a>少许，盐少许，<a href=\"https://baike.baidu.com/item/%E7%99%BD%E8%83%A1%E6%A4%92%E7%B2%89/9500152?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">白胡椒粉</a>少许，桂林粗米粉。</p><p>【做法】</p><p>1. 热<a href=\"https://baike.baidu.com/item/%E5%B9%B3%E5%BA%95%E9%94%85/8718480?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">平底锅</a>麻油，姜片爆香后，下鱼块煎赤下适量的水并加入米酒少许盐调味；</p><p>2. 水再滚起后转小火，将米粉加入同煮入味熟后，再下青蒜苗即可。</p><p><br></p><h3>南洋参巴酱米粉</h3><p>【材料】道一桂林米粉1份，道一南洋参巴酱1份</p><p>【做法】</p><p>1. 把道一桂林米粉放入碗中，倒入600ml开水，泡5-10秒，倒掉碗的水；</p><p>2. 把道一<a href=\"https://baike.baidu.com/item/%E5%8F%82%E5%B7%B4/55329721?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">参巴</a>酱倒入碗中，与桂林米粉搅拌后，即可食用；</p>', 1);
INSERT INTO `characteristic` VALUES (2, '象鼻山', 'http://localhost:9999/uploads/9a38d84b-7169-4445-9a2e-16bc4dda5e58.jpg', 2, '2025-04-01 20:55:32', NULL, '', '<h2>地理环境</h2><p>象山公园由3.6亿年前海底沉积的纯石灰岩组成。其山孤拔陡峭，岩石古苍，崖间藤萝攀援、山榕依附。这里历来为旅游胜地，其旖旎风光、神奇形象、动人传说，倾倒了许多文人雅士。象山以其栩栩如生的形象引人人胜，被人们看作桂林山水的代表、桂林城的象征。同时，桂林市的城徽中心图案就是象山。</p><p><br></p><p>象山公园以<a href=\"https://baike.baidu.com/item/%E8%B1%A1%E9%BC%BB%E5%B1%B1/0?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">象鼻山</a>为主体，位于市内桃花江注入<a href=\"https://baike.baidu.com/item/%E6%BC%93%E6%B1%9F/0?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">漓江</a>处，滨江路的南端，因其山形酷似一头巨象临江汲水而得名。</p><p><br></p><h2>主要景点</h2><h3>象鼻山</h3><p>山顶平展，树木成荫，小径通幽；明代建筑普贤塔耸立于此，塔高10余米，因塔身的正北面嵌有青石平雕的普贤菩萨像而得名，普贤塔形似剑柄，又似宝瓶，古朴凝重；立于山顶极目远眺，桂林山城美景尽收眼底。<span style=\"color: rgb(19, 110, 194);\"><img src=\"https://bkimg.cdn.bcebos.com/pic/7c1ed21b0ef41bd5c0b7bb1d53da81cb38db3d76?x-bce-process=image/format,f_auto/resize,m_lfit,limit_1,h_336\" alt=\"象鼻山\" height=\"168\"></span></p><p><span style=\"color: rgb(19, 110, 194);\"><img src=\"https://bkimg.cdn.bcebos.com/pic/9c16fdfaaf51f3de9d76ea8d96eef01f3b297916?x-bce-process=image/format,f_auto/resize,m_lfit,limit_1,h_336\" alt=\"象鼻山\" height=\"168\"></span></p><p>象鼻山</p><p><br></p><h3>水月洞</h3><p><a href=\"https://baike.baidu.com/pic/%E8%B1%A1%E5%B1%B1%E5%85%AC%E5%9B%AD/408050/2019518901/b3fb43166d224f4ac50709060cf790529822d10d?fr=lemma&amp;fromModule=lemma_content-image\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\"><img src=\"https://bkimg.cdn.bcebos.com/pic/b3fb43166d224f4ac50709060cf790529822d10d?x-bce-process=image/format,f_auto/resize,m_lfit,limit_1,w_440\"></a></p><p><a href=\"https://baike.baidu.com/pic/%E8%B1%A1%E5%B1%B1%E5%85%AC%E5%9B%AD/408050/2019518901/b3fb43166d224f4ac50709060cf790529822d10d?fr=lemma&amp;fromModule=lemma_content-image\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">象山公园</a></p><p><a href=\"https://baike.baidu.com/pic/%E8%B1%A1%E5%B1%B1%E5%85%AC%E5%9B%AD/408050/2019518901/b3fb43166d224f4ac50709060cf790529822d10d?fr=lemma&amp;fromModule=lemma_content-image\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: gray;\">(3张)</a></p><p>在象鼻山的象鼻和象腿之间。距今约1.2万年前，地壳抬升，漓江缩小，加速了水月洞的发育，形成一个东西通透的圆洞。长17米、宽9.5米、高12米，面积约150平方米。《象山记》载, “有石穴一，彼此可以相望，形圆而长，其半入于漓水中，水时高时下，故其穴亦时有大小”。水月洞洞口朝阳，亦名朝阳洞。但洞在水上，如明月浮水，十分形象，所以水月之名，被一直沿用。“象山水月”是桂林山水一大奇景，文人学士属文赋句，莫不叹为观止。宋蓟北处士《水月洞》诗有“水底有明月，水上明月浮。水流月不去，月去水还流”之句，细致刻画了天上、洞中，水底月亮相互辉映的奇迹。象山的水月与南望的穿山月岩相对，一悬于天，一浮于水，形成“漓江双月”的奇特景观。宋代在洞中建朝阳亭，清代改称得月楼，已废。洞内有张孝祥《朝阳亭诗并序》、范成大《复水月洞铭》、陆游诗稿手札等摩崖石刻50余件。</p><p><br></p><p><br></p><h3>象眼岩</h3><p><br></p><p><span style=\"color: rgb(85, 85, 85);\">象鼻岩</span></p><p>位于象鼻山山腰南北两侧，互相贯通，高约2米，宽5～10米，长52.8米，呈扁长形，面积约274平方米。象眼岩原是一段不长的古地下河道，形成年代比水月洞早，因部位恰巧在象眼处而得名。从象山南麓南极洞口，沿石级可登上南眼。出象眼岩，盘山道可达山顶。北眼悬崖峭壁，无磴可通。象眼岩南北两洞，是一对眺望风景的绝妙窗口。从左眼张望，高耸的<a href=\"https://baike.baidu.com/item/%E6%BC%93%E6%B1%9F/0?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">漓江</a>饭店近在咫尺，城区楼宇街市鳞次栉比，半城山色历历在目；从右眼远眺，江波帆影，闪烁隐现于訾洲、塔山、穿山之间。</p><p><br></p><p><br></p><h3>岩口</h3><p>与水月洞相邻，因在象鼻山的象鼻稍后处而得名。岩高1.9米，宽3.3米，长约13.5米，面积44.5平方米。岩口面江，东向，呈条形封闭状态，是内凉、眺望江景佳处。明代学者毛宾泉曾在此读《周易》，后人在岩口刻“读书岩”3字，并称此岩为“点易山窗”。万历丁丑（1577）春正月中进行修整，有“宾泉山人开深此洞”题名石刻。明诗人张襄《访毛宾泉点易山窗》诗，有“千顷水光涵洞府”，“山窗寂静观周易”句，详见水月洞摩崖石刻。</p><p><br></p><h3>爱情岛</h3><p><br></p><p>与象鼻山隔江相望的爱情岛是公园内必不可错过的景点，爱情岛原名三星岛，由三个连在一起的小岛组成，因为桂林市的年轻男女们很喜欢到岛上谈情说爱而得名。岛上绿树成荫、风景秀美。以前爱情岛只是一个休憩的地方。景区除了在岛上建造了很多有关爱情的雕塑以外，还在爱情岛上开展以“风情东南亚，象山水月情”为主题的舞蹈表演活动，游客可以欣赏到风情万种的印度舞、热情奔放的菲律宾草裙舞等节目。在象鼻山正前方的漓水江面上，有景区精心为游客编排的竹排、渔火表演，以增加景区的文化游览品位。在游览山水美景的同时，又能欣赏到风情表演，这使得象鼻山这一桂林市的城徽更尤显妩媚动人。除此以外，在爱情岛上还可以看到桂林市最具代表性的“三山两洞一条江”的抽象概念景致。同时，在爱情岛上，也可以看到象鼻山另外的两像。其实象鼻山除了像大象以外，从不同的角度看，还像一只刺猬和一个没有尾巴的大老鼠。</p><p><br></p><p><br></p><h3>普贤塔</h3><p><br></p><p><a href=\"https://baike.baidu.com/pic/%E8%B1%A1%E5%B1%B1%E5%85%AC%E5%9B%AD/408050/2019490986/f765756063154210ebf8f8d8?fr=lemma&amp;fromModule=lemma_content-image\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">象山公园</a></p><p><a href=\"https://baike.baidu.com/pic/%E8%B1%A1%E5%B1%B1%E5%85%AC%E5%9B%AD/408050/2019490986/f765756063154210ebf8f8d8?fr=lemma&amp;fromModule=lemma_content-image\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: gray;\">(19张)</a></p><p>位于象鼻山顶，是一座喇嘛式佛塔，建于明代，塔高13.6米，塔基为双层八角形须弥座。第二层正北面嵌有青石线刻的“南无普贤菩萨”像。塔身为园瓶型，远看似大象背着宝瓶，又如插在象背上的剑柄，故又称“宝瓶塔”“剑柄塔”。</p><p><br></p><p><br></p><h3>云峰寺</h3><p>在<a href=\"https://baike.baidu.com/item/%E8%B1%A1%E9%BC%BB%E5%B1%B1/0?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">象鼻山</a>西南麓，相传此处原为唐代温灵庙旧址，在明代时，为了纪念著名诗人范成大和方信儒，建成“范方祠”，清代改祠为寺，称“云峰寺”。清代太平军攻打桂林城时，曾以此为攻城指挥部，并在象山上架火炮炮轰桂林城。1979年改建为钢筋水泥结构的仿古建筑，两层三进五开间，辟为云峰寺陈列馆，展示太平军当年留下的历史文物。</p><p><br></p><h3>舍利塔</h3><p><br></p><p><span style=\"color: rgb(85, 85, 85);\">舍利塔</span></p><p>位于象山公园西面，民主路万寿巷开元寺遗址内，始建于唐显庆二年（657年），原为七级砖塔，现塔为明初重建，为过街式喇嘛塔，全白，坐北朝南，塔高13.2米，分底层、塔身和塔盖三级。唐代高僧鉴真第五次东渡日本失败后，转来桂林，在开元寺住了一年，曾经应请在寺内主持授戒大典。该塔造型独特，是中国古代佛教名塔之一。</p><p><br></p><h3>云崖轩</h3><p>宋代园林建筑。明张鸣凤《桂故》载：“故宋提刑方公信孺即南壁下建精舍以居，曰云崖轩。轩废已久。”根据方信孺《题云崖轩》和邵以仁在方所镌诗之前便建“古云崖轩”的记述。云崖轩确建何时无可考。方信孺诗有“不用穷探费杖藜，隐然林壑挟城陴。曾尊月洞千岩上，更著云崖一段奇”之句，说云崖轩建在象山麓是可信的。</p><p><br></p><h3>訾洲烟雨</h3><p><span style=\"color: rgb(85, 85, 85);\">訾洲烟雨</span></p><p>与象山隔河相望的訾洲翠竹簇簇，果树葱茏，竹篱茅舍掩映其间。若是雨季，云蒸雾腾，村舍与绿树皆似披上一袭轻纱，古人称之为“<a href=\"https://baike.baidu.com/item/%E8%A8%BE%E6%B4%B2/0?fromModule=lemma_inlink\" rel=\"noopener noreferrer\" target=\"_blank\" style=\"color: rgb(19, 110, 194);\">訾洲</a>烟雨”。被列为桂林八大胜景之一。</p>', 1);
INSERT INTO `characteristic` VALUES (3, '壮锦', 'http://localhost:9999/uploads/7412597d-40d5-4fee-8209-c71af85b4e22.jpg', 4, '2025-04-20 13:47:44', NULL, '', '<p><span style=\"color: rgb(34, 34, 34);\">壮锦，与云锦、蜀锦、宋锦并称中国四大名锦，据传起源于宋代，是中华民族文化瑰宝。壮锦是利用棉线或丝线编织而成的精美工艺品，图案生动，结构严谨，色彩斑斓，充满热烈、开朗的民族格调，体现了壮族人民对天地的崇拜和对美好生活的追求与向往。忻城县是广西壮锦的起源地之一，有着悠久的历史和深厚的文化底蕴，忻城壮锦曾经是广西壮锦中的精品，作为贡品晋献皇宫。</span></p>', 1);
INSERT INTO `characteristic` VALUES (4, '永福罗汉果', 'http://localhost:9999/uploads/8d2b97f1-0e1f-470c-99f2-88f2b9925600.jpg', 4, '2025-04-20 14:13:22', NULL, '', '<p><span style=\"color: rgb(34, 34, 34);\">永福罗汉果是广西壮族自治区永福县特产，发源于永福县龙江乡，享有“东方神果”之美誉。1995年，永福被农业部命名为“中国罗汉果之乡”。全县罗汉果种植面积达到7万多亩，与富硒砂糖桔、富硒香米一道成为助力该县群众脱贫致富、打造永福现代特色农业的重要产业。2004年12月13日，原国家质检总局批准对“永福罗汉果”实施原产地域产品保护。2019年11月15日，其入选中国农业品牌目录。</span></p>', 1);
INSERT INTO `characteristic` VALUES (5, '桂林腐乳', '', 4, '2025-04-20 14:13:52', NULL, '', '<p><span style=\"color: rgb(34, 34, 34);\">桂林腐乳乃“桂林三宝”之第一宝，但其渊源却少有人知。桂林腐乳制作工艺远在数百年前的宋代就已形成，其发源地在桂林市临桂区四塘乡。四塘乡产的四塘腐乳因清朝乾隆年间的东阁大学士兼工部尚书陈宏谋进贡给皇室而声名远播，遂作为“土供”年年入朝。由于桂林的知名度比四塘高，外乡人因而把四塘腐乳称之为桂林腐乳，久而久之，人们只知桂林腐乳而不知四塘腐乳其实就是桂林腐乳。</span></p>', 1);
INSERT INTO `characteristic` VALUES (6, '椿记烧鹅', 'http://localhost:9999/uploads/fe61b517-69a4-406f-a9ff-d76e3c9f8ffa.jpg', 1, '2025-04-20 15:03:11', NULL, '', '<p>椿记烧鹅，这道匠心独运的美食佳肴，其美味程度简直令人拍案叫绝，绝非寻常烧鹅所能媲美。其制作工艺极为考究，从选材到烹制，每一步都蕴含着大厨对食材的极致尊重与烹饪艺术的深刻理解。鹅皮经过精心烤制，变得酥脆无比，轻轻一咬，便发出令人愉悦的“咔嚓”声，而那皮下紧致的鹅肉，则是鲜嫩多汁，仿佛每一丝纤维都在诉说着大自然的馈赠。</p><p>尤为难得的是，椿记烧鹅几乎将禽类特有的腥臊味剔除得无影无踪，留下的只有纯粹的鲜美与风味的层次感。搭配的蘸料汁更是点睛之笔，酸甜交织的口感恰到好处地唤醒了味蕾，既为烧鹅的醇厚增添了一抹清新的风味，又能有效缓解油腻，令人回味无穷。</p>', 1);
INSERT INTO `characteristic` VALUES (7, '桂林尼姑素面', 'http://localhost:9999/uploads/a9637070-b0fc-4e83-971d-7a4b601cd637.jpg', 1, '2025-04-20 15:03:37', NULL, '', '<p><span style=\"color: rgb(34, 34, 34);\">桂林尼姑素面，堪称一绝，其美味令人回味无穷。这道素食佳肴的精髓，深深蕴藏于那一碗精心熬制的汤中。汤底以黄豆芽、鲜草菇、香菇与冬笋等上乘食材，经过长时间的文火慢炖，直至各种食材的精华完全融入汤中。面条则是选用上等面粉精制而成，用清水煮至恰到好处，既保留了面条的筋道，又赋予了它一份难得的清爽。这桂林尼姑素面，鲜香爽口，色香味俱佳，仿佛是大自然与厨艺智慧的结晶，让每一位品尝者都能在舌尖上感受到那份来自桂林山水的独特韵味。</span></p>', 1);
INSERT INTO `characteristic` VALUES (8, '恭城油茶', 'http://localhost:9999/uploads/6ad5120d-d979-4588-af88-535c052041ab.jpg', 1, '2025-04-20 15:04:02', NULL, '', '<p>恭城油茶之所以能在众多油茶中脱颖而出，还在于烹煮时间的精准拿捏。恰到好处的火候，使得油茶中的香气与味道达到了完美的平衡，既保留了油茶原有的野性与深度，又赋予了它更加细腻与和谐的口感。</p><p>当然，品尝恭城油茶，若能配以各式各样的佐食小吃，如米花、脆果、腌菜等，那将是一场味觉与视觉的双重盛宴。这些小吃不仅丰富了油茶的风味层次，更让每一次咀嚼都成为一次探索恭城饮食文化的奇妙旅程。如此，恭城油茶便不再仅仅是一杯饮品，而是一段值得细细品味的文化记忆。</p>', 1);
INSERT INTO `characteristic` VALUES (9, '荔浦扣肉', 'http://localhost:9999/uploads/448badb4-b060-4cab-a084-4a371bf64581.jpg', 1, '2025-04-20 15:04:31', NULL, '', '<p>荔浦扣肉，作为桂林传统宴席上一颗璀璨的明珠，其独特风味与精湛厨艺交相辉映，成为了无数食客心中的佳肴典范。这道菜精选桂林得天独厚的特产——荔浦芋头，搭配带皮五花肉，再佐以桂林腐乳及多种秘制佐料，经过大厨的精心烹调，方成就了这桌上一绝。</p><p>令人称奇的是，尽管五花肉看似肥美，但经过独特的烹饪处理，却能做到肥而不腻，入口即化；而瘦肉部分则嫩而不柴，恰到好处地保留了肉质的鲜美，即便是细嚼慢咽，也绝不会塞牙。</p>', 1);

-- ----------------------------
-- Table structure for collect
-- ----------------------------
DROP TABLE IF EXISTS `collect`;
CREATE TABLE `collect`  (
  `favorite_id` int NOT NULL AUTO_INCREMENT COMMENT '收藏ID',
  `user` int NULL DEFAULT NULL COMMENT '用户',
  `characteristic` int NULL DEFAULT NULL COMMENT '特色',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  `category` int NULL DEFAULT NULL COMMENT '特色类型',
  PRIMARY KEY (`favorite_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 17 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '收藏' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of collect
-- ----------------------------
INSERT INTO `collect` VALUES (14, -2090684414, 6, NULL, NULL, NULL, 1);
INSERT INTO `collect` VALUES (15, -2090684414, 8, NULL, NULL, NULL, 1);
INSERT INTO `collect` VALUES (16, -2090684414, 4, NULL, NULL, NULL, 4);

-- ----------------------------
-- Table structure for comment
-- ----------------------------
DROP TABLE IF EXISTS `comment`;
CREATE TABLE `comment`  (
  `comment_id` int NOT NULL AUTO_INCREMENT COMMENT '评论ID',
  `comment_user` int NULL DEFAULT NULL COMMENT '评论用户',
  `comment_objective` int NULL DEFAULT NULL COMMENT '评论目标',
  `comment_content` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '评论内容',
  `score` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '评分',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  PRIMARY KEY (`comment_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '评论' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of comment
-- ----------------------------
INSERT INTO `comment` VALUES (1, 6, 1, '11', '1', NULL, NULL, '');
INSERT INTO `comment` VALUES (2, 6, 1, '1111111', '5', '2025-04-13 05:29:51', NULL, NULL);
INSERT INTO `comment` VALUES (3, 6, 1, '111', '5', '2025-04-13 05:30:32', NULL, NULL);
INSERT INTO `comment` VALUES (4, 6, NULL, '是的', '4', '2025-04-13 05:47:25', NULL, NULL);
INSERT INTO `comment` VALUES (5, 6, NULL, '是的', '4', '2025-04-13 05:47:33', NULL, NULL);
INSERT INTO `comment` VALUES (6, 6, NULL, '是的', '5', '2025-04-13 05:48:13', NULL, NULL);
INSERT INTO `comment` VALUES (7, 6, NULL, '是的', '5', '2025-04-13 05:48:54', NULL, NULL);
INSERT INTO `comment` VALUES (8, 6, 1, '是', '4', '2025-04-13 05:49:32', NULL, NULL);
INSERT INTO `comment` VALUES (9, 6, 1, '111', '5', '2025-04-13 05:50:12', NULL, NULL);
INSERT INTO `comment` VALUES (10, 6, 1, '111111111111', '5', '2025-04-13 05:50:19', NULL, NULL);
INSERT INTO `comment` VALUES (11, 6, 1, '11111111111111111111111111', '5', '2025-04-13 05:50:24', NULL, NULL);
INSERT INTO `comment` VALUES (12, 6, 1, '222222222222', '5', '2025-04-13 05:50:54', NULL, NULL);
INSERT INTO `comment` VALUES (13, 6, 2, '好看', '5', '2025-04-13 07:34:39', NULL, NULL);

-- ----------------------------
-- Table structure for featured_classification
-- ----------------------------
DROP TABLE IF EXISTS `featured_classification`;
CREATE TABLE `featured_classification`  (
  `classification_id` int NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `classification_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '分类名称',
  `category_cover` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '分类封面',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  PRIMARY KEY (`classification_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '特色分类' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of featured_classification
-- ----------------------------
INSERT INTO `featured_classification` VALUES (1, '美食', 'http://localhost:9999/uploads/adf64363-a3cb-45de-9815-cddb0a587725.jpg', '2025-04-01 20:55:03', NULL, '');
INSERT INTO `featured_classification` VALUES (2, '游玩', 'http://localhost:9999/uploads/9d37698e-5993-4c2f-b2d1-97c03c62c08e.jpg', '2025-04-01 20:55:07', NULL, '');
INSERT INTO `featured_classification` VALUES (4, '产品', 'http://localhost:9999/uploads/0284a7a3-0d24-4dad-9864-c7f0ce063afd.jpg', '2025-04-01 20:55:11', NULL, '');

-- ----------------------------
-- Table structure for hometown
-- ----------------------------
DROP TABLE IF EXISTS `hometown`;
CREATE TABLE `hometown`  (
  `hometown_id` int NOT NULL AUTO_INCREMENT COMMENT '家乡ID',
  `city_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '城市名称',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  PRIMARY KEY (`hometown_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '家乡' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of hometown
-- ----------------------------
INSERT INTO `hometown` VALUES (1, '桂林', NULL, NULL, '');
INSERT INTO `hometown` VALUES (2, '南宁', NULL, NULL, '');
INSERT INTO `hometown` VALUES (3, '柳州', NULL, NULL, '');
INSERT INTO `hometown` VALUES (4, '北海', NULL, NULL, '');

-- ----------------------------
-- Table structure for menu
-- ----------------------------
DROP TABLE IF EXISTS `menu`;
CREATE TABLE `menu`  (
  `menu_id` bigint NOT NULL AUTO_INCREMENT,
  `menu_path` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `menu_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `menu_key` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `menu_url` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT NULL,
  `update_time` datetime NULL DEFAULT NULL,
  `is_deleted` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 9 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of menu
-- ----------------------------
INSERT INTO `menu` VALUES (1, '/user', '用户查询', '', NULL, NULL, NULL, NULL);
INSERT INTO `menu` VALUES (2, '/user/add', '用户新增', '', NULL, NULL, NULL, NULL);
INSERT INTO `menu` VALUES (3, '/user/delete', '用户删除', '', NULL, NULL, NULL, NULL);
INSERT INTO `menu` VALUES (4, '/user/update', '用户修改', '', NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for news_info
-- ----------------------------
DROP TABLE IF EXISTS `news_info`;
CREATE TABLE `news_info`  (
  `information_id` int NOT NULL AUTO_INCREMENT COMMENT '资讯ID',
  `news_title` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '资讯标题',
  `news_style` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '资讯分类',
  `news_cover` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '资讯封面',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否删除',
  `publisher` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '发布人',
  `news_content` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '资讯内容',
  `hometown_id` int NULL DEFAULT NULL COMMENT '家乡',
  PRIMARY KEY (`information_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '资讯' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of news_info
-- ----------------------------
INSERT INTO `news_info` VALUES (1, '广西三月三 越夜越美丽｜4月3日晚8点，一起来邂逅“夜桂林”的浪漫!', '本地新闻', 'http://localhost:9999/uploads/2ce7c39b-aa20-4a45-867c-bd71195d1559.jpg', '2025-04-01 21:38:26', NULL, '', '管理员', '<p><span style=\"background-color: transparent; color: rgb(0, 0, 0);\"><img src=\"https://static.gltvs.cn:44338/image/uploadpic/20250403/ae9d5178af74ff1dce9453691c2d65bf.jpg\"></span></p>', 1);
INSERT INTO `news_info` VALUES (2, '“桂林好美下次再来”！知名演员发布旅行vlog超火超惊艳', '文化活动', 'http://localhost:9999/uploads/ccaa7f3e-201c-453f-b1d5-a91048d87afe.jpg', '2025-04-20 14:56:45', NULL, '', '管理员', '<p class=\"ql-align-center\">桂林向来</p><p class=\"ql-align-center\">是适合打卡的山水画廊</p><p class=\"ql-align-center\">来到桂林能欣赏到</p><p class=\"ql-align-center\">漓江的碧波荡漾</p><p class=\"ql-align-center\">阳朔的田园风光</p><p class=\"ql-align-center\">龙脊的层层梯田</p><p class=\"ql-align-center\">……</p><p class=\"ql-align-center\">还能品尝独具特色的桂林美食</p><p class=\"ql-align-center\">这些都是不可错过的美好体验！</p><p class=\"ql-align-center\"><img src=\"https://static.gxrb.com.cn/image/uploadpic/20230112/cea774a51a0f8ad5cd303e4cdc5c15cd.jpg\"></p><p class=\"ql-align-justify\">	<span style=\"color: rgb(0, 68, 221);\">资料图。来源：南国早报</span></p><p class=\"ql-align-center\">4月15、17日</p><p class=\"ql-align-center\">知名演员张馨予</p><p class=\"ql-align-center\">在自己的抖音、微博</p><p class=\"ql-align-center\">发布了她自己在</p><p class=\"ql-align-center\">桂林阳朔兴坪漓江风景区</p><p class=\"ql-align-center\">游玩的视频</p><p class=\"ql-align-center\">并配文“又来大广西了”</p><p><br></p>', 1);

-- ----------------------------
-- Table structure for role
-- ----------------------------
DROP TABLE IF EXISTS `role`;
CREATE TABLE `role`  (
  `role_id` bigint NOT NULL AUTO_INCREMENT,
  `role_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `role_key` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`role_id`) USING BTREE,
  UNIQUE INDEX `UK_iubw515ff0ugtm28p8g3myt0h`(`role_name`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 15 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of role
-- ----------------------------
INSERT INTO `role` VALUES (1, '管理员', NULL);
INSERT INTO `role` VALUES (2, '普通角色', NULL);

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
INSERT INTO `role_menu` VALUES (13, 1);
INSERT INTO `role_menu` VALUES (14, 1);

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `password` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `username` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `status` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT 'success',
  `age` int NULL DEFAULT NULL COMMENT '年龄',
  `phone` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '手机',
  `gender` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '性别',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `UK_sb8bbouer5wak8vyiiy4pf2bx`(`username`) USING BTREE
) ENGINE = MyISAM AUTO_INCREMENT = 16 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (7, 'admin', 'admin', 'success', 31, NULL, 'male');
INSERT INTO `user` VALUES (6, '111111111111111111111111', 'user', 'success', 31, '1461214121', 'female');
INSERT INTO `user` VALUES (-2090684414, 'user1', 'user1', 'success', 31, NULL, 'female');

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
INSERT INTO `user_role` VALUES (-853360638, 1);
INSERT INTO `user_role` VALUES (-18694142, 1);
INSERT INTO `user_role` VALUES (-18694142, 2);
INSERT INTO `user_role` VALUES (1, 1);
INSERT INTO `user_role` VALUES (6, 1);
INSERT INTO `user_role` VALUES (7, 1);
INSERT INTO `user_role` VALUES (7, 2);
INSERT INTO `user_role` VALUES (9, 2);
INSERT INTO `user_role` VALUES (12, 1);

SET FOREIGN_KEY_CHECKS = 1;
