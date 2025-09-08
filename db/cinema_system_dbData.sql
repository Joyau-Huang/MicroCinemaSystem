-- MySQL dump 10.13  Distrib 8.0.30, for Win64 (x86_64)
--
-- Host: localhost    Database: cinema_system
-- ------------------------------------------------------
-- Server version	8.0.30

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `box`
--

DROP TABLE IF EXISTS `box`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `box` (
  `id` int NOT NULL AUTO_INCREMENT,
  `movie_hall` int DEFAULT NULL COMMENT '这个包厢属于哪个影厅（这里填id）',
  `type` varchar(5) DEFAULT NULL COMMENT '包厢类型',
  `capacity` tinyint unsigned DEFAULT NULL COMMENT '可容纳人数',
  `price` decimal(10,2) DEFAULT NULL COMMENT '该包厢每小时的价格',
  `pic` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '图片',
  `name` varchar(20) DEFAULT NULL COMMENT '包厢名称',
  `status` tinyint unsigned DEFAULT NULL COMMENT '是否正常营业，0不正常',
  `description` text COMMENT '包厢环境描述',
  `number` int DEFAULT '0' COMMENT '订购人次',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='包厢信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `box`
--

LOCK TABLES `box` WRITE;
/*!40000 ALTER TABLE `box` DISABLE KEYS */;
INSERT INTO `box` VALUES (1,1,'中包',4,32.00,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/e24ea834-f61e-420b-a631-7e9f324d2313.jpeg','梦幻空间包厢',1,'太空主题包厢',1),(2,2,'小包',2,30.00,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/038358f7-1942-4b3f-9c35-fa52223fbac4.jpeg','梦幻空间包厢',1,'太空主题包厢',0),(3,1,'中包',4,55.00,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/3d921562-2cae-43a1-9e8f-21deea87543a.jpg','遨游宇宙包厢',1,'沉浸式体验遨游太空的感觉',1),(5,2,'小包',2,50.00,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/6b87a78a-7a95-4c56-a339-3da1a792e131.jpg','新式包厢',1,'最新款，舒适度极佳',1),(6,2,'大包',6,40.00,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/6bbfa8db-6430-4147-aff4-d699e02dca35.png','大床包厢',1,'内含大床，适合休息',1),(7,2,'中包',4,30.00,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/a613b3f2-20e9-49a5-9567-8859d35dae79.jpg','巨幕',1,'在保证私人静谧的同时，获取到不亚于专业影院的观影体验',0),(8,1,'大包',10,100.00,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/c067017e-ef39-4951-9a22-9226ce1baae0.jpg','商务包厢',1,'可与伙伴一起享受',1),(9,1,'小包',2,50.00,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/4681699b-4ddb-43f0-b9ac-0c89d386b85a.png','科技感包厢',1,'浓浓的科技感，让您沉浸其中',1),(12,3,'中包',4,80.00,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/7e2a0f61-492f-4b0e-9141-b9c521e69b6b.png','中式商务',1,'内有餐桌，可以用餐哦',1),(14,13,'小包',2,30.00,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/038358f7-1942-4b3f-9c35-fa52223fbac4.jpeg','梦幻空间包厢',1,'太空主题包厢',0),(15,13,'中包',4,55.00,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/3d921562-2cae-43a1-9e8f-21deea87543a.jpg','遨游宇宙包厢',1,'沉浸式体验遨游太空的感觉',1),(16,13,'小包',2,50.00,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/6b87a78a-7a95-4c56-a339-3da1a792e131.jpg','新式包厢',1,'最新款，舒适度极佳',0),(17,13,'大包',6,40.00,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/6bbfa8db-6430-4147-aff4-d699e02dca35.png','大床包厢',1,'内含大床，适合休息',2),(18,13,'中包',4,30.00,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/a613b3f2-20e9-49a5-9567-8859d35dae79.jpg','巨幕',1,'在保证私人静谧的同时，获取到不亚于专业影院的观影体验',0),(19,13,'大包',10,100.00,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/c067017e-ef39-4951-9a22-9226ce1baae0.jpg','商务包厢',1,'可与伙伴一起享受',1),(20,4,'中包',4,80.00,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/7e2a0f61-492f-4b0e-9141-b9c521e69b6b.png','中式商务',1,'内有餐桌，可以用餐哦',0);
/*!40000 ALTER TABLE `box` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `commoncheck`
--

DROP TABLE IF EXISTS `commoncheck`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `commoncheck` (
  `id` int NOT NULL AUTO_INCREMENT,
  `emp_id` int DEFAULT NULL COMMENT '发送者id',
  `content` text COMMENT '内容正文',
  `finished` tinyint DEFAULT '0' COMMENT '是否已经处理，0未处理，1已经处理，2被驳回',
  `create_time` datetime DEFAULT NULL COMMENT '提交时间',
  `finish_time` datetime DEFAULT NULL COMMENT '处理时间',
  `finish_id` int DEFAULT NULL COMMENT '处理者的id,这里的处理只能是高级管理员进行',
  `del_flag` tinyint DEFAULT NULL COMMENT '是否被逻辑删除，1被删除',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `reason` varchar(255) DEFAULT NULL COMMENT '高管添加的的批注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='通用审核表，用于影厅管理员向高级管理员发送待审核的消息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `commoncheck`
--

LOCK TABLES `commoncheck` WRITE;
/*!40000 ALTER TABLE `commoncheck` DISABLE KEYS */;
INSERT INTO `commoncheck` VALUES (1,1,'<p><u><strong>这是一个待审核的内容，看看内容能否正确接收</strong></u></p><p><br></p><pre><code class=\"language-javascript\">\n&lt;scrpt&gt; \n    console.log(\'Hello, word\')\n&lt;/script&gt;</code></pre><p>😳</p><p><a href=\"www.baidu.com\" target=\"_blank\">入口</a></p><table style=\"width: auto;\"><tbody><tr><th colSpan=\"1\" rowSpan=\"1\" width=\"auto\">姓名</th><th colSpan=\"1\" rowSpan=\"1\" width=\"auto\">年龄</th></tr><tr><td colSpan=\"1\" rowSpan=\"1\" width=\"auto\">张三</td><td colSpan=\"1\" rowSpan=\"1\" width=\"auto\">23</td></tr></tbody></table><p><img src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/emailPic/8f2179e2-7cac-4ddf-adeb-cef558531292.gif\" alt=\"\" data-href=\"\" style=\"width: 216.00px;height: 216.00px;\"/></p><p>看看视频能播放不</p><p><br></p><div data-w-e-type=\"video\" data-w-e-is-void>\n<video poster=\"\" controls=\"true\" width=\"auto\" height=\"auto\"><source src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/emailPic/video/7cbd54a5-25ea-4dc8-9092-848c118b6853.mp4\" type=\"video/mp4\"/></video>\n</div><p><br></p>',1,'2025-03-13 19:48:59','2025-03-16 09:35:40',1,0,'第一次提交',NULL),(2,1,'<p>这是一个测试内容</p>',0,'2025-03-15 13:35:46','2025-03-15 17:50:27',1,0,'第二次提交','驳回批注'),(3,2,'<p>这个通知用来测试AOP日志能否被正确记录</p>',0,'2025-03-20 22:49:38',NULL,NULL,0,'测试日志信息',NULL);
/*!40000 ALTER TABLE `commoncheck` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `demo_optimisticlock`
--

DROP TABLE IF EXISTS `demo_optimisticlock`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `demo_optimisticlock` (
  `id` int NOT NULL AUTO_INCREMENT,
  `stock` int NOT NULL COMMENT '库存',
  `goods` varchar(255) NOT NULL COMMENT '商品名称',
  `version` int NOT NULL DEFAULT '0' COMMENT '版本号（乐观锁实现）',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `demo_optimisticlock`
--

LOCK TABLES `demo_optimisticlock` WRITE;
/*!40000 ALTER TABLE `demo_optimisticlock` DISABLE KEYS */;
INSERT INTO `demo_optimisticlock` VALUES (1,30,'无名商品',0);
/*!40000 ALTER TABLE `demo_optimisticlock` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `email`
--

DROP TABLE IF EXISTS `email`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `email` (
  `id` int NOT NULL AUTO_INCREMENT,
  `title` varchar(50) DEFAULT NULL COMMENT '邮件标题',
  `to` varchar(20) DEFAULT NULL COMMENT '发送到的邮箱',
  `content` text COMMENT '邮件正文',
  `create_time` datetime NOT NULL COMMENT '发送时间',
  `sender` int DEFAULT NULL COMMENT '邮件发送者',
  `role` tinyint DEFAULT NULL COMMENT '发送邮件的是哪个角色',
  `toId` int DEFAULT NULL COMMENT '接收到的人的id,这个人可以是任意角色',
  `toRole` tinyint DEFAULT NULL COMMENT '接收到的人的角色',
  `removed` tinyint DEFAULT NULL COMMENT '逻辑删除，1代表没有删除，0代表被逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='邮件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `email`
--

LOCK TABLES `email` WRITE;
/*!40000 ALTER TABLE `email` DISABLE KEYS */;
INSERT INTO `email` VALUES (1,'测试邮件002','joyau5214@gmail.com','<p>看看没有带附件的邮件发送成功了没002</p><p>😜</p><table style=\"width: auto;\"><tbody><tr><th colSpan=\"1\" rowSpan=\"1\" width=\"auto\">1</th><th colSpan=\"1\" rowSpan=\"1\" width=\"auto\">2</th></tr><tr><td colSpan=\"1\" rowSpan=\"1\" width=\"auto\">2</td><td colSpan=\"1\" rowSpan=\"1\" width=\"auto\">1</td></tr></tbody></table><pre><code >Hello World</code></pre><p><img src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/emailPic/b46c311c-d92c-40ae-8f31-f9d1fe4fd67a.jpg\" alt=\"\" data-href=\"\" style=\"width: 161.00px;height: 159.64px;\"/></p>','2025-01-21 21:09:07',1,1,1,0,1),(2,'csb测试邮件 - loading','3543520679@qq.com','<p>Hello World!</p><p><br></p>','2025-01-21 23:00:03',1,1,1,0,1),(3,'系统通知-给奶龙','3543520679@qq.com','<p>我是奶龙，我才是奶龙</p><p><img src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/emailPic/83554174-d2c0-4ad7-93f5-d7e3b6fd88ba.gif\" alt=\"\" data-href=\"\" style=\"\"/></p>','2025-02-28 21:56:52',1,1,2,0,1),(4,'测试邮件','3543520679@qq.com','<p><span style=\"font-size: 22px;\">看看附件发送了没</span></p>','2025-03-02 17:53:58',1,1,1,0,1),(5,'附件最终测试','3543520679@qq.com','<p>看看附件能否打开</p>','2025-03-02 18:32:34',1,1,2,0,1),(6,'附件添加后缀名','3543520679@qq.com','<p>看看附件能否打开</p>','2025-03-02 18:36:19',1,1,2,0,1),(7,'测试001','3090005043@qq.com','<p>测试数据</p><p><img src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/emailPic/07b88c77-ad64-42e4-b0bf-fc979485f8a8.gif\" alt=\"\" data-href=\"\" style=\"\"/></p>','2025-04-19 00:00:29',1,1,1,0,1);
/*!40000 ALTER TABLE `email` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `employee`
--

DROP TABLE IF EXISTS `employee`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employee` (
  `id` int NOT NULL AUTO_INCREMENT,
  `job_number` varchar(20) NOT NULL COMMENT '工号，用于登录',
  `name` varchar(10) DEFAULT NULL COMMENT '姓名',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '密码',
  `gender` tinyint DEFAULT NULL COMMENT '性别,1男0女',
  `phone` varchar(15) DEFAULT NULL COMMENT '电话号码',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '头像',
  `movie_hall` int NOT NULL COMMENT '影厅的id',
  `age` int DEFAULT NULL COMMENT '年龄',
  `role` tinyint DEFAULT NULL COMMENT '角色，0： 用户 1：高级管理员 2：影厅管理员；3：普通员工',
  `email` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '员工邮箱',
  `status` tinyint DEFAULT NULL COMMENT '状态， 1正常',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=26 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='员工表（影厅管理员和普通员工）';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `employee`
--

LOCK TABLES `employee` WRITE;
/*!40000 ALTER TABLE `employee` DISABLE KEYS */;
INSERT INTO `employee` VALUES (1,'test_001','孙悟空','123',1,'15180015768','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/%E5%AD%99%E6%82%9F%E7%A9%BA.jpg',1,23,2,'234@qq.com',1),(2,'test_002','猪八戒','123',1,'15112345678','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/%E7%8C%AA%E5%85%AB%E6%88%92.jpg',1,24,3,'',0),(3,'test_003','唐三藏','123',1,'15112345679','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/%E5%94%90%E5%83%A7.png',1,26,3,'123@qq.com',1),(4,'test_004','沙悟净','123',1,'15112345678','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/%E6%B2%99%E6%82%9F%E5%87%80.jpg',1,26,3,NULL,1),(5,'fantasyj3p7Ufhb','David','WkAy1Q',1,NULL,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/david.png',2,21,2,NULL,1),(7,'fantasyscSp5lsI','zhangSan','_2LTV6',1,'13812345678','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/zhangsan.png',2,23,3,'3543521234@qq.com',1),(9,'fantasy0GmhWwIP','lisi','8h9UJF',1,'13534567832','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/lisi.png',2,24,3,'3543521234@qq.com',1),(10,'fantasyO$v4H020','chenJie','UlI_o$',0,'13765431234','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/chengJie.png',2,25,3,'3543567345@qq.com',1),(11,'fantasyT_TeAxvw','喜羊羊','eXDhu7',1,'13734561234','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/XYY.jpg',3,21,2,'3542137890@qq.com',1),(12,'fantasyeYkCrOSF','美羊羊','VX3DRz',0,'18712345678','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/MYY.jpg',3,21,3,'3567321234@qq.com',1),(13,'fantasyEQfHUGVz','懒羊羊','$CeOkw',1,'13765431234','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/LYY.jpg',3,18,3,'3563421234@qq.com',1),(14,'fantasy4FrbIVBo','沸羊羊','WYC8E$',1,'13565431234','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/FYY.jpg',3,22,3,'3542130987@qq.com',1),(15,'fantasy6bvrYCGE','光头强','Qmctqo',1,'13876541234','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/%E5%85%89%E5%A4%B4%E5%BC%BA.jpg',4,23,2,'3541230987@qq.com',1),(16,'fantasyJZe3BHU8','熊大','7i1EAF',1,'13766354321','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/%E7%86%8A%E5%A4%A7.jpg',4,20,3,'3543523456@qq.com',1),(17,'fantasygi2B5aW$','翠花','i_jI6X',0,'13763421234','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/%E7%BF%A0%E8%8A%B1.jpg',4,20,3,'3424001234@qq.com',1),(18,'fantasy1A$4583_','熊二','vNSk1$',1,'13763421234','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/%E7%86%8A%E4%BA%8C.jpg',4,20,3,'3514320978@qq.com',1),(19,'fantasyBjhptAiK','东方求败','iuC1u5',1,'13567872345','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/%E4%B8%9C%E6%96%B9%E6%B1%82%E8%B4%A51.jpg',5,20,2,'3562317890@qq.com',1),(20,'fantasyYZZLvXcG','乱臣贼子','y6W4_R',1,'13766354231','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/%E4%B9%B1%E8%87%A3%E8%B4%BC%E5%AD%90.jpg',5,20,3,'3543780954@qq.com',1),(21,'fantasyitaTJ$i6','橙留香','Wt_rCl',1,'15398763452','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/%E6%A9%99%E7%95%99%E9%A6%99.jpg',6,19,2,'3564321234@qq.com',1),(22,'fantasyYq0q8EJS','陆小果','iVh5qi',1,'13788753452','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/%E9%99%86%E5%B0%8F%E6%9E%9C.jpg',6,20,3,'3543525643@qq.com',1),(23,'fantasyw3zo1kX4','菠萝吹雪','MEmoPF',1,'15787324532','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/%E8%8F%A0%E8%90%9D%E5%90%B9%E9%9B%AA.jpg',6,21,3,'3542098735@qq.com',1),(24,'fantasy5epo_uTC','梨花诗','91agjF',0,'13765431239','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/empAvatar/empAvatar/%E6%A2%A8%E8%8A%B1%E8%AF%97.jpg',6,20,3,'3542097863@qq.com',1),(25,'beijingAdmin','哆啦A梦','123',1,'15378901234','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/d3e18736-2094-4faa-a3c8-b9f5b9cc281e.jpg',13,18,2,'3090005043@qq.com',1);
/*!40000 ALTER TABLE `employee` ENABLE KEYS */;
UNLOCK TABLES;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'STRICT_TRANS_TABLES,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `empName_trigger_movieHall` AFTER UPDATE ON `employee` FOR EACH ROW begin
update movie_hall set admin_name = new.name where movie_hall.admin_id = new.id;
end */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `film_review`
--

DROP TABLE IF EXISTS `film_review`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `film_review` (
  `id` int NOT NULL AUTO_INCREMENT,
  `comment` text COMMENT '评论内容',
  `user_id` int DEFAULT NULL COMMENT '评论发布者的id',
  `user_name` varchar(15) DEFAULT NULL COMMENT '发布者的名称（昵称）',
  `user_avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '发布者的头像',
  `foreign_id` int DEFAULT NULL COMMENT '该评论关联的是哪部电影',
  `target` int DEFAULT NULL COMMENT '给哪个用户进行回复（此处存储用户id）',
  `target_name` varchar(15) DEFAULT NULL COMMENT '被回复用户的名字',
  `target_avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '被回复用户的头像',
  `pid` int DEFAULT NULL COMMENT '用于自关联，父级评论的id',
  `create_time` datetime DEFAULT NULL COMMENT '发表时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=33 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='影评表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `film_review`
--

LOCK TABLES `film_review` WRITE;
/*!40000 ALTER TABLE `film_review` DISABLE KEYS */;
INSERT INTO `film_review` VALUES (23,'我是奶浓，我来抢沙发了',2,'奶龙','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/d3fb8502-fe23-470d-a2f7-e22584ecbd19.jpg',14,NULL,'','',NULL,'2025-03-10 12:45:35'),(24,'有人看过这部电影吗',2,'奶龙','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/d3fb8502-fe23-470d-a2f7-e22584ecbd19.jpg',14,NULL,'','',NULL,'2025-03-10 12:45:57'),(25,'有的兄弟，有的👌',16,'GG_Bond','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/954a20a2-e581-4835-8586-a8399cd72e9e.png',14,2,'奶龙','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/d3fb8502-fe23-470d-a2f7-e22584ecbd19.jpg',24,'2025-03-10 12:46:30'),(26,'怎么说',2,'奶龙','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/d3fb8502-fe23-470d-a2f7-e22584ecbd19.jpg',14,16,'GG_Bond','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/954a20a2-e581-4835-8586-a8399cd72e9e.png',24,'2025-03-10 12:47:16'),(27,'包好看的😃',16,'GG_Bond','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/954a20a2-e581-4835-8586-a8399cd72e9e.png',14,2,'奶龙','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/d3fb8502-fe23-470d-a2f7-e22584ecbd19.jpg',24,'2025-03-10 12:48:24'),(32,'中国最好的战争片之一😭',16,'GG_Bond','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/954a20a2-e581-4835-8586-a8399cd72e9e.png',68,NULL,'','',NULL,'2025-03-18 20:54:36');
/*!40000 ALTER TABLE `film_review` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `lbt`
--

DROP TABLE IF EXISTS `lbt`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `lbt` (
  `id` int NOT NULL,
  `name` varchar(100) DEFAULT NULL COMMENT '文件名',
  `url` varchar(255) DEFAULT NULL COMMENT '文件路径',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='轮播图表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `lbt`
--

LOCK TABLES `lbt` WRITE;
/*!40000 ALTER TABLE `lbt` DISABLE KEYS */;
INSERT INTO `lbt` VALUES (1,'轮播图01.jpg','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/logo/6f1c29b5-14c1-412a-a198-0a68aca3f85e.jpg'),(2,'轮播图02.jpg','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/logo/6a601e37-7c0a-49b6-9f61-7c9859b541be.jpg'),(3,'轮播图03.jpg','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/logo/e9ce4f93-9c4f-46bf-9a3c-20db090c68fa.jpg');
/*!40000 ALTER TABLE `lbt` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `membership`
--

DROP TABLE IF EXISTS `membership`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `membership` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '会员名称',
  `price` decimal(7,2) DEFAULT NULL COMMENT '价格',
  `discount` decimal(3,2) DEFAULT NULL COMMENT '折扣',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '描述',
  `period` int DEFAULT NULL COMMENT '周期，天数',
  `prefix` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '会员号前缀，需要唯一',
  `type` tinyint unsigned DEFAULT NULL COMMENT '会员类型，零食1， 影视2，联合3',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='会员表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `membership`
--

LOCK TABLES `membership` WRITE;
/*!40000 ALTER TABLE `membership` DISABLE KEYS */;
INSERT INTO `membership` VALUES (1,'普通零食会员',9.99,0.90,'所有零食九折优惠',30,'3306001',1),(2,'普通影视会员',12.99,0.90,'所有电影资源九折优惠',30,'6379001',2),(3,'影视零食联合会员_标准版',20.90,0.90,'全场资源九折优惠',33,'8848001',3),(4,'至尊零食会员',99.90,0.75,'全场零食低至七五折',30,'3306002',1),(5,'至尊影视会员',79.90,0.80,'影视资源全场八折',30,'6379002',2),(7,'影视零食联合会员_增强版',90.00,0.80,'全场资源八折起售',50,'8848002',3);
/*!40000 ALTER TABLE `membership` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `membership_orders`
--

DROP TABLE IF EXISTS `membership_orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `membership_orders` (
  `id` int NOT NULL AUTO_INCREMENT,
  `orders_number` varchar(255) DEFAULT NULL COMMENT '订单号',
  `status` int DEFAULT NULL COMMENT '状态，0待支付， 1已支付',
  `create_time` datetime DEFAULT NULL COMMENT '下单时间（不是付款时间，因为这张表中还有没付款的订单）',
  `user_name` varchar(255) DEFAULT NULL COMMENT '下单用户的名称',
  `user_phone` varchar(20) DEFAULT NULL COMMENT '下单用户的手机号',
  `membership_id` int DEFAULT NULL COMMENT '购买的是哪个会员, id',
  `membership_name` varchar(255) DEFAULT NULL COMMENT '购买的会员的名称',
  `price` decimal(10,2) DEFAULT NULL COMMENT '商品价格',
  `pay_channel` varchar(255) DEFAULT NULL COMMENT '支付通道的名称',
  `pay_time` datetime DEFAULT NULL COMMENT '支付时间',
  `orders_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '订单类型，默认值（会员购买）',
  `pay_id` varchar(255) DEFAULT NULL COMMENT '第三方支付成功后返回的支付id',
  `user_id` int DEFAULT NULL COMMENT '下单用户的id',
  `expire_time` datetime DEFAULT NULL COMMENT '订单过期时间，为创建时间加15分钟',
  `finished` tinyint DEFAULT NULL COMMENT '订单是否已完成，0未完成，1已完成',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='会员订单表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `membership_orders`
--

LOCK TABLES `membership_orders` WRITE;
/*!40000 ALTER TABLE `membership_orders` DISABLE KEYS */;
INSERT INTO `membership_orders` VALUES (4,'250214154129461003',1,'2025-02-14 15:41:29','ikun','13766358347',5,'至尊影视会员',79.90,'支付宝支付','2025-02-14 15:42:12','会员购买','2025021422001419330505053761',1,NULL,1),(9,'250228160231321000',1,'2025-02-28 16:02:31','ikun','13766358347',1,'普通零食会员',9.99,'支付宝支付','2025-02-28 16:03:18','会员购买','2025022822001419330505172733',1,'2025-02-28 16:17:31',1),(10,'250228175820011000',1,'2025-02-28 17:58:20','ikun','13766358347',7,'影视零食联合会员_增强版',90.00,'支付宝支付','2025-02-28 17:58:47','会员购买','2025022822001419330505176510',1,'2025-02-28 18:13:20',1),(12,'250316191859621000',1,'2025-03-16 19:19:00','奶龙','13766358348',1,'普通零食会员',9.99,'支付宝支付','2025-03-16 19:20:58','会员购买','2025031622001419330505325014',2,'2025-03-16 19:34:00',1),(13,'250318202310331001',1,'2025-03-18 20:23:10','ikun','13766358347',4,'至尊零食会员',99.90,'微信支付','2025-03-18 20:23:29','会员购买','weChat249119',1,'2025-03-18 20:38:10',1),(14,'250418022817781002',1,'2025-04-18 02:28:18','高人','13754321765',7,'影视零食联合会员_增强版',90.00,'支付宝支付','2025-04-18 02:29:01','会员购买','2025041822001419330505625654',28,'2025-04-18 02:43:18',1),(15,'250419014133521003',1,'2025-04-19 01:41:34','高人','13754321765',4,'至尊零食会员',99.90,'微信支付','2025-04-19 01:41:40','会员购买','weChat575902',28,'2025-04-19 01:56:34',1),(16,'250419151453191000',1,'2025-04-19 15:14:53','user001','13766358347',1,'普通零食会员',9.99,'支付宝支付','2025-04-19 15:15:24','会员购买','2025041922001419330505637952',30,'2025-04-19 15:29:53',1);
/*!40000 ALTER TABLE `membership_orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `movie`
--

DROP TABLE IF EXISTS `movie`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `movie` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(20) DEFAULT NULL COMMENT '电影名称',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci COMMENT '电影简介',
  `director` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '导演名称',
  `actor` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '主演列表',
  `type_id` int DEFAULT NULL COMMENT '电影类型id',
  `star` decimal(5,2) DEFAULT NULL COMMENT '本影院观众评分',
  `region_id` int DEFAULT NULL COMMENT '所属地区id',
  `release_time` int DEFAULT NULL COMMENT '发行年份,直接采用数值计数，不使用时间',
  `pic` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '封面图片,海报',
  `preview` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '预告片',
  `score` decimal(5,2) DEFAULT NULL COMMENT '官方评分',
  `partner` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '冗余字段，合作方名字',
  `type` varchar(10) DEFAULT NULL COMMENT '冗余字段，电影类型的真实值',
  `region` varchar(10) DEFAULT NULL COMMENT '冗余字段，电影所属地区的真实值',
  `partner_id` int DEFAULT NULL COMMENT '合作方的id',
  `count` int DEFAULT NULL COMMENT '多少人看过',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=152 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='电影资源表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `movie`
--

LOCK TABLES `movie` WRITE;
/*!40000 ALTER TABLE `movie` DISABLE KEYS */;
INSERT INTO `movie` VALUES (8,'千与千寻','千寻和爸爸妈妈一同驱车前往新家，在郊外的小路上不慎进入了神秘的隧道——他们去到了另外一个诡异世界—一个中世纪的小镇。远处飘来食物的香味，爸爸妈妈大快朵颐，孰料之后变成了猪！这时小镇上渐渐来了许多样子古怪、半透明的人。\n　　千寻仓皇逃出，一个叫小白的人救了他，喂了她阻止身体消 失的药，并且告诉她怎样去找锅炉爷爷以及汤婆婆，而且必须获得一份工作才能不被魔法变成别的东西。\n　　千寻在小白的帮助下幸运地获得了一份在浴池打杂的工作。渐渐她不再被那些怪模怪样的人吓倒，并从小玲那儿知道了小白是凶恶的汤婆婆的弟子。\n　　一次，千寻发现小白被一群白色飞舞的纸人打伤，为了救受伤的小白，她用河神送给她的药丸驱出了小白身体内的封印以及守封印的小妖精，但小白还是没有醒过来。\n　　为了救小白，千寻又踏上了她的冒险之旅。','宫崎骏',' 柊瑠美 / 入野自由 / 夏木真理 / 菅原文太 / 中村彰男',8,NULL,5,2001,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/aa59e6a5-3839-4678-b2f7-e00e6a3bb0d1.jpg',NULL,9.40,'合作方1','动画','日本',1,0),(9,'美丽人生','犹太青年圭多（罗伯托·贝尼尼）邂逅美丽的女教师多拉（尼可莱塔·布拉斯基），他彬彬有礼的向多拉鞠躬：“早安！公主！”。历经诸多令人啼笑皆非的周折后，天遂人愿，两人幸福美满的生活在一起。\n　　然而好景不长，法西斯政权下，圭多和儿子被强行送往犹太人集中营。多拉虽没有犹太血统，毅然同行，与丈夫儿子分开关押在一个集中营里。聪明乐天的圭多哄骗儿子这只是一场游戏，奖品就是一辆大坦克，儿子快乐、天真的生活在纳粹的阴霾之中。尽管集中营的生活艰苦寂寞，圭多仍然带给他人很多快乐，他还趁机在纳粹的广播里问候妻子：“早安！公主！”\n　　法西斯政权即将倾覆，纳粹的集中营很快就要接受最后的清理，圭多编给儿子的游戏该怎么结束？他们一家能否平安的度过这黑暗的年代呢？','罗伯托·贝尼尼',' 罗伯托·贝尼尼 / 尼可莱塔·布拉斯基 / 乔治·坎塔里尼 / 朱斯蒂诺·杜拉诺 / 赛尔乔·比尼·布斯特里克',2,NULL,14,1997,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/18d4f161-0eeb-4bcf-94a0-ab14a8d3ae36.jpg',NULL,9.50,'合作方1','喜剧','意大利',1,0),(10,'这个杀手不太冷','　里昂（让·雷诺饰）是名孤独的职业杀手，受人雇佣。一天，邻居家小姑娘马蒂尔达（纳塔丽·波特曼饰)敲开他的房门，要求在他那里暂避杀身之祸。原来邻居家的主人是警方缉毒组的眼线，只因贪污了一小包毒品而遭恶警（加里·奥德曼饰）杀害全家的惩罚。马蒂尔达得到里昂的留救，幸免于难，并留在里昂那里。里昂教小女孩使枪，她教里昂法文，两人关系日趋亲密，相处融洽。\n　　女孩想着去报仇，反倒被抓，里昂及时赶到，将女孩救回。混杂着哀怨情仇的正邪之战渐次升级，更大的冲突在所难免……','吕克·贝松','让·雷诺 / 娜塔莉·波特曼 / 加里·奥德曼 / 丹尼·爱罗',5,NULL,10,1994,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/3d41f688-1cbf-4bc4-adb3-d3315256d890.jpg',NULL,9.40,'合作方1','犯罪','法国',1,0),(11,'霸王别姬','段小楼（张丰毅）与程蝶衣（张国荣）是一对打小一起长大的师兄弟，两人一个演生，一个饰旦，一向配合天衣无缝，尤其一出《霸王别姬》，更是誉满京城，为此，两人约定合演一辈子《霸王别姬》。但两人对戏剧与人生关系的理解有本质不同，段小楼深知戏非人生，程蝶衣则是人戏不分。\n　　段小楼在认为该成家立业之时迎娶了名妓菊仙（巩俐），致使程蝶衣认定菊仙是可耻的第三者，使段小楼做了叛徒，自此，三人围绕一出《霸王别姬》生出的爱恨情仇战开始随着时代风云的变迁不断升级，终酿成悲剧。','陈凯歌','张国荣，张丰毅，巩俐，葛优',13,NULL,1,1993,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/2cb75adc-6768-4a84-a6a2-96c018f862c6.jpg','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/da7d19fb-b97d-4095-95f2-41d6c82a4741.mp4',9.60,'合作方2','文艺','内地',2,0),(14,'阿甘正传','阿甘（汤姆·汉克斯 饰）于二战结束后不久出生在美国南方阿拉巴马州一个闭塞的小镇，他先天弱智，智商只有75，然而他的妈妈是一个性格坚强的女性，她常常鼓励阿甘“傻人有傻福”，要他自强不息。\n　　阿甘像普通孩子一样上学，并且认识了一生的朋友和至爱珍妮（罗宾·莱特·潘 饰），在珍妮 和妈妈的爱护下，阿甘凭着上帝赐予的“飞毛腿”开始了一生不停的奔跑。\n　　阿甘成为橄榄球巨星、越战英雄、乒乓球外交使者、亿万富翁，但是，他始终忘不了珍妮，几次匆匆的相聚和离别，更是加深了阿甘的思念。','罗伯特·泽米吉斯',' 汤姆·汉克斯 / 罗宾·怀特 / 加里·辛尼斯 / 麦凯尔泰·威廉逊 / 莎莉·菲尔德',3,8.50,4,1994,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/4283150a-acfd-452d-94bb-816bc2c64cad.jpg','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/1b50971e-9bb3-4979-a5d7-9d9105f47942.mp4',9.50,'合作方1','爱情','美国',1,1),(15,'让子弹飞','　民国年间，花钱捐得县长的马邦德（葛优 饰）携妻（刘嘉玲 饰）及随从走马上任。途经南国某地，遭劫匪张麻子（姜文 饰）一伙伏击，随从尽死，只夫妻二人侥幸活命。马为保命，谎称自己是县长的汤 师爷。为汤师爷许下的财富所动，张麻子摇身一变化身县长，带着手下赶赴鹅城上任。有道是天高皇帝远，鹅城地处偏僻，一方霸主黄四郎（周润发 饰）只手遮天，全然不将这个新来的县长放在眼里。张麻子痛打了黄的武教头（姜武 饰），黄则设计害死张的义子小六（张默 饰）。原本只想赚钱的马邦德，怎么也想不到竟会被卷入这场土匪和恶霸的角力之中。鹅城上空愁云密布，血雨腥风在所难免……\n　　本片根据马识途的小说《夜谭十记》中的《盗官记》一章改编。','姜文',' 姜文 / 葛优 / 周润发 / 刘嘉玲 / 陈坤',13,NULL,1,2010,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/89baf56f-46d8-4df8-ae9e-75227ee5da26.jpg','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/f05dfa82-1ffd-4528-bcca-8d87f4c6c425.mp4',9.20,'合作方1','文艺','内地',1,1),(16,'功夫','1940年代的上海，自小受尽欺辱的街头混混阿星（周星驰）为了能出人头地，可谓窥见机会的缝隙就往里钻，今次他盯上行动日益猖獗的黑道势力“斧头帮”，想借之大名成就大业。\n　　阿星假冒“斧头帮”成员试图在一个叫“猪笼城寨”的地方对居民敲诈，不想引来真的“斧头帮”与“猪笼城寨”居民的恩怨。“猪笼城寨”原是藏龙卧虎之处，居民中有许多身怀绝技者（元华、梁小龙等），他们隐藏于此本是为远离江湖恩怨，不想麻烦自动上身，躲都躲不及。而在观战正邪两派的斗争中，阿星逐渐领悟功夫的真谛。','周星驰',' 周星驰 / 元秋 / 元华 / 黄圣依 / 梁小龙 ',2,NULL,2,2004,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/16b0e569-343b-4f31-b227-62f998a5a79a.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/a9fbc4cd-ece5-4b8f-a5fb-032f69c380bc.mp4',8.90,'合作方1','喜剧','中国香港',1,0),(17,'影','战乱年代，群雄并起。割据一方的沛国安于现状，一任国主沛良（郑恺 饰）慨歌太平。要冲之地境州早年为强邻炎国借去，而今据而不还。沛国都督子虞（邓超 饰）前往讨伐，却中了对方大将杨苍（胡军 饰）的拖刀，重伤不愈。心有不甘的子虞暗中派出替身境州（邓超 饰）假扮自己，总理军政，内则使令夫人小艾（孙俪 饰）襄助。真假子虞切磋战法，寻求破解杨苍刀法的绝技。而另一方面，沛良恼怒子虞私自约战杨苍，不惜将妹妹青萍（关晓彤 饰）嫁于杨苍之子为妾媾和。淫雨霏霏，连日不开。境州上空，杀戮与机谋纠缠撕裂……','张艺谋',' 邓超 / 孙俪 / 郑恺 / 王千源 / 王景春',1,NULL,1,2018,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/8e7df37a-b3a4-4011-8bce-fd4604667d57.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/2cc03e76-026e-4982-8577-a728025ec57c.mp4',7.20,'合作方1','动作','内地',1,0),(18,'红海行动','中东国家伊维亚共和国发生政变，武装冲突不断升级。刚刚在索马里执行完解救人质任务的海军护卫舰临沂号，受命前往伊维亚执行撤侨任务。舰长高云（张涵予 饰）派出杨锐（张译 饰）率领的蛟龙突击队登陆战区，护送华侨安全撤离。谁知恐怖组织扎卡却将撤侨部队逼入交火区，一场激烈的战斗在所难免。与此同时，法籍华人记者夏楠（海清 饰）正在伊维亚追查威廉·柏森博士贩卖核原料的事实，而扎卡则突袭柏森博士所在的公司，意图抢走核原料。混战中，一名隶属柏森博士公司的中国员工成为人质。为了解救该人质，八名蛟龙队员必须潜入有150名恐怖分子的聚集点，他们用自己的信念和鲜血铸成中国军人顽强不屈的丰碑！','林超贤',' 张译 / 黄景瑜 / 海清 / 杜江 / 蒋璐霞',9,NULL,1,2018,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/4c9377b3-1c8d-440b-9a5e-5ffecaa785ec.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/42b4e94e-7ad3-4983-bcc7-3013bb466072.mp4',8.20,'合作方1','战争','内地',1,0),(19,'风声','1942年10月10日，汪伪政权举行了盛大的国民政府庆典。然而，一系列的军政要员遇刺事件，让身为特务处长王田香（王志文 饰）如坐针毡。在对女刺客（刘威葳 饰）的酷刑审问中，他获得了一条关键的情报——代号为老鬼的地下党已经混入了剿匪司令部。立功心切的王田香立刻向日本皇军特务机关长武田（黄晓明 饰）做了汇报。二人随即在裘庄布下了一个圈套，意图通过放出假消息逼老鬼现身。\n　　在被怀疑的对象中，有司令的侍从官白小年（苏有朋 饰）、军机处长金生火（英达 饰）、剿匪大队长吴志国（张涵予 饰）、译电组组长李宁玉（李冰冰 饰）以及行政收发专员顾晓梦（周迅 饰）。在怀疑与排查中，武田与王田香不择手段软硬兼施，然而事情的发展却出乎意料……','陈国富','周迅 / 李冰冰 / 张涵予 / 王志文 / 黄晓明 ',10,NULL,1,2009,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/707030d5-8a1e-45d7-b39c-0ab2fdd92822.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/4938a9dc-de23-4828-9d75-039063f6a742.mp4',8.40,'合作方1','悬疑','内地',1,0),(20,'1942','1942年，抗日战争与第二次世界大战正处于白热化阶段。燎原之火，生灵涂炭，天灾人祸，哀鸿遍野。当军事家和政治家的目光聚焦在一城一郭的征伐劫掠之时，几乎鲜少有人注意到古老的中原河南正爆发一场惨绝人寰的大旱灾。影片的主角老东家（张国立 饰），狡猾、市侩，典型的封建地主，可即便如此也无法对抗这史无前例的灾难，他被迫逃荒，亲眼见证着儿子、儿媳、老伴等亲人的种种死状。他的遭遇是三百万灾民的缩影，面对这群人的苦难，无论是高高在上的蒋委员长（陈道明 饰），还是深入民间报道灾难真相的美国记者白修德（阿德里安•布劳迪 Adrien Brody 饰），以及海内外的每一个人，如何能从这眼前的人间炼狱之景侧目。绝望无止的逃生坎途，中华民族多舛命运的苦难一斑……','冯小刚',' 张国立 / 张默 / 徐帆 / 李雪健 / 陈道明',9,NULL,1,2012,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/a6b78582-9574-4d5f-ae40-a576b1a99c95.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/e924dea3-31eb-485b-9d73-b5c8218e3b20.mp4',8.20,'合作方1','战争','内地',1,0),(21,'集结号','1948年解放战争时期，连长谷子地（张涵予 饰）率领九连47名战士在汶河岸执行掩护大部队撤退的任务，团长刘泽水（胡军 饰）下令，以集结号为令，听见号响就撤退。\n　　惨烈的战争在炮弹的轰鸣中开始，九连的战士死伤惨重，排长焦大鹏（廖凡 饰），牺牲前说自己听见了集结号，谷子地自己没有听见，他决定死守阵地。九连打退了敌人三次进攻，炸毁二辆坦克，歼敌无数，全连除连长谷子地，47人全部阵亡。\n　　这场战争改变了谷子地的人生。由于部队改了编号，谷子地找不到组织，九连牺牲的烈士们也被认定为失踪。谷子地开始了艰难的寻找，为九连的兄弟们讨个说法，也为了探明当年集结号的真相。','冯小刚',' 张涵予 / 邓超 / 袁文康 / 汤嬿 / 廖凡',9,NULL,1,2007,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/136ab9c8-4ffd-4a7e-96fc-58d65b6a0878.png','',8.20,'合作方1','战争','内地',1,0),(22,'无问西东','　如果提前了解了你所要面对的人生，你是否还会有勇气前来？吴岭澜、沈光耀、王敏佳、陈鹏、张果果，几个年轻人满怀诸多渴望，在四个非同凡响的时空中一路前行。\n　　吴岭澜（陈楚生 饰），出发时意气风发，却很快在途中迷失了方向。沈光耀（王力宏 饰），自愿参与了最残酷的战争，他一直在努力去做那些令他害怕，但重要的事。王敏佳（章子怡 饰）最初的错误，只是为了虚荣撒了一个小谎；最初的烦恼，只是在两个优秀的男人中选择一个。但命运，却把她拖入被众人唾骂的深渊。陈鹏（黄晓明 饰）把爱情摆在了理想前面，但爱情却没有把他摆在前面。他说，“我有人要照顾”，纵然这意味着与所有人作对，意味着要和她一起被放逐千里。张果果（张震 饰），身处尔虞我诈的职场，“赢”是他的习惯。为了赢，他总是见招拆招，先发制人。而有一天，他却面临了一个比“赢”更重要的选择。这几个年轻人，在最好的年纪迎来了最残酷的...','李芳芳',' 章子怡 / 黄晓明 / 张震 / 王力宏 / 陈楚生',13,NULL,1,2018,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/a2be8f67-3860-40bd-a1f8-7ce555d1f984.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/66dffbca-412f-4b5a-8b57-76f9b8c76e5e.mp4',7.50,'合作方1','文艺','内地',1,0),(23,'金陵十三钗','1937年，日军入侵南京，战火中，六朝古都化为废墟，众多中国军民被困城中。一支十数人的国军德械教导队余部在长官李教官（佟大为 饰）指挥下，从日军手中救出了一批教会学校女学生，而李教官等人，至此丧失了出城的机会。幸免于难的书娟（张歆怡 饰）等学生返回文彻斯特教堂，随她们一 起来到的，还有受雇远道至此收敛神父遗体的美国人约翰·米勒（克里斯蒂安·贝尔 Christian Bale 饰）。此时的南京城中，逃难的人们蜂拥进安全区和教堂寻找庇护，十四名风尘女子强行进入教堂避难，其中精通英语的玉墨（倪妮 饰）希望借助约翰的身份为一行人提供更多保护。教堂的墙壁，并不能阻挡日军的铁蹄，教堂内的人们，将面临孰生孰死的选择……','张艺谋','克里斯蒂安·贝尔 / 倪妮 / 张歆怡 / 黄天元 / 韩熙庭',9,NULL,1,2011,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/6ebed919-bf6f-4cd8-b50c-240d301b57ee.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/d4e83fa5-b961-4c01-8cc4-7eaa296dab25.mp4',8.30,'合作方1','战争','内地',1,0),(24,'智取威虎山','　1947年冬，为了从土匪手中夺取控制东北九岭上万先遣军的分布图，东北民主联军203小分队队长少剑波（林更新 饰）委派侦查员杨子荣（张涵予 饰）卧底潜入最大的土匪山头“威虎山”。杨子荣凭借自己的机智应变获得了匪首座山雕（梁家辉 饰）和座下八大金刚的赏识，被封为威虎山“老九”。座山雕天生多疑，多次派人试探杨子荣，杨子荣一面与土匪多方周旋，一面涉险为山下战友传出情报。一波未平一波又起，被203小分队生擒的土匪联络副官栾平（杜奕衡 饰）趁乱逃脱，知道杨子荣卧底详情的他竟出现在威虎寨中与杨子荣当面对质，杨子荣腹背受敌陷入全面危机.....','徐克',' 张涵予 / 梁家辉 / 林更新 / 余男 / 佟丽娅',1,NULL,1,2014,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/56bc3d2c-0036-4b78-be04-497b8697e82f.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/5ffa8935-9892-47f8-aa70-a66263fc916b.mp4',7.70,'合作方1','动作','内地',1,0),(25,'芳华','故事发生在上世纪七十年代，寄人篱下的少女何小萍（苗苗 饰）经过重重试炼终于加入了梦寐以求的文工团，哪知道这里和她曾经待过的那些地方并无不同，她依然得忍受遭人唾弃和欺侮的生活。唯一给过她温暖的，是刘峰（黄轩 饰），不仅仅是对何小萍，被称为“活雷锋”的刘峰把自己的爱情和温暖无私的奉献给每一个人。\n　　实际上，刘峰一直爱慕着美丽活泼的林丁丁（杨采钰 饰），当他选择将这份感情勇敢的表达出来时，却让自己的人生走向了完全不同的方向。战争开始了，刘峰、何小萍和萧穗子前赴后继的走上了前线，在枪弹和炮火之中，每一个人都在用生命和热血绽放着属于他们的芳华。','冯小刚','黄轩 / 苗苗 / 钟楚曦 / 杨采钰 / 李晓峰',9,NULL,1,2017,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/ae14e787-e438-47d6-85b9-8cc7653b2c05.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/e78af3da-2928-47cc-acd7-e1018e12d4e1.mp4',7.70,'合作方1','战争','内地',1,1),(26,'白鹿原','传说中白鹿庇佑的白鹿原上，世代居住着同根家族白、鹿两姓子孙。时代变迁，清朝覆灭，民国建立。现任族长白嘉轩（张丰毅 饰）之子白孝文（成泰燊 饰）、乡约鹿子霖（吴刚 饰）之子鹿兆鹏（郭涛 饰）与白家长工鹿三之子黑娃（段奕宏 饰）情同手足，成年后各赴前程。黑娃与渭北郭举人家的小女人田小娥（张雨绮 饰）私通败露，田小娥亦被族长拒于祠堂之外，两人遂迁至慢坡窑洞内度日。加入共产党的鹿兆鹏从城里带回革命浪潮，黑娃成为中坚力量，国共分裂后兄弟俩被迫逃亡。鹿子霖乘机霸占独自留守的田小娥，并设计利用她陷害下任族长白孝文，引发族内轩然大波……风云变幻的时局下，素有“仁义”之名的白鹿村内纷争不断，古老的土地面临着翻天覆地的变化。','王全安','张丰毅 / 张雨绮 / 段奕宏 / 吴刚 / 刘威',13,NULL,1,2012,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/f65d1a34-8af2-4eb5-8ddb-e02ef024a85f.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/8658849d-366b-42ce-8ef8-fe06cb6fa5e9.mp4',6.50,'合作方1','文艺','内地',1,0),(27,'烈日灼心','　七年前，福建西陇发生一起惨绝人寰的灭门惨案，某别墅内一家五口同日惨死，在社会上引起极大的震动，然而此去经年，嫌疑人杨自道（郭涛 饰）、辛小丰（邓超 饰）、陈比觉（高虎 饰）却依然逍遥法外。现如今，这三个人都在厦门过活，杨当起了出租车司机，小丰加入了协警队伍，因意外变成傻子的陈则带着三人捡来的女孩尾巴栖息在亲戚的渔场中。这一天，拥有丰富办案经验的伊谷春（段奕宏 饰）调到小丰所在的队伍担任警长。伊颇为器重能力卓越的小丰，但嗅觉灵敏的他也隐隐觉出这个男子和当年的灭门惨案有所关联。在此期间，道哥在一次意外中结识了伊的妹妹小夏（王珞丹 饰）。仿佛冥冥之中有一只看不见的手，正将这三个决心重新做人的男人推向无法更改的结局……\n　　本片根据须一瓜的长篇小说《太阳黑子》改编。 ','曹保平','邓超 / 段奕宏 / 郭涛 / 王珞丹 / 吕颂贤',10,NULL,1,2015,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/5722f622-cd06-42ac-ac0b-cf88646d0105.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/e67608af-ef7a-490f-a5ea-a93badfcd313.mp4',8.30,'合作方1','悬疑','内地',1,0),(28,'白日焰火','外表冷艳的吴志贞（桂纶镁 饰）身上散发着熟女的魅力，这对于男人来说是一种致命的诱惑，对于与她曾有过一面之缘的警察张自力（廖凡 饰）来说更是如此。\n　　五年前，吴志贞的丈夫梁志军（王学兵 饰）被警方认定死于一桩离奇碎尸案，当时张自力破案后击毙了持枪拒捕的凶手。五年后，又发生了 类似的连环案件，并且这些死者都曾与吴志贞相恋，心结未了的张自力主动接近吴志贞，却飞蛾扑火般的爱上了这个女人，两个遭遇重大生活挫折的人逐渐从惺惺相惜到相爱，随着更加亲密的接触，张自力发现了五年前的真相…… ',' 刁亦男',' 廖凡 / 桂纶镁 / 王学兵 / 王景春 / 余皑磊',5,NULL,1,2014,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/7892126e-d4ec-4fba-8b7f-be0a68ff664c.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/10022f00-49c4-474b-b59f-9178f756f2b4.mp4',7.60,'合作方1','犯罪','内地',1,0),(29,'暴雪将至','故事发生在二十世纪九十年代的一座小城之中，接连发生的杀人案表明，有一个凶恶而又冷血的连环杀手潜伏在这座阴雨连绵的城市之中，而且此人极有可能是当地一座工厂里的内部人员。余国伟（段奕宏 饰）是工厂保卫科干事，因为多次破获了工厂里的盗窃案件而被人们称为“余神探”。\n　　杀人案发生后，余国伟感到自己有责任为了调查案件的真相而贡献出一份力量，殊不知在刑侦队队长老张（杜源 饰）和李警官（郑楚一 饰）眼中，余国伟只是一个笑话一样的存在。余国伟决定凭借自己的力量调查案件的真相，并在一场意外中结识了名叫燕子（江一燕 饰）的女子。余国伟和燕子之间产生了压抑而又微妙的感情。','董越','段奕宏 / 江一燕 / 杜源 / 郑伟 / 郑楚一',10,NULL,1,2017,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/77656666-7c1e-4c4f-9837-e2d3bab7b72f.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/6a1bcf80-1cd1-4a7c-afe0-b48018892578.mp4',7.00,'合作方1','悬疑','内地',1,0),(30,'泰坦尼克号','1912年4月10日，号称 “世界工业史上的奇迹”的豪华客轮泰坦尼克号开始了自己的处女航，从英国的南安普顿出发驶往美国纽约。富家少女罗丝（凯特•温丝莱特）与母亲及未婚夫卡尔坐上了头等舱；另一边，放荡不羁的少年画家杰克（莱昂纳多·迪卡普里奥）也在码头的一场赌博中赢得了下等舱的船票。\n　　罗丝厌倦了上流社会虚伪的生活，不愿嫁给卡尔，打算投海自尽，被杰克救起。很快，美丽活泼的罗丝与英俊开朗的杰克相爱，杰克带罗丝参加下等舱的舞会、为她画像，二人的感情逐渐升温。\n　　1912年4月14日，星期天晚上，一个风平浪静的夜晚。泰坦尼克号撞上了冰山，“永不沉没的”泰坦尼克号面临沉船的命运，罗丝和杰克刚萌芽的爱情也将经历生死的考验。','詹姆斯·卡梅隆',' 莱昂纳多·迪卡普里奥 / 凯特·温斯莱特 / 比利·赞恩 / 凯西·贝茨 / 弗兰西丝·费舍',3,0.00,4,1997,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/9cfd2865-ed47-40d9-ae4b-d3e15764c18d.jpg','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/3aef354d-ef07-4045-9acc-bb26b7d59818.mp4',9.50,'合作方1','爱情','美国',1,0),(31,'爆裂无声','　故事发生在偏僻贫瘠的山村之中。张保民（宋洋 饰）是一名矿工，一天，他被妻子翠霞（谭卓 饰）叫回了家，原来，他们的儿子失踪了。带着儿子的照片，不会说话的张保民踏上了寻子之路，途中，他遇见了大资本家昌万年（姜武 饰）的爪牙，两方人马起了冲突，昌万年骗张保民自己知道他儿子的下落，实际上，他隐藏了一个黑暗的秘密。\n　　昌万年一直靠着行贿非法收购煤矿以牟取暴利，身为他的律师，徐文杰知道了太多不可告人的秘密。公检法机构开始着手调查昌万年的公司，徐文杰在这个节骨眼上玩起了失踪。为了逼迫徐文杰就范，昌万年绑架了他的女儿。',' 忻钰坤','宋洋 / 姜武 / 袁文康 / 谭卓 / 王梓尘',5,NULL,1,2017,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/abfb1adc-15b5-4dd3-9173-df6cbf580e20.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/b939a190-76c9-443f-932f-cbefaafe074e.mp4',8.20,'合作方1','犯罪','内地',1,0),(32,'Hello！, 树先生','树（王宝强 饰）的父亲亲手杀死了树的大哥，后来父亲去世了，但两人影像却时常浮现在他脑海。在汽修铺工作中，他开始眼花，后来出了工伤，住进医院，护士苹苹（何洁 饰）给他拆线时，厂长将他辞退了。他的家面临拆迁，因为村长小舅子在这开矿，他感到十分无助，没事在村里闲逛，与朋友喝酒， 没钱就向弟弟伸手。某天，他碰到了朋友的表妹张小梅（谭卓 饰），一见钟情。但在相亲中，他发现小梅是个聋哑女孩。然而，这并没有阻隔他们的爱情。朋友结婚，他卖力地张罗，却无意中得罪了村长的小舅子，受到侮辱。一气之下，他来到城里找朋帮忙。在朋友的奥校打工时，他见证了朋友搞婚外情的事实。他通过短信跟小梅传情，最终决定与她结婚。然而，这场婚礼却进行得异常艰难……','韩杰','王宝强 / 谭卓 / 何洁 / 白培将 / 王大治',13,NULL,1,2011,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/482fdf25-896e-4e15-94d1-ea644e0e7a0b.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/c0dcf529-3a32-4df0-9119-0c6aa43c9d8a.mp4',8.30,'合作方1','文艺','内地',1,0),(33,'落叶归根','老赵（赵本山饰）是个五十多岁的农民，他南下深圳打工，因好友老刘死了，不得不走上背对方尸体回家安葬之旅。他先把老刘伪装成醉鬼，混上长途车，却不幸在途中遇上劫匪（郭德纲等饰）。救了一车人钱财的他反而给乘客赶下了车。\n　　老赵只好在路上拦车，晚上住店，钱却被偷。他到别人（午马饰）的葬礼哭丧，混得饭吃……一路上，老赵遇到形形色色的中国人。目标在望之际，他累晕了，在医院中苏醒后，警察告诉他，要按规定把尸体火化。\n　　老赵带着老刘的骨灰回到他的家乡，那儿却已经拆迁了。门板上，写着老刘的儿子的留言','张杨','赵本山 / 郭德纲 / 洪启文 / 宋丹丹 / 胡军 ',13,NULL,1,2007,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/9d7170ba-7041-4d99-ad73-affa87f12af5.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/815ec50d-f979-4edb-b07a-83e7beccd3ea.mp4',8.60,'合作方1','文艺','内地',1,0),(34,'后会无期','　　故事开始于虚构的中国最东边的小岛“东极岛”，智力低下的青年胡生（高华阳 饰）讲述了关于他的两个哥们儿——马浩汉（冯绍峰 饰）和江河（陈柏霖 饰）的故事。浩汉在外闯荡多年后回到故乡，却发现全岛面临着拆迁问题，而他最好的朋友，岛上唯一的老师江河也将被调到更为偏远的地区。于是 浩汉做出了一个决定，那就是开车送江河去三千多公里外的学校报到。兄弟三人踏上了前所未有的旅程，途中他们见了当临时演员的童年玩伴周沫（陈乔恩 饰），误入歧途的苏米（王珞丹 饰），还有浩汉心仪多年从未见面的笔友刘莺莺（袁泉 饰），以及不羁的摩托车手阿吕（钟汉良 饰）。看似平常的旅程却暗藏伏笔，浩汉和江河最终走到了终点，开始了截然不同的人生轨迹。\n　　本片是著名作家兼赛车手韩寒的电影导演处女作。','韩寒','冯绍峰 / 陈柏霖 / 钟汉良 / 王珞丹 / 袁泉 ',2,NULL,1,2014,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/0e3dd92b-34de-4459-8221-68d8d441a82b.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/d4e02345-fd47-4b42-8b94-d138a6539986.mp4',7.20,'合作方1','喜剧','内地',1,0),(35,'寄生虫','基宇（崔宇植 饰）出生在一个贫穷的家庭之中，和妹妹基婷（朴素丹 饰）以及父母在狭窄的地下室里过着相依为命的日子。一天，基宇的同学上门拜访，他告诉基宇，自己在一个有钱人家里给他们的女儿做家教，太太是一个头脑简单出手又阔绰的女人，因为自己要出国留学，所以将家教的职位暂时转交给基宇。\n　　就这样，基宇来到了朴社长（李善均 饰）家中，并且见到了他的太太（赵汝贞 饰），没过多久，基宇的妹妹和父母也如同寄生虫一般的进入了朴社长家里工作。然而，他们的野心并没有止步于此，基宇更是和大小姐坠入了爱河。随着时间的推移，朴社长家里隐藏的秘密渐渐浮出了水面。','奉俊昊','宋康昊 / 李善均 / 曹汝贞 / 崔宇植 / 朴素丹 ',13,NULL,6,2019,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/a6696262-1640-46c7-98ba-26cb3bab9d2d.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/4385a167-ad2e-4f80-a022-0a8272bf2b21.mp4',8.80,'合作方2','文艺','韩国',2,1),(36,'黄海','为了能让妻子去韩国打工，出租车司机久南（河正宇 Jeong-woo Ha 饰）不惜借6万块钱的巨款。妻子已经有六个月没有消息了，久南每日只能用酒精和赌博来麻醉自己的神经。一天，在债主的介绍下，久南认识了绵先生。绵先生不仅愿意帮助他偷渡到韩国寻找妻子，而且愿意为他还掉所有 的债务，条件是让他在首尔杀一个人。几经波折，久南最终渡过茫茫黄海到达首尔，然而要杀死被严密保护的对象并不那么容易，久南一边开始周密的计划，一边开始到处打听妻子的下落。妻子就像从人间消失了一样音讯全无，而并没有杀人的久南却因出现在凶案现场而成为警方通缉的疑犯。此时，由于怕买凶杀人的事情暴露，从延边赶来的绵先生也极力致久南于死地，久南几乎陷入绝望的境地……\n　　河政宇凭借此片获得第47届百想艺术大赏颁奖礼最佳男演员奖。',' 罗泓轸',' 河正宇 / 金允石 / 郑满植 / 李哲民 / 李艾',5,NULL,6,2010,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/02fe8bb1-fa8c-469f-9ff8-1f6682fad7c3.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/5d7aaf6f-d07c-49e1-a832-6ead0e6de2fc.mp4',8.50,'合作方2','犯罪','韩国',2,0),(37,'特工','20世纪90年代，北朝鲜金家第二代领导人登上历史舞台，随着他宣布退出不扩散核武器条约，朝韩两国关系空前紧张。剑拔弩张的危险局势下，双方互派间谍刺探情报，伺机颠覆对方政权。为了破坏朝鲜的核计划，韩国安企部找到陆军上校朴皙映（黄政民 饰），命令他抛弃过往身份，寻找机会潜入朝鲜。一腔热血的朴皙映随后退伍，跟着赌博饮酒，花天酒地，逐渐打造全新的人设。经过数年的经营，朴皙映已然成为一名在北京风生水起小有成就的韩国商人。功夫不负有心人。他最终和朝鲜对外经济委的负责人李明云取得接触，双方你来我往，相互试探，而朝鲜保卫部郑武泽则想方设法揪住朴的狐狸尾巴。动荡的时代，男人们为了各自心中的信念忘我奔跑……\n　　本片根据韩国特工朴采书的事迹改编。','尹钟彬',' 黄政民 / 李星民 / 赵震雄 / 朱智勋 / 朴成雄',13,NULL,6,2018,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/3bf52a58-311a-457d-8230-af42a8388ffd.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/bb223346-9996-4ebd-9bcd-287704710f90.mp4',8.80,'合作方2','文艺','韩国',2,0),(38,'首尔之春','1979年10月26日，时任韩国总统的朴正熙被自己的亲信射杀，局势顿时波谲云诡。为调查此事，陆军保安司令官全斗光（黄政民 饰）被任命为联合调查总部部长，而这个天生反骨的男人趁机扩大自己的势力，拉帮结伙，培植亲信，狼子野心昭然若揭。为了牵制全斗光，参谋总长任命将军李泰信（郑雨盛 饰）担任首都警备司令官，以防肘腋之变。与此同时，全斗光感受到来自总长的威胁，于是纠集亲信密谋逮捕总长，试图先下手为强。谁曾想全的人马急于求成，在未能逼迫代总统签署逮捕令之前便展开行动。成王败寇，一旦失败就会成为韩国的叛国者。一不做二不休的全斗光索性揭竿而起。\n　　而孤军奋战的李泰信，将秉承最朴素的信念与叛军展开对抗……',' 金成洙',' 黄政民 / 郑雨盛 / 李星民 / 朴解浚 / 金成畇',13,NULL,6,2023,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/b78c5bc9-e2ea-47ab-a404-023f8aba7fe6.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/2070f116-61d7-47b2-a33d-1fa290510bb5.mp4',8.80,'合作方2','文艺','韩国',2,0),(39,'南山的部长们','电影\"南山的部长们\"以韩国中央情报部(KCIA)的部长们(副总理级)与他们所主导的政治阴谋为素材， 原作为揭露韩国政治内幕的同名小说，以历代中央情报部的部长金载圭和金炯旭的故事为中心重新创作而成。1979年下半年，YH贸易女工笼城事件、新民党总裁金泳三的国会议员除名事件以及10月的釜马事件先后爆发，政局不定。中央情报部金载圭和强硬派总统警卫室室长发生摩擦，朴正熙对他逐渐反感和不信任。1979年10月26日，在汉城钟路区宫井洞中央情报部官邸中，朴正熙和总统警卫室室长在宴会酒席中被金载圭用手枪枪杀。',' 禹民镐',' 李炳宪 / 李星民 / 郭度沅 / 李熙俊 / 金素辰',15,NULL,6,2020,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/b0d416e6-84c5-477f-a6c4-3e055e84e75c.png','',8.20,'合作方2','剧情','韩国',2,0),(40,'周处除三害','通缉犯陈桂林（阮经天 饰）在逃亡藏匿中失去最后一个亲人，同时得知自己只有不到三个月的生命。万念俱灰的他原打算投案自首，可是当发现他在三大通缉犯中仅仅排名第三时，内心突然躁动起来。在此之后，他决定仿效古时候周处除三害的故事，临终之际要在江湖上留下他的传奇名号。通过地下医生张贵卿（谢琼煖 饰），陈桂林找到了分别排名第二和第一的香港仔（袁富华 饰）和牛头的线索，随后踏上征途。贪嗔痴，三毒熬煎，红尘混沌之人，被业障缠绕，永远无法跳脱因果轮回……\n　　电影引用的“周处除三害”典故，见于《晋书·周处传》和《世说新语》。',' 黄精甫','阮经天 / 袁富华 / 陈以文 / 王净 / 谢琼煖 ',5,NULL,3,2023,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/ff1065b7-3e00-4eac-8468-1458f2b85cd0.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/7995b89a-2054-4dab-b904-a4d1387f02ad.mp4',8.10,'合作方1','犯罪','中国台湾',1,0),(41,'太阳照常升起','　姜文蛰伏七年之后的又一力作，由四个充满魔幻现实主义风格的小故事组成。\n　　1976年，南部一个边远的小山村，李东方（房祖名 饰）的母亲因为一双鞋子疯掉，成为疯妈（周韵 饰），终日疯疯癫癫，一天，李东方无意发现疯妈发疯的真相……\n　　1976年，一所大学里，晚上在操场放电影，有五个女人声称被人“摸屁股”，梁老师（黄秋生 饰）阴差阳错成为嫌疑犯，有人开始在暗中帮他洗脱嫌疑……\n　　1976年，老唐（姜文 饰）和唐妻（孔镱珊 饰）下放到李东方所在的小山村。老唐天天和村里的孩子们一起上山打猎，逍遥自在，唐妻备受冷落之下，准备寻找自己新的生活……\n　　1958年，新疆，两个骑骆驼的女人，唐妻和身怀六甲的疯妈，并肩而行，迎接她们的，是两段截然不同的命运……','姜文','周韵 / 姜文 / 黄秋生 / 陈冲',15,NULL,1,2007,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/e43948b8-2512-421a-95b3-dac08ead0b39.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/152cbc4a-6064-4d73-9158-aab42aebf589.mp4',8.40,'合作方1','剧情','内地',1,0),(42,'鬼子来了','第二次世界大战期间，中国河北挂甲台村的农民马大三（姜文饰）在日本人的统治下过着平静的生活。一个晚上，游击队绑架了日军陆军士兵花屋小三郎（香川照之饰）和翻译董汉臣，把他们捆绑塞入麻袋放在马大三家里，并吩咐马好好看管，几天后的大年三十来带人。马大三和村民战战兢兢地看守两人，花屋小三郎和董汉臣数次发出求救信号，皆被村民化解。半年过去了，村民们担心事情暴露，却又不敢把花屋等放了。\n　　马大三最终被董汉臣说动，把花屋和董送到了日军宪兵队驻地，以换取粮食。日军宪兵军官酒冢猪吉是花屋的同乡。他表面上对马等人客气，但背后指责花屋让皇军蒙耻并殴打了他。宪兵队整队去马的村子里和村民联欢送粮，酒到酣时却乍露杀机。','姜文','姜文 / 香川照之 / 袁丁 / 姜宏波 / 丛志军',15,NULL,1,2000,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/576909cf-ec2d-4708-a1f3-2e6561de20ae.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/acc97e86-a949-4c09-be77-79ef0bd11c58.mp4',9.30,'合作方1','剧情','内地',1,0),(43,'父辈的旗帜','　1945年2月，被喻为“太平洋的绞肉机”的硫磺岛战争结束。在战斗的第五天时，五名美军海军士兵、一名军医、一名随军记者一起“缔造”了一张英雄的照片，一张象征国家胜利的照片：他们将美国国旗插在了硫磺岛的制高点。\n　　当照片登上美国各大报纸头条的时候，当时的六名英雄中的三人甚至还不及知道自己成为英雄而英勇牺牲了。幸存下来的其余三人战后却对那场战争只字不提，仿佛他们未曾参与那场战争。\n　　因为他们不是为了成为英雄才走上战场，他们是为了国家而战，当他们看到身边的伙伴一个个倒下时，他们觉得生命的意义也在一点点流失……',' 克林特·伊斯特伍德',' 瑞安·菲利普 / 杰西·布拉德福特 / 亚当·比奇',9,NULL,4,2006,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/a6cdf7a5-a7e7-4290-a76f-01bdedb93eae.png','',7.80,'合作方2','战争','美国',2,0),(44,'紫日','二战即将结束时，忠厚老实的中国老百姓杨玉福（富大龙）被苏联红军从日本人的屠刀下救出。向后方转移的路上，苏军误入日军军营，一场激战过后，杨玉福和女军医娜佳（安娜•捷尼拉洛娃）逃进林区，碰上与日军失散的少女秋叶子（前田知惠）。由于一直被灌输军国主义思想，秋叶子一心要置杨玉福和娜佳于死地。几次险境过后，娜佳无法忍受秋叶子的作为，让杨玉福杀了她，但后者不忍下手。\n　　茫茫林区里，语言不通的三人经过一系列磨难，渐渐产生情谊，秋叶子意识到自己之前行为的荒谬，展露出纯真一面。然而，欢笑只是暂时，战争并没将他们遗忘，悲剧在不久后发生。','冯小宁','富大龙 / 前田知惠 / 安娜·捷尼拉洛娃 / 王学伟 / 李鸣',9,NULL,1,2001,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/e0198645-206b-4510-b145-184cb63b3aa9.png','',8.50,'合作方1','战争','内地',1,0),(45,'拯救大兵瑞恩','　瑞恩（马特•达蒙 Matt Damon饰 ）是二战期间的美国伞兵，被困在了敌人后方。更不幸的是，他的三个兄弟全部在战争中死亡，如果他也遇难，家中的老母亲将无依无靠。\n　　美国作战总指挥部知道了这个情况，毅然决定组织一个小分队前往救援，其中包括米勒上尉（汤姆•汉克斯 Tom Hanks 饰 ）和翻译厄本（杰里米.戴维斯 Jererry Davies饰）。然而，敌方危险重重，他们一路上随时与死亡打交道。他们非常怀疑，到底值不值得冒着八个人的生命危险，去搭救一个人。\n　　大家一路辗转寻找瑞恩，对于这次搭救行动，有人不满，有人热忱，有人好奇。大家一次次闻到死神的气息，瑞恩的获救付出了沉重的代价。','史蒂文·斯皮尔伯格',' 汤姆·汉克斯 / 汤姆·塞兹摩尔 / 爱德华·伯恩斯',9,NULL,4,1998,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/0d0ecedb-b3cd-40ba-9c24-fb38cbac78d9.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/9f8511b9-d3a7-4218-8e16-d174b91e973f.mp4',9.10,'合作方2','战争','美国',2,0),(46,'这里的黎明静悄悄','本片根据鲍瓦西里耶夫于小说《这里的黎明静悄悄》改编。\n　　影片获1973年威尼斯国际电影节纪念奖、全苏电影节大奖，1975年又获列宁奖金。\n　　1942年之夏，瓦斯柯夫准尉带领一个排的四联装高射炮的炮手驻扎在一个靠近小车站的村子里。一天，班长丽达在不远的树林里发现了空降的德军。 瓦斯柯夫带 领一支小分队去搜查敌军，成员包括丽萨、迦尔卡、丽达、索妮娅、冉妮娅五个姑娘。队员们英勇牺牲了，受重伤的丽达不愿连累准尉把儿子托付给他后饮弹自尽。悲愤的瓦斯柯夫一举歼灭敌军营，光荣完成了任务获得援救。多年后，瓦斯柯夫带着丽达那个现在是军官的儿子来到当年他母亲牺牲的小树林，对所有的女兵们表示了深深的敬意。',' 斯坦尼斯拉夫·罗斯托茨基',' 安德烈·马尔蒂诺夫 / 伊琳娜·多尔加诺娃 / 伊莲娜·德罗佩科 / 叶卡捷琳娜·马尔科娃 ',9,NULL,16,1972,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/663e7c81-b838-48a8-8ab2-2fc99a2250af.png','',8.70,'合作方2','战争','其它',2,0),(47,'狩猎','　刚刚和妻子离婚的卢卡斯（麦斯·米科尔森 Mads Mikkelsen 饰）目前在一家托儿所工作，心地善良个性温和的他很快就受到了同事和孩子们的喜爱，其中，一个名叫卡拉（安妮卡·韦德科普 Annika Wedderkopp 饰）的早熟女孩对卢卡斯尤为的亲近。面对女孩幼稚 而单纯的示好，卢卡斯只能婉转的拒绝，可令他没有想到的是，这一举动将他的生活推向了风口浪尖。\n　　卡拉报复性的谎言让卢卡斯背负起了性侵女童的罪名，一时间，这个好好先生成为了整个小镇排挤和压迫的对象。好友的愤怒，前妻的不信任，爱犬的死亡和陌生人的恶意让卢卡斯几近崩溃，而当小小的卡拉吐露真相之后，恶意却并没有随着卢卡斯的重获清白而划下句点。','托马斯·温特伯格','麦斯·米科尔森 / 托玛斯·博·拉森 / 安妮卡·韦德科普',15,NULL,16,2012,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/803fe38a-9c33-4b37-9934-177b3fab2a25.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/1a012440-e116-440d-b8e9-011cee7f664b.mp4',9.10,'合作方2','剧情','其它',2,0),(48,'沉默的羔羊','　联调局学院学员 Clarice M. Starling（乔迪·福斯特 饰）受行为科学组的 Jack Crawford（斯科特·格伦 饰）指派，前往州立巴尔的摩法医院访问被监禁的精神科医生 Hannibal Lecter（安东尼·霍普金斯 饰）。Lecter要求转到条件较 好的联邦机构，远离常常折磨他的 Frederick Chilton 医生（安东尼·希尔德 饰），并愿意为此提供持续作案的连环杀手水牛比尔（泰德·莱文 饰）的心理分析……',' 乔纳森·戴米','朱迪·福斯特 / 安东尼·霍普金斯 / 斯科特·格伦',5,NULL,4,1991,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/6100fa60-e6a8-452a-b1cf-d4f9e546d90a.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/550dca2c-6593-4993-b81c-405a37080cf8.mp4',8.70,'合作方2','犯罪','美国',2,0),(49,'铁雨','　前特工严铁友（郑雨盛 饰）退役后穷困潦倒，且罹患晚期癌症，去日无多。这一天，铁雨偶然邂逅前领导侦查总局局长李泰汉（金甲洙 饰），从对方口中得知，朝鲜国家安全部和护卫总局两位领导人涉嫌发动政变，并且二人和中国、韩国多有联系，极为敏感。为了防止国家遭到颠覆，李泰汉选择派出已经没有军人身份的铁雨执行暗杀密令。明知是有去无回的行动，但为了妻女能过上饮食无忧的生活，铁友还是乔装打扮前往位于朝韩边境的开城工业园。谁知就在此时，有着政客背景的安全局也针对军方背景的侦查总局展开肃清。人头攒动的工业园，始料未及的大屠杀突然降临。\n　　危急时刻，铁友只能带着重度昏迷的朝鲜一号人物逃亡韩国……','杨宇硕',' 郑雨盛 / 郭度沅 / 金甲洙 / 金义城 / 李璟荣',1,NULL,6,2017,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/3bd4c361-4b25-44c6-86b4-d28d1c2b8534.png','',8.20,'合作方2','动作','韩国',2,0),(50,'共同警备区','　板门店边界的共同警备区，一天，哨所里的朝鲜士兵（申河均饰）为来路不明的子弹所杀，引发双方枪战。而最有嫌疑的凶手是同在边界上的韩国士兵，但韩国一方却指责是朝鲜先调起事端，双方都认为对手应该对此负责。\n　　为了解决这一无头案件，南北双方同意由一个中立国来进行调查协调。瑞士国籍韩国女孩苏菲（李英爱饰）受派前来调查事件，韩国这边的李秀赫（李秉宪饰）始终保持沉默，而朝鲜一边的幸存者吴敬必（宋康昊饰）却表现出敌意，事情扑朔迷离。随着深入了解，苏菲发现事情隐藏著内幕，现场还另有其人……','朴赞郁',' 李英爱 / 李炳宪 / 宋康昊 / 申河均 / 金太祐',15,NULL,6,2000,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/28739bcd-0481-4417-93c5-ddcf4258395b.png','',8.90,'合作方2','剧情','韩国',2,0),(51,'汉江怪物','康斗（宋康昊饰）是一个平凡又有些糊涂的中年男人，他带着女儿玄舒（高雅成饰）与家人一起生活，在汉江边经营小店，过着安静祥和的生活。康斗父亲熙峰（边熙峰饰）是一个和蔼老人，弟弟南日（朴海日饰）是家里唯一的大学生，却失业没有工作。他时常牢骚并酗酒，对现实不满。妹妹南珠（裴斗娜饰）是个射箭运动员，却常在关键时刻掉链子。\n　　一天，人们聚集在汉江边上，惊奇地发现攀在大桥的桥墩上，一只从未见过的不明怪物。突然怪物窜到了岸边，冲进围观的人群中。康斗想马上带着女儿逃离，但玄舒却被怪物抓走了，这个普通家庭遭受了空前的打击，整个城市也如临大敌，他们该如何面对怪物？','奉俊昊','宋康昊 / 边希峰 / 朴海日 / 裴斗娜 / 高我星',7,NULL,6,2006,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/a13af435-80d2-4cd1-89fd-c6f500366bff.png','',7.60,'合作方2','恐怖','韩国',2,0),(52,'阳光灿烂的日子','　20世纪70年代初的北京，忙着“闹革命”大人无空理会小孩，加上学校停课无事可做，以军队大院男孩为突出代表的少年人便自找乐子，靠起哄、打架、闹事、拍婆子等方式挥霍过量的荷尔蒙。马小军（夏雨 饰）就是这样的少年，他的嗜好之一是趁别人家无人用万能钥匙将其锁打开，溜进去耍玩一番，正是用这样的方式，少女米兰（宁静 饰）的照片先于其人入了马小军的双眼。通过院里的“头儿”刘忆苦（耿乐 饰），马小军又见到之前在炮局偶然瞥见过一眼的米兰，开始正式将其当作梦中情人，然而在米兰眼中，马小军不过是毛孩一个，她中意的人是成熟、稳重、帅气的刘忆苦。自此，马小军迎来五味混杂的青春期生活。\n　　本片改编自王朔短篇小说《动物凶猛》。夏雨凭此片获得第51届威尼斯国际电影节最佳男演员（银狮奖）。','姜文',' 夏雨 / 宁静 / 陶虹 / 耿乐 / 斯琴高娃',3,NULL,1,1994,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/78544371-04f3-4e2e-b312-26944469ff30.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/3bd7d273-016a-4cee-b802-861def09214e.mp4',8.80,'合作方1','爱情','内地',1,0),(53,'山楂树之恋','　20世纪70年代初，响应毛主席号召，知识青年上山下乡。老师（成泰燊 饰）带着教育革命实践小组来到西坪村采风编教材。高中生静秋（周冬雨 饰）被安排在老村长（李雪健 饰）家，村长媳妇（萨日娜 饰）介绍情况时，提到了一个名叫老三（窦骁 饰）的小伙子。他是地质勘探队成员，平日作业，很少回家。静秋对老三很好奇，终于两人相见，以山楂树为话题，袒露心扉，互有好感。老三送她钢笔，陪她解忧，慢慢两人暗生情愫。但静秋返城时，听到老三有女友的传闻，态度骤冷。静秋的父亲被打成右派，母亲（奚美娟 饰）在劳动改造，她和弟弟妹妹课余帮母亲糊信封，生活很艰苦。为了能留校，静秋还要辛勤打工。被误会的老三，只得暗暗想方设法帮助静秋，直到两人重归于好。但他们的事被静秋的母亲撞见了。为了静秋的前途，老三在逼迫... ','张艺谋','周冬雨 / 窦骁 / 奚美娟 / 李雪健 / 姜瑞佳 ',3,NULL,1,2010,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/466c49e3-160b-443a-983f-5a8a82f1455d.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/cb79a528-f25a-47c0-ad45-8cd184169061.mp4',7.20,'合作方1','爱情','内地',1,0),(54,'那山那人那狗','儿子（刘烨）高考落榜不得已回到大山中的家后，做了大半辈子山村邮递员的父亲（滕汝骏）提前退休，安排儿子接下自己的工作。儿子上班第一天，父亲千叮咛万嘱咐之后仍不放心，带上长年在其左右的忠实老狗决定陪儿子再走一趟送信之旅。\n　　起初，父子两人因为长期隔膜只默默走路，渐渐地，通过与不同村民尤其一个漂亮女孩（陈好）的接触，两人渐渐打开话匣，对彼此有了深一层的认识和了解。秀美如画的风景中，儿子慢慢明白了父亲工作的辛苦和意义，父亲也渐渐体会到他二十几年来对家庭的亏欠。',' 霍建起',' 滕汝骏 / 刘烨 / 赵秀丽 / 陈好 / 龚业珩',15,NULL,1,1999,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/2aa0a6d1-2714-472d-93ed-6e6b9a437352.png','',8.80,'合作方1','剧情','内地',1,0),(55,'南京！南京！','1937年12月13日，时为国民政府首都的南京城沦陷，部分官员弃城逃亡，但仍有许多官兵留守，誓死保卫这个大厦将倾的城池。\n　　宋锡濂部军官陆剑雄（刘烨 饰）协同战友与日军展开了激烈的巷战，他们微弱而顽强的抵抗最终被压制，数以万计的中国军民成为俘虏，在枪炮声中血染长江；金陵女子学院安全区，女教师姜淑云（高圆圆 饰）奔波往复，尽力帮助和拯救所有来此避难的同胞，但兽性大发的日军早已虎视眈眈盯上了藏身于此的妇女；拉贝的秘书唐先生（范伟 饰）小心应付，委曲求全，为了保护家人而做出错误的选择，他也为此付出代价；舞女小江（江一燕 饰）纵使逃亡避难也不愿抛却女性的柔媚，她在关键时刻的选择则在其女性的外壳下注入一份刚强；日本人角川（中泉英雄 饰）随部队进驻这个千疮百孔、破败不堪的城池，在这个人间炼狱，他的心灵感受到前所未有的巨大冲击。\n　　狼烟滚滚，血流成河，大时代的背景下，...','陆川','刘烨 / 高圆圆 / 中泉英雄 / 范伟 / 裴中中',9,NULL,1,2009,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/7a428dcc-f0f0-4aa5-b3b4-ed4af5db8f87.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/946173e6-5d3b-4208-98cc-9f10c8041b3a.mp4',7.60,'合作方1','战争','内地',1,0),(56,'八佰','1937年，日本帝国主义全面入侵中国。同年，淞沪会战打响。经过三个月激烈交战，上海沦陷在即。值此危亡时刻，中国国民革命军第三战区88师524团团副谢晋元（杜淳 饰）奉命率领一个加强营固守苏州河畔的四行仓库。吊诡的是，苏州河的对岸便是租界，因此租界内的中外人士围观了这场惊心动魄的保卫战。在接下来的4天5夜里，作为“八佰壮士”的一员，羊拐（王千源 饰）、端午（欧豪 饰）、老铁（姜武 饰）、老算盘（张译 饰）在生死考验中各自展现了人性最真实的一面，而他们的功绩注定将在历史上留下浓重的一笔……\n　　本片根据抗日战争中四行保卫战的事件改编。','管虎',' 王千源 / 张译 / 姜武 / 黄志忠 / 张俊一',9,NULL,1,2020,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/343f4348-a9b0-4820-be6a-d572d75c4189.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/f03c8790-5695-4588-aaf1-ffc6fb14ef8e.mp4',7.50,'合作方1','战争','内地',1,0),(57,'边城','本片根据沈从文同名小说改编。故事发生在民国初年，在湘西边境的一个小山城里，有一个老船夫（冯汉元 饰），守着一条渡船，帮来往的人渡河。他与外孙女翠翠（戴呐 饰）相依为命，17年前，翠翠的母亲与一名屯戍军士未婚生子，后来二人双双殉情。老船夫不想翠翠重蹈覆辙，一心希望把翠翠托付给一个可靠的人。茶峒城里的船总顺顺有两个儿子——大佬天保（刘魁 饰）和二佬傩送（石磊 饰）。他们同时爱上了翠翠，而翠翠爱的是二佬，三年前的端午节夜晚，翠翠偶然邂逅了二佬，感情的种子就在那时悄悄埋下。\n　　后来，兄弟俩决定用唱情歌的方式，让翠翠选择。但是因为各种原因，歌声再没有传来了。随后却传来了大佬被水淹死的噩耗。二佬虽仍爱着翠翠，但因为哥哥的死，赌气出走。在一个风雨交加的夜晚，老船夫抑郁而死。翠翠终于明白了许多事情，于是，她守着渡船，等待二佬回来……',' 凌子风',' 冯汉元 / 戴呐 / 刘汉璞 / 白铭 / 刘魁',15,NULL,1,1984,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/fb592dcd-ee90-48ff-88e3-10d4da7fc88a.png','',8.20,'合作方1','剧情','内地',1,0),(58,'祝福','辛亥革命前后，居住在浙东山村里的祥林嫂（白杨 饰）命运凄惨，丈夫祥林早年去世，他死后的棺材帐越滚越大，一家人生活举步维艰。婆婆走投无路，为了还清债务，给二儿子阿根娶亲，在中人卫老二（管宗祥 饰）的怂恿下不惜偷偷将媳妇卖给贺老六（魏鹤龄 饰）。阿根将此事告于嫂子，心中无限凄苦的祥林嫂连夜逃跑，经人介绍在鲁镇鲁四老爷家打工。未过多久，婆婆登门领走祥林嫂。被逼过门的女人险些闹出人命，幸运的是贺老六为人善良忠厚，待她不薄，儿子阿毛的出生则令祥林嫂些许体会到生而为人的难得幸福。好景不长，丈夫和儿子接连死亡，彻底将祥林嫂的人生推向谷底……\n　　本片根据中国著名文学家鲁迅的同名小说改编。','桑弧',' 白杨 / 邸力 / 管宗祥 / 李景波 / 史林',15,NULL,1,1956,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/0ff17838-fa17-4583-a670-8e09c861c9b7.png','',8.40,'合作方1','剧情','内地',1,0),(59,'变脸','江湖艺人变脸王（朱旭 饰）孑然一身，以船为家，因恪守传男不传女、传内不传外之祖规，一手绝活面临失传。在活观音梁素兰（赵志刚 饰）惜才提点下，变脸王终生传承衣钵之愿。他用五枚大洋买下机灵的狗娃（周任莹 饰）。初时祖孙相处融洽，一场出街意外却令狗娃女儿身暴露。恼怒的变脸王意欲赶走狗娃，拗不过其苦苦相求，遂改自称“老板”，两人依旧搭伙卖艺。朝夕相处间，变脸王虽欣慰于狗娃孝顺懂事，碍于其女娃身份并不传授变脸绝活。按捺不住好奇的狗娃夜半偷看脸谱，失手引发船火，两人栖身之所烧毁殆尽。狗娃自感无颜，悄然离去，但心中始终感念变脸王的恩情。却不知，这份恩情有一日需要她以命相报，变脸绝活也终因此得以流传……','吴天明',' 朱旭 / 周任莹 / 赵志刚 / 张瑞阳',15,NULL,1,1995,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/14e9be1d-45c0-48a9-8360-012f6bccff4e.png','',9.10,'合作方1','剧情','内地',1,0),(60,'活着','根据余华同名小说改编。\n　　富少福贵（葛优）嗜赌成性，妻子家珍（巩俐）屡劝无果后带着女儿凤霞离开了他，当夜，福贵输光所有家产气死父亲，被迫靠变卖母亲首饰租间破屋过活。一年后，家珍手拉凤霞怀抱刚出世的儿子有庆回到家中，福贵痛改前非，开始靠演皮影戏过起安份守己的日子。\n　　但好景不常，内战时期，福贵被国民党抓去当劳工，一番辗转终回到家乡与一家人团圆后，凤霞因病变成哑巴，而在后来的大跃进运动和文化大革命中，他虽获某些小福，逆境却也一直与他如影相随','张艺谋',' 葛优 / 巩俐 / 姜武 / 牛犇 / 郭涛',15,NULL,1,1994,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/6a27d9dd-05cd-4d1c-af0a-a295aacf2eea.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/342260f7-e288-40ea-beef-175114e44b6e.mp4',9.30,'合作方1','剧情','内地',1,0),(61,'末代皇帝','　溥仪（尊龙 饰）的一生在电影中娓娓道来。他从三岁起登基，年幼的眼光中只有大臣身上的一只蝈蝈，江山在他心中只是一个不明所以的名词。长大了，他以为可以变革，却被太监一把火烧了朝廷账本。他以为自己是大清江山的主人，却做了日本人的傀儡。\n　　解放后，他坐上了从苏联回来的火车，身边是押送监视他的解放军。他猜测自己难逃一死，便躲在狭小的卫生间里，割脉自杀。然而他没有死在火车上，命运的嘲笑还在等着他。文革的风风雨雨，在他身上留下了斑斑伤痕。',' 贝纳尔多·贝托鲁奇',' 尊龙 / 陈冲 / 邬君梅 / 彼得·奥图尔 / 英若诚',14,NULL,9,1987,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/33c17856-7be8-40fe-8f17-24fb38a55c1e.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/3e6f58b5-ddfe-44a7-a8a0-178429197079.mp4',9.30,'合作方2','历史','英国',2,0),(62,'至暗时刻','影片讲述英国首相丘吉尔在作为首相期间面临的最重要的审判：是向纳粹妥协做俘虏，还是团结人民群起反抗？丘吉尔将集结整个国家为自由奋战，试图改变世界历史进程，度过黎明前的黑暗。',' 乔·赖特',' 加里·奥德曼 / 克里斯汀·斯科特·托马斯 / 莉莉·詹姆斯',14,NULL,9,2017,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/f40e4d46-657b-4bc8-a92f-55340d8644b1.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/c2785ea0-a9ee-4957-b3e6-e44483ba7b9d.mp4',8.50,'合作方2','历史','英国',2,0),(63,'敦刻尔克','　故事改编自著名的二战军事事件“敦刻尔克大撤退”。二战初期，40万英法盟军被敌军围困于敦刻尔克的海滩之上，面对敌军步步逼近的绝境，形势万分危急。英国政府和海军发动大批船员，动员人民起来营救军队。\n　　英国士兵汤米（菲昂·怀特海德 Fionn Whitehead 饰）在逃离海滩的过程中相继结识吉布森与亚历克斯，同时民用船主道森先生（马克·里朗斯 Mark Rylance 饰）与儿子彼得、17岁少年乔治也离开英国，去往敦刻尔克拯救士兵。三人陆续搭救了海军（基里安·墨菲 Cillian Murphy 饰）、飞行员柯林斯及汤米一行人，而战斗机飞行员法瑞尔（汤姆·哈迪 Tom Hardy 饰）则在被敌人双面夹击的艰难情形下顽强战斗。\n　　影片的故事从陆、海、空三个角度讲述，在德国军队的包围下，每个人不得不为自己的命运背水一战，才有可能活着回家。','克里斯托弗·诺兰',' 菲恩·怀特海德 / 汤姆·格林-卡尼 / 杰克·劳登',9,NULL,9,2017,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/1180af60-6b6b-47a1-9b5b-37224a125b62.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/1d4b7de8-b556-4543-a979-239570036ea5.mp4',8.40,'合作方2','战争','英国',2,0),(64,'血战钢锯岭','　1945年，第二次世界大战接近尾声，作为邪恶轴心重要成员的日本，其嚣张态势已成强弩之末。是年，决定战局走向的冲绳岛战役拉开序幕，成千上万斗志昂扬的美国大兵被派往冲绳，等待他们的则是敌军重兵防守、凶险异常的钢锯岭。在这群人中间，却有一个不愿拿起武器的军医。他名叫戴斯蒙德·道斯（安德鲁·加菲尔德 Andrew Garfield 饰），来自美国的弗吉尼亚。太平洋爆发之际，瘦弱的戴斯蒙德志愿成为救死扶伤的军医而应征入伍。可因童年和家庭的原因，他始终不愿拿起枪支操练，为此宁愿背上拒服兵役的罪名被送上军事法庭。几经周折，戴斯蒙德最终和战友来到了钢锯岭。枪林弹雨，转瞬之间无数人应声倒地。在信仰和信念的支持下，戴斯蒙德仅凭一己之力拯救了数十条濒死的生命……',' 梅尔·吉布森','安德鲁·加菲尔德 / 萨姆·沃辛顿 / 文斯·沃恩',9,NULL,4,2016,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/6366c144-0818-46a5-baa0-87836a811a51.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/af51989b-33c8-41ba-b7ce-1675305b253a.mp4',8.70,'合作方2','战争','美国',2,0),(65,'大决战之辽沈战役','1945年8月，日本帝国主义宣布投降，饱经战乱之苦的中华民族在短暂的胜利喜悦过后，即将迎来决定民族命运的重要时刻。随着蒋介石（赵恒多 饰）撕毁停战协定，国共两党内战全面爆发。经过两年的正面对决，国共双方的差距逐渐缩小，战局终于迎来决定性的时刻。1948年初，毛泽东（古月 饰）、周恩来、任弼时等共产党重要领导人离开陕北根据地，与刘少奇、朱德率领的中央工作委员会在河北会合。经过一番审慎的考量与讨论，领导人们命令林彪（马绍信 饰）所率领的五十万东北野战军全面发起夺取东北辽沈战役。对东北去留举棋不定的蒋介石被迫应战，中华民族的命运之战拉开序幕……\n　　本片为中国共产党诞生七十周年纪念作品，是大决战三部曲的第一部。',' 李俊 / 杨光远',' 古月 / 苏林 / 赵恒多 / 吴志远 / 孙海英',14,NULL,1,1991,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/fe0c452d-f31c-4664-b233-2255435b0535.png','',9.20,'合作方1','历史','内地',1,0),(66,'大决战之淮海战役','　1948年9—10月间，辽沈战役和济南战役相继胜利，标志着解放战争决定性转折点的到来。在此危急关头，蒋介石（赵恒多 饰）紧急调配旗下三个兵团17万人的优势兵力固守中原，同年11月，华东野战军向黄百韬（许还山 饰）兵团发动攻击，最大规模的淮海战役正式打响。地下党员何张防线的临场起义，为时间占下风的粟裕（谢伟才 饰）赢得战机，顺利切断了黄百韬的退路。在此之后，国共双方调兵遣将，各逞其能，中原战场顿时变成规模宏大、破坏力极强的巨大漩涡，淮海战役朝向令人始料未及的规模迅速扩大。这是一场决定中华民族命运的关键战役，势将永远载入史册……\n　　本片为中国共产党诞生七十周年纪念作品，是大决战三部曲的第二部。 ','李俊 / 蔡继渭 / 韦廉','古月 / 苏林 / 卢奇 / 傅学诚 / 刘锡田',14,NULL,1,1991,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/4305e435-f2bd-4cb3-90c5-19e0a6f25e1b.png','',9.00,'合作方1','历史','内地',1,0),(67,'大决战之平津战役','20世纪40年代末，古老的中华民族迎来了决定命运的重要时刻。国共两党的抗争进入攻坚阶段，辽沈战役和淮海战役后，蒋介石（赵恒多 饰）受到极大触动，意图撤回华北六十万国军进入淮海，构筑一条坚固的江淮防线。在此危急关头，毛泽东主席（古月 饰）在西柏坡发出指令，授意林彪（马绍信 饰）率领东北野战军秘密跨越长城，会同聂荣臻的华北野战军发起平津战役，分割傅作义（李定保 饰）军团以作各个歼灭。傅一面婉拒美国势力入住华北的请求，一面说服总统打消军队南撤的念头，顺利在华北取得空前的权力。谁知在此期间，解放军已悄悄完成对平津的包围。傅作义感到大势已去，决定通过身为共产党员的女儿冬菊（陈红梅 饰）与对手和谈。只是和平的果实来之不易，在此之前还要经受更多的考验……\n　　本片为中国共产党诞生七十周年纪念作品，是大决战三部曲的第三部。','李俊 / 韦廉',' 古月 / 苏林 / 马绍信 / 鲁继先 / 史崇仁 ',14,NULL,1,1992,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/725f09c7-2825-44ca-b87f-1cdb57cbd219.png','',9.00,'合作方1','历史','内地',1,0),(68,'高山下的花环','　驻扎在四川广元的九连长梁三喜（吕晓禾 饰）为了从军政治部调来的指导员赵蒙生（唐国强 饰）推迟了探亲假，可出身高干家庭吃不了苦的蒙生打算只干几个月就走。1979年，赵母吴爽（刘燕生 饰）得知蒙生部队将要赴越作战，加紧督办调动之事。耿直的炮排长靳开来（何伟 饰）听说后火冒三丈，扬言要自费上北京告状。部队开赴云南边境，吴爽孤注一掷请求军长雷震（童超 饰）将蒙生调回后方……','谢晋',' 吕晓禾 / 唐国强 / 何伟 / 童超 / 盖克 ',9,NULL,1,1984,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/1a265318-4306-43fe-a315-710ce9544efa.png','',9.50,'合作方1','战争','内地',1,1),(69,'西线无战事','该片改编自埃里希·玛利亚·雷马克撰写的同名经典小说，讲述在第一次世界大战期间，保罗·鲍曼和同学莱尔、米勒参加了德国国民志愿兵，被派往前线与法军作战。在战场上，他们目睹到了残酷的饥饿、血腥和死亡，战争的荒谬无情让保罗从迷恋战争到心灰意冷。',' 爱德华·贝尔格','费利克斯·卡默雷尔 / 阿尔布雷希特·舒赫',9,NULL,11,2022,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/5e468167-6e54-4e7f-8bec-30b4db855016.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/386cf67c-f34f-4827-aa6d-659ff6578749.mp4',8.50,'合作方2','战争','德国',2,0),(70,'帝国的毁灭','　这是一部纪实性电影，逼真地反映了希特勒人生的最后12天，第三帝国最后的日子。\n　　苏联红军已经攻入柏林，希特勒（布鲁诺·甘茨 Bruno Ganz 饰）和情妇爱娃（茱莉安·柯勒 Juliane Köhler 饰）也躲到了掩体下。爱娃知道自己是来陪希特勒一起共赴黄泉的，但她并 不后悔。即使在她向希特勒为妹夫求情遭拒绝后，她也和希特勒一起举办了最后一次的婚礼。\n　　希特勒的忠实追随者戈倍尔（乌尔里希·马特斯 Ulrich Matthes 饰）决心全家一起陪着元首殉葬。他共有7个孩子，他和妻子坚决不让自己的孩子们在没有帝国的天空生长，在希特勒和爱娃自杀后也一同自杀。令人不胜感慨。\n　　历史的真实通过镜头一幕幕重现。',' 奥利弗·希施比格尔','布鲁诺·冈茨 / 亚历山德拉·玛丽亚·拉娜 / 科琳娜·哈弗奇 ',14,NULL,11,2004,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/94fab47a-585a-46d5-86d4-9412c4fb778e.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/040f29d1-90fa-4156-a31c-64fae9fbf46e.mp4',8.90,'合作方2','历史','德国',2,0),(71,'钢琴家','史标曼（艾德里安•布洛迪 Adrien Brody 饰）是波兰一家电台的钢琴师。二战即将爆发之时，他们全家被迫被赶进华沙的犹太区。在战争的颠沛流离中，家人和亲戚最终被纳粹杀害，而史标曼本人也受尽种种羞辱和折磨，他侥幸得到一位朋友的帮助，暂时有了藏身之处。战争愈加猛烈，朋友不得不抛下他回老家寻得安全的住所养育儿女。此时史标曼恶病缠身，却还要在搜捕中逃亡。在废墟的阁楼上他遇见了一名德国军官，在军官的要求下他弹奏了钢琴曲。美妙的琴声令德国军官萌发了恻隐之心，他暗暗帮助史标曼直到苏军对波兰的解放到来…… 影片根据波兰钢琴家瓦拉迪斯罗•斯皮曼(Wladyslaw Szpilman)的自传体小说《死亡城市》改编。','罗曼·波兰斯基',' 阿德里安·布罗迪 / 托马斯·克莱舒曼 / 艾米莉娅·福克斯 / 米哈乌·热布罗夫斯基',15,NULL,9,2002,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/f55fb3b9-291b-4820-82b9-6f98045364b9.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/ec8bd55e-5446-4ad7-ac60-8bf05d557f9b.mp4',9.30,'合作方2','剧情','英国',2,0),(72,'钢的琴','上世纪90年代初，东北某重工业城市。原钢厂工人陈桂林（王千源 饰）在下岗后，独自拉起了一支乐队，终日奔波在婚丧嫁娶、店铺开业的营生之中，生活勉强维持。他的妻子小菊（张申英 饰）离家出走，转投有钱的假药商人怀抱。如今小菊光鲜回归，不仅要与桂林离婚，还要争夺独生女小元的抚养权。桂林慨叹自己失败的命运，于是一心要将女儿培养成钢琴家。为了得到女儿，他四处筹措买钢琴的钱，甚至和女友淑娴（秦海璐 饰）以及当年钢厂的好哥们夜入学校偷钢琴。\n　　当所有的办法都失败后，桂林偶然翻到一本关于钢琴的俄国文献，于是叫上伙伴们在早已破败的厂房中开始了手工制造钢琴的征途……','张猛','王千源 / 秦海璐 / 张申英 / 刘谦 / 罗二羊',15,NULL,1,2010,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/b06b5b04-e648-4aa2-956d-deae18531827.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/e12ac53b-1efe-47a5-b4d8-6402cd26c3bf.mp4',8.50,'合作方1','剧情','内地',1,0),(73,'花样年华','　1960年代的香港，报馆编辑周慕云（梁朝伟 饰）与太太搬进一间住户多是上海人的公寓，和某家日资公司的贸易代表陈先生与太太苏丽珍（张曼玉 饰）成了邻居。因为发现各自在外工作的配偶背着他们有了婚外情，周慕云和苏丽珍开始见面商讨未来可能发生的事情以及相应对策。\n　　起初两人是君子之交淡如水就事谈事，可是日子一日接一日过去后，在周围一帮上海邻居的闲言碎语中，他们发现配偶的事早空出了他们的脑袋，彼此眼里只剩下了对方，而刻意回避已生出的感情的结果，是更加刻骨的相思。','王家卫','张曼玉 / 梁朝伟 / 潘迪华 / 雷震 / 萧炳林',3,NULL,2,2000,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/bbf8e9e9-fb29-4fb9-b491-0e66d7ed1360.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/033ed5cf-bc53-476b-98f7-1adebac4de7c.mp4',8.80,'合作方1','爱情','中国香港',1,0),(74,'无间道','　1991年，香港黑帮三合会会员刘健明（刘德华）听从老大韩琛（曾志伟）的吩咐，加入警察部队成为黑帮卧底，韩琛许诺刘健明会帮其在七年后晋升为见习督察。1992年，警察训练学校优秀学员陈永仁（梁朝伟）被上级要求深入到三合会做卧底，终极目标是成为韩琛身边的红人。2002年，两人都不负重望，也都身背重压，刘健明渐想成为一个真正的好人，陈永仁则盼着尽快回归警察身份。\n　　重案组从陈永仁手中获悉一批毒品交易情报，锁紧目标人物韩琛，没料情报被刘健明泄出，双方行动均告失败。但此事将双方均有卧底的事实暴露，引发双方高层清除内鬼的决心。命运迥异又相似的刘健明和陈永仁开始在无间道的旅程中接受严峻考验。',' 刘伟强 / 麦兆辉',' 刘德华 / 梁朝伟 / 黄秋生 / 曾志伟 / 陈慧琳',5,NULL,2,2002,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/85a4b31c-2cff-438b-bda6-492154319427.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/b0be4f16-8de5-4ee5-8458-b160b8aa9626.mp4',9.30,'合作方1','犯罪','中国香港',1,0),(75,'扫毒','从小一起长大的好兄弟马昊天（刘青云 饰）、张子伟（张家辉 饰）和 苏建秋（古天乐 饰）共同效力于警队扫毒科。在一次临时改变计划的行动后，建秋因为卧底身份不能与妻子（袁泉 饰）过正常生活而心生退意，但在阿天与子伟的劝说下，三人决定进行最后一搏。建秋跟着毒贩老大黑柴（林国斌 饰）前往泰国与毒贩Bobby（卢惠光 饰）进行对接，目的是见到行动的最大目标“八面佛”（卢海鹏 饰），阿天则和子伟以及同事阿益（吴廷烨 饰）进行跟进。由于泰国警方的配合不力导致建秋身份暴露，虽然建秋答应阿天继续把交易完成，但失败的导火索已经埋下。交易当天警方几乎全军覆没，危急之时阿天挟持了八面佛的女儿缅娜（宝儿 饰）准备逃命，八面佛承诺只要还回缅娜阿天可以带走建秋和子伟中的一个，没被选中的则要被推进鳄鱼池，面对抉择阿天及进退两难……',' 陈木胜',' 古天乐 / 张家辉 / 刘青云 / 袁泉 / 卢海鹏',1,NULL,2,2013,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/849cea61-e6f6-4f50-9f62-d874b3aa4336.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/250acf9b-0da8-4f60-a061-c71e94f85d2c.mp4',7.60,'合作方1','动作','中国香港',1,0),(76,'血观音','　棠家一脉花开，将军身故，棠夫人站在家族宗法宝塔上，也就立足弥陀乡政治的顶端。黑白两道，茶盏交错之间，玲珑心，剔透眼，柔软身段，霹雳手段，女人天下。大女儿棠宁玲珑八面，却怀一股心思幽微，小女儿棠真乖巧听话，学着继承泡茶待客之道，随棠夫人帘后织手暗操线，青春初丰满的羽翼，能如何担起腥风血雨？棠家牵线的土地开发计划出现变数，好友议员一家遭灭门惨案，以血掀变，弥陀乡势力重新洗牌，暗潮涌动，台北二十年，大家深宅三代女人，千手染血的观音，骨与血，治与乱，情欲与权力层层密谋穿织。',' 杨雅喆',' 惠英红 / 吴可熙 / 文淇 / 柯佳嬿 / 陈莎莉',10,NULL,3,2017,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/2cfe9775-2958-419d-a80d-4d625131983e.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/182671f2-fbd8-4aa4-97d3-9ba329acd334.mp4',8.60,'合作方1','悬疑','中国台湾',1,0),(77,'大佛普拉斯','菜埔（庄益增 饰）是一家雕塑厂的夜间保安，家中有一位重病的老母亲需要照顾。肚财（陈竹昇 饰）是菜埔唯一的朋友，菜埔经常在值夜班的时候把肚财叫过来和他作伴。一天，两人突发奇想决定看一看菜埔的老板黄启文（戴立忍 饰）的行车记录仪里记录了哪些影像，希望向来风流的老板能够贡献出一些精彩的片段以解两个独身男人内心里的寂寞之苦。\n　　行车记录仪所记录的影像果然没有让菜埔和肚财失望，但与此同时，两人也发现了黄启文的许多不可告人的秘密。实际上，菜埔和肚财的一举一动皆没有逃过黄启文的眼睛，为了保住自己的地位和名声，他决定采取一些必要的行动。',' 黄信尧','庄益增 / 陈竹升 / 戴立忍 / 张少怀 / 陈以文',15,NULL,3,2017,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/f11346b7-3663-4378-91b5-ffaed833e840.webp','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/3d359217-77a0-4fca-b181-e9cab1146f19.mp4',8.70,'合作方1','剧情','中国台湾',1,0),(78,'唐人街探案','天赋异禀的结巴少年秦风（刘昊然 饰）警校落榜，被姥姥遣送泰国找远房表舅——号称“唐人街第一神探”，实则猥琐的大叔唐仁（王宝强 饰）散心。不想一夜花天酒地后，唐仁沦为离奇凶案嫌疑人，不得不和秦风亡命天涯……穷追不舍的警探黄兰登（陈赫 饰）、无敌幸运的警察坤泰（肖央 饰）、穷凶极恶的匪帮三人组、高深莫测的唐人街教父、美艳风骚的老板娘阿香（佟丽娅 饰）等悉数登场！七天！唐仁、秦风必须取长补短、同仇敌忾！他们能否躲避警察追捕、匪帮追杀、黑帮围剿，在短短七天内，完成找到失落的黄金并查明真凶，为自己洗清罪名这些逆天的任务？','陈思诚',' 王宝强 / 刘昊然 / 佟丽娅 / 陈赫 / 肖央',2,NULL,1,2015,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/1d221015-4d9f-466a-8264-d840f822ab60.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/e6e8ecd6-f837-4c10-9f29-2a5601b6a018.mp4',7.70,'合作方1','喜剧','内地',1,0),(79,'唐人街探案2','突然得到唐仁（王宝强 饰）即将结婚的消息，喜出望外的秦风（刘昊然 饰）匆忙登上飞往美国纽约的班机。谁知落地后很快发现，这不过是唐仁诓他过来的谎言。唐仁把秦风带到了一座豪华宅邸，这里早已云集包括野田昊（妻木夫聪 饰）在内的数位世界顶尖侦探。把他们召集到这里的是北美华人堂口老大七叔（曾江 饰），就在不久前他的宝贝孙子被人残忍杀害，不仅如此，尸体还被划出Y字形伤口，心脏不翼而飞。七叔悲愤交加，悬赏500万势要抓住杀人真凶。\n　　扑朔迷离的凶案现场和作案手法，以及高额的赏金，让这群身怀绝技的侦探们跃跃欲试，他们摩拳擦掌，迎接挑战……','陈思诚','王宝强 / 刘昊然 / 肖央 / 刘承羽 / 尚语贤',2,NULL,1,2018,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/37390ece-7ada-4538-a5e2-46c1524f819c.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/601fddde-34e4-4d55-b93e-f8c654bf5bcf.mp4',6.60,'合作方1','喜剧','内地',1,0),(80,'夏洛特烦恼','　在学生时代的初恋秋雅（王智 饰）的婚礼上，毕业后吃软饭靠老婆养的夏洛（沈腾 饰）假充大款，出尽其丑，中间还被老婆马冬梅（马丽 饰）戳穿暴捶。混乱之中，夏洛意外穿越时空，回到了1997年的学生时代的课堂里。他懵懵懂懂，以为是场真实感极强的梦，于是痛揍王老师，强吻秋雅，还尝试跳楼让自己醒来。当受伤的他从病床上苏醒时，他意识到自己真的穿越了时空。既然有机会重新来过，那不如好好折腾一回。他勇敢追求秋雅、奚落优等生袁华（尹正 饰）、拒绝马冬梅的死缠烂打。后来夏洛凭借“创作”朴树、窦唯等人的成名曲而进入娱乐圈。\n　　他的人生发生翻天覆地的巨变，但是内心某个地方却越来越感到空虚…… ',' 闫非 / 彭大魔',' 沈腾 / 马丽 / 尹正 / 艾伦 / 王智 ',2,NULL,1,2015,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/93fb7744-a1ad-4ccb-814c-2cac530cb264.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/a8481ffc-d362-4ef4-929f-c5ef705d4890.mp4',7.90,'合作方1','喜剧','内地',1,0),(81,'误杀','　李维杰（肖央 饰）与妻子阿玉（谭卓 饰）来泰打拼17年，膝下育有两个女儿，年届四十的他靠开设网络公司为生，为人也颇得小镇居民的好感，而这一切美好却被突如其来的不速之客打破。这个充斥走私，贩毒活动的边陲小镇，各种权力交织碾压公平正义。李维杰的大女儿平平（许文珊 饰）被督察长拉韫（陈冲 饰）的儿子素察（边天扬 饰）迷奸，因反抗误杀对方。李维杰曾亲眼目睹督察长滥用私刑，深知法律无用，为了维护女儿，捍卫家人，李维杰埋尸掩盖一切证据，在时间与空间的交错缝隙中，与警方在身心层面，展开了殊死一搏的较量。',' 柯汶利',' 肖央 / 谭卓 / 陈冲 / 姜皓文 / 秦沛',5,NULL,1,2019,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/2dfe48c7-0995-4d97-a0bb-02ee2197345d.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/ed8ad0a8-d207-47fb-9bb2-8b9e5f3b604c.mp4',7.50,'合作方1','犯罪','内地',1,0),(82,'牯岭街少年杀人事件','结识小明（杨静怡）前，小四（张震）是典型的乖仔，是父母的希望和兄妹的骄傲（一家人指望他考上名牌大学将来提升全家的社会地位），他有一个喜欢摇滚乐的自称“小猫王（王启赞）”的好友，两人虽会去树林看人幽会，但过的是与周围诸多在“小公园”混的少年人完全两样的生活。\n　　喜欢上小明后 ，小四便像跌进一个无底深渊，开始被外界的各种力量牵着鼻子走。新识仰慕对象honey（林鸿铭）意外身亡，一向敬重的父亲的自尊与精神因为某次事件严重受损，加上将一次次“欺骗玩弄”他感情的小明“看透”，血气方刚又有很强道德感的小四终于走上犯罪的道路，期望用自己的刀结束事件的根源。但小四不知的是，他眼中的根源只是这条食物链中微不足道的一环。','杨德昌',' 张震 / 杨静怡 / 张国柱 / 王启赞 / 林鸿铭',5,NULL,3,1991,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/6d9e5ef7-974c-4293-a637-b8ab6256037e.webp','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/6fbd237c-a730-4d4c-87e5-fbd5db6e77e9.mp4',8.90,'合作方1','犯罪','中国台湾',1,0),(83,'情书','　日本神户某个飘雪的冬日，渡边博子（中山美穗）在前未婚夫藤井树的两周年祭日上又一次悲痛到不能自已。正因为无法抑制住对已逝恋人的思念，渡边博子在其中学同学录里发现“藤井树” 在小樽市读书时的地址时，依循着寄发了一封本以为是发往天国的情书。\n　　不想不久渡边博子竟然收到署名为“藤井树（酒井美纪）”的回信，经过进一步了解，她知晓此藤井树是一个同她年纪相仿的女孩，且还是男友藤井树（柏原崇）少年时代的同班同学。为了多了解一些昔日恋人在中学时代的情况，渡边博子开始与女性藤井树书信往来。而藤井树在不断的回忆中，渐渐发现少年时代与她同名同姓的那个藤井树曾对自己藏了一腔柔情。',' 岩井俊二',' 中山美穗 / 丰川悦司 / 酒井美纪 / 柏原崇 / 范文雀',3,NULL,5,1995,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/0711c124-882f-436f-9347-f0176d8ff493.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/ca2d2faf-3997-4abd-a943-05abad0d226b.mp4',8.90,'合作方2','爱情','日本',2,0),(84,'不能说的秘密','叶湘伦（周杰伦 饰）是淡江艺术高中的一名插班生，父亲（黄秋生 饰）是该校的一名教师。这天同学晴依（曾恺玹 饰）带他参观学校，接着他独自来到了学校的旧琴房，本身弹得一首好曲的他被某处传来的一首钢琴曲吸引住了。他来到其中一间旧琴房，遇到了路小雨（桂纶镁 饰），纯纯的爱情故事由此发生了。一直以来，叶湘伦都觉得小雨充满了神秘，却无法进一步了解她。叶湘伦约小雨到琴房见面，叶湘伦以为晴依是小雨，跟晴依接吻时被小雨看到，自此之后叶湘伦就没有再看到小雨。叶湘伦到处寻找小雨，发现了那个小雨所说“不能说的秘密”的全部真相。','周杰伦',' 周杰伦 / 桂纶镁 / 黄秋生 / 曾恺玹 / 苏明明',3,NULL,3,2007,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/ab61ee92-dde6-43c1-a38f-4215d8cbc34e.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/6c469b70-e6a9-4f0f-86ac-7d5632814872.mp4',8.20,'合作方1','爱情','中国台湾',1,0),(85,'南方车站的聚会','南方某城市，重案队长刘队（廖凡 饰）重金悬赏在逃罪犯周泽农（胡歌 饰）。陪泳女刘爱爱（桂纶镁 饰） 、周泽农曾经的好友华华（奇道 饰）、五年未见的妻子杨淑俊（万茜 饰），各色人等各怀心事，相继被卷入这场罪与罚的追击旋涡。冒险与爱情，人性与救赎，这场特别的“聚会”该如何收场？善恶有道一念之间。\n　　中国导演刁亦男曾凭借前作《白日焰火》获第 64届柏林国际电影节最佳影片金熊奖，凭本片入围第 72届戛纳国际电影节主竞赛单元。','刁亦男',' 胡歌 / 桂纶镁 / 廖凡 / 万茜 / 奇道',5,NULL,1,2019,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/61e3754d-244e-4767-b117-3f981db9c69c.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/623870e0-2eb1-42ca-ac39-26e1b320e3eb.mp4',7.40,'合作方1','犯罪','内地',1,0),(86,'素媛','她（李来 饰）是一个美丽平凡的小女孩，和爸爸妈妈生活在位于街角的家中。家里经营着以她的名字素媛命名的杂货店，母亲（严智媛 饰）作为老板娘日夜忙碌不得闲暇，父亲则在工厂干着繁重的工作。在那个飘雨的早上，素媛打着雨伞独自上学。在离学校近在咫尺的地方，她遭遇一个相貌猥琐、酒气冲天的大叔，由此开启了她的悲剧之旅。柔嫩的小花遭到暴风雨无情摧残，受伤的岂止枝枝叶叶，更是那迎着阳光无忧成长的心。无良媒体铺天盖地大肆渲染，作为受害者的素媛一家仿佛成了周身污秽的耻辱之人，被四周诧异好奇的目光所包围。\n　　妈妈悲痛欲绝，几近崩溃。爸爸全力保护女儿，但受伤的小天使却拒绝爸爸的靠近。问凶之路伴随着天使的治愈旅程，美丽的女孩可会再露灿烂笑容？ ',' 李濬益',' 薛景求 / 严志媛 / 李来 / 金海淑 / 金相镐',15,NULL,6,2013,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/fb9fa657-9b1c-48a1-859a-fe15254318eb.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/80a51005-3e54-4f01-a33b-bc037e157c22.mp4',9.30,'合作方2','剧情','韩国',2,0),(87,'金福南杀人事件始末','在首尔金融业独自打拼的单身女子郑海媛（池成媛 饰）自然承受来自方方面面的巨大压力，她的情绪越来越紧张，最终不得不被迫休假。利用假期，海媛回到阔别已久的家乡无岛。这里风景秀美，民风粗犷甚至有些野蛮，男尊女卑的现象依然十分严重。海媛重逢了童年的玩伴金福南（徐英姬 饰），这是一个温和开朗、任劳任怨的女人，但是她的丈夫和家人都视其为猪狗，任意欺负和凌辱。福南希望女儿小燕拥有更好的人生，只是在这个蛮荒所在，人的尊严被肆意践踏。巨大的压力下，逆来顺受的福南化身为悲剧的复仇女王……\n　　本片为韩国名导金基德的导演助理张哲秀的长片处女作。','张哲洙',' 徐英姬 / 池成媛 / 朴政学 / 白秀莲 / 黄民浩',5,NULL,6,2010,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/0e377449-d951-47a3-8388-10bbda0aed4b.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/b57b886d-8f32-4f91-a6ad-43ba6201e4e6.mp4',8.60,'合作方2','犯罪','韩国',2,0),(88,'杀人回忆','1986年，韩国京畿道华城郡，热得发昏的夏天，在田野边发现一具女尸，早已发臭。小镇警察朴探员（宋康昊饰）和汉城来的苏探员（金相庆饰）接手案件，唯一可证实的是这具女尸生前被强奸过。线索的严重缺乏让毫无经验的朴探员和搭档曹探员（金罗河饰）只凭粗暴逼供和第六感推断，几次将犯罪 嫌疑人屈打成招。而苏探员客观冷静，据理分析，几次排除嫌疑，警察内部为了证明与推翻矛盾不断，然而无辜女子还是接二连三被残忍杀害，他们只好达成共识一起合作。此时，一个极其符合作案特征的小青年（朴海日饰）成为最大嫌疑人，警方神经绷紧地锁定住他，同时DNA检测报告也被送往美国，然而案件并未在此处停止。','奉俊昊','宋康昊 / 金相庆 / 金雷夏 / 宋在浩 / 边希峰',10,NULL,6,2003,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/2944ec79-2c22-4e74-add2-aff9f3a1d33a.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/8102c864-ae3e-4d1f-b2de-df38ecd3aced.mp4',8.90,'合作方2','悬疑','韩国',2,0),(89,'釜山行','　证券公司基金管理人石宇（孔侑 饰）光鲜精干，却也是个重利轻义之徒。妻子为此与之决裂，女儿秀安（金秀安 饰）则对如此自私的父亲越来越失望，决定前往釜山和母亲生活。在秀安生日这天，石宇抽出时间陪伴女儿登上开往釜山的特快列车。而与此同时，城市四处出现了极为可疑的暴动事件。政府极力洗白无法掩盖丧尸肆虐的事实，即便懵然无知的列车乘客也因为不速之客的到来而堕入恐慌绝望的地狱中。开车的刹那，一名感染者冲入车厢，而她很快尸变并对目光所及之处的健康人展开血腥屠杀。未过多久，丧尸便呈几何数爆发性地增长。石宇被迫和幸存者的乘客们在逼仄的空间中奋力求生。\n　　通往釜山的遥遥旅途布满杀机，危难时刻每个幸存者的人性也承受巨大的考验……',' 延尚昊',' 孔刘 / 郑裕美 / 马东锡 / 金秀安 / 金义城',7,NULL,6,2016,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/13920da0-1abd-445e-903d-51dcc4a38799.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/621f5e54-460c-48a4-9d9b-bb327af14dcb.mp4',8.60,'合作方2','恐怖','韩国',2,0),(90,'铁线虫入侵','制药公司小职员医学博士出身的宰赫（金明民 饰）早些年被弟弟宰弼（金烔完 饰）劝诱炒股，结果赔得精光，如今委身于一家毫无前景的制药公司做推销员，在外低声下气，看客户脸色行事，心中的郁结只有向家中妻儿宣泄。与此同时，汉江流域附近接连发现数十具尸体，死者全身皆如干尸，死状恐怖。这一事件波及甚广，连宰赫身边的人也无法幸免。经调查发现，死者体内无一例外寄居着本应存在于昆虫身上的铁线虫，铁线虫会刺激宿主食欲大增以吸收养分，等到繁殖期时令宿主神志不清，投水自杀，再进入水中大量繁殖。面对这一新型变种，人类束手无策，无计可施，死亡人数呈几何数增加，韩国上下乱作一团，有如末日。\n　　原本为生计奔忙已焦头烂额的宰赫，该如何保护家人幸免于难……',' 朴正祐','金明民 / 金烔完 / 文晶熙 / 李荷妮',11,NULL,6,2012,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/da8610de-8e4d-473c-a202-b2eb0605b59f.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/b0ba1cb6-1f58-46cc-bbb4-7973fa84f4f9.mp4',6.80,'合作方2','灾难','韩国',2,0),(91,'天注定','家住乌金山的大海（姜武 饰）对村长和焦胜利利用煤矿大发不义之财愤愤不平，他几次三番要讨个说法，但都碰了一鼻子灰，甚至被对方暴揍一顿，大海心头的怒火被彻底点燃；游走全国各地的三儿（王宝强 饰）赶在春节前回家，家中正给七十岁老母祝寿，他对一切都兴致索然，只向往着佩带手枪行走江湖的血腥岁月；在按摩院工作的小玉（赵涛 饰）希望和情人（张嘉译 饰）早点儿确立关系，送走情人后，她被对方的妻子教训了一番。未过多久，两个仗势欺人的客人对她图谋不轨，由此引发了不可挽回的冲突；在东莞打工的小辉（罗蓝山 饰）为逃避给工友的生活费，来到一家夜总会谋生。他邂逅美丽的同乡（李梦 饰）。爱情很美好，现实太糟糕。对这个内心空洞的青年来说，似乎所有的路都被堵死了…… ',' 贾樟柯',' 赵涛 / 姜武 / 王宝强 / 罗蓝山 / 张嘉益 ',5,NULL,1,2013,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/5d158dd7-49c0-4a3c-9176-faba33a2c347.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/ef78a883-fc77-4493-baf8-91dd0e1a0492.mp4',8.30,'合作方1','犯罪','内地',1,0),(92,'无人区','小有名气但利欲熏心的律师潘肖（徐峥 饰），凭借扎实的法律知识和巧舌如簧的庭辩技巧，成功帮盗捕国家珍禽阿拉泰隼并残忍杀害一名警察的西北盗猎团伙老大（多布杰 饰）洗脱罪名。老大承诺十天后付清余款，潘肖则要求对方用一辆红色轿车抵押。在此之后，他驾驶着新车踏上从西北荒漠返回大都会的路程。谁知路上险情不断，先是和一对开卡车拉茅草的哥俩（王双宝 & 巴多 饰）发生摩擦，导致人伤车损，接着又不慎撞飞一个似乎拦车求助的男子（黄渤 饰）。自知摊上人命的潘肖辗转来到一家专事不法勾当的黑店，并在此结识了受困于此的妓女（余男 饰）。与此同时，盗猎老大尾随其后，似乎另有凶险计划。\n　　此时潘肖还没真正意识到，他前方是怎样一条充满凶险的旅途……',' 宁浩',' 徐峥 / 黄渤 / 余男 / 多布杰 / 王双宝',5,NULL,1,2013,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/0f06f170-3a39-46e8-93e3-17b2909f17e7.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/70e953fe-5760-4861-9f5d-deb9863de377.mp4',8.40,'合作方1','犯罪','内地',1,0),(93,'疯狂的石头','重庆一间工艺品厂已经濒临倒闭，却不料在拆倒旧厂房的时候，发现了厕所里的一件宝物——一块价值连城的翡翠。厂里决定用这块翡翠举办一个展览，赚些钱发拖欠了几个月的工人工资。期间由工艺品厂保卫科长包世宏（郭涛 饰）负责看守这件宝物。但是，国际大盗麦克与本地一帮小偷却让包世宏一筹莫展，他们各施其技接近翡翠，展览馆开始了一场明争暗斗的较量。黑色幽默也开始幕幕上演。翡翠的价值几何？最后谁是胜出者？事情远没有表面那么简单…… ',' 宁浩','郭涛 / 刘桦 / 连晋 / 黄渤 / 徐峥',2,NULL,1,2006,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/67c8297d-886b-49f8-85cb-25b5bcff6b50.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/fc4f9219-d6a6-42c6-a1e9-b155e7c322b7.mp4',8.60,'合作方1','喜剧','内地',1,0),(94,'我不是药神','　普通中年男子程勇（徐峥 饰）经营着一家保健品店，失意又失婚。不速之客吕受益（王传君 饰）的到来，让他开辟了一条去印度买药做“代购”的新事业，虽然困难重重，但他在这条“买药之路”上发现了商机，一发不可收拾地做起了治疗慢粒白血病的印度仿制药独家代理商。赚钱的同时，他也认识了几个病患及家属，为救女儿被迫做舞女的思慧（谭卓 饰）、说一口流利“神父腔”英语的刘牧师（杨新鸣 饰），以及脾气暴烈的“黄毛”（章宇 饰），几个人合伙做起了生意，利润倍增的同时也危机四伏。程勇昔日的小舅子曹警官（周一围 饰）奉命调查仿制药的源头，假药贩子张长林（王砚辉 饰）和瑞士正牌医药代表（李乃文 饰）也对其虎视眈眈，生意逐渐变成了一场关于救赎的拉锯战。\n　　本片改编自慢粒白血病患者陆勇代购抗癌药的真实事迹。',' 文牧野',' 徐峥 / 王传君 / 周一围 / 谭卓 / 章宇',2,NULL,1,2018,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/47140b69-6faa-48fd-9549-dc81f7db8314.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/487995e0-48ae-45da-9bbb-fcfc8f89aa28.mp4',9.00,'合作方1','喜剧','内地',1,0),(95,'心迷宫','河南中原某个平凡的小山村，清早起来突然多出一具烧焦的尸体，这个消息很快传遍全村。村中妙龄女孩黄欢（罗芸 饰）同时失踪，由于弟弟被黄欢甩掉后酗酒意外身亡，王宝山前一日当众宣称要让黄欢偿命。因此，众人一度以为这是女孩的尸体。可是尸体的男性特征又打破了这个猜测。紧接着，尸体身上发现未烧毁的身份证，其身份指向了村花丽琴（孙黎 饰）的丈夫陈自立。哪曾想葬礼进行中途，丽琴又接到另一处打来的电话，通知她其丈夫意外身亡。这一次，焦尸的身份再度变得扑朔迷离。\n　　一向正气凛然的村长（霍卫民 饰）试图查明真相，然而却朝着更为黑暗的方向沉了下去……',' 忻钰坤',' 霍卫民 / 王笑天 / 罗芸 / 杨瑜珍 / 孙黎',10,NULL,1,2014,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/2d4d13b8-5221-4c12-bbd4-dedfa8ebdd3c.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/d180163f-cf16-40dc-8e9b-713207cf207f.mp4',8.70,'合作方1','悬疑','内地',1,0),(96,'百鸟朝凤','　老一代唢呐艺人焦三爷（陶泽如 饰）是个外冷内热的老人，看起来严肃古板，其实心怀热血。影片表现了在社会变革、民心浮躁的年代里，新老两代唢呐艺人为了信念的坚守所产生的真挚的师徒情、父子情、兄弟情。\n　　本片改编自肖江虹同名小说。','吴天明',' 陶泽如 / 李岷城 / 嵇波 / 胡先煦 / 郑伟 ',15,NULL,1,2013,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/7afd93be-0b1c-4104-89ab-4252ee2514f6.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/5d0539a8-037c-4a3f-a236-4202ff6ca2b5.mp4',8.30,'合作方1','剧情','内地',1,0),(97,'菊次郎的夏天','暑假到来，自幼丧父的小学三年级学生正男（关口雄介饰），如今和奶奶生活在一起，暑假特别无聊。他拿出母亲从外地寄回的信，准备自己一个人去爱知县丰桥市看望母亲。\n　　邻居阿姨（岸本加世子饰）发现后，决定帮正男完成心愿。她拿出一笔钱做为旅费，还安排游手好闲的老公菊次郎（北野武饰）陪伴正男一起踏上寻母之途。可是在第一天，菊次郎就把老婆给的钱全部输光，于是两个人只好步行前往爱知。\n　　一路搭顺风车，惹了不少麻烦后，菊次郎终于带着正男到了他母亲的家，但小男孩却十分沮丧。归途中，菊次郎努力安慰他，二人过得十分愉快，夏天就这么过去了。','北野武',' 北野武 / 关口雄介 / 岸本加世子 / 吉行和子 /',2,NULL,5,1999,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/bae81849-e219-41e1-bd22-75432a6bd95d.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/eae4cb5a-bec8-4c4b-9d1c-19d850a8b325.mp4',8.90,'合作方2','喜剧','日本',2,0),(98,'海蒂和爷爷','孤儿海蒂（阿努克·斯特芬 饰）被姨母迪蒂（安娜·希恩斯 饰）送上了阿尔卑斯山，与远离小镇独居于高山的祖父（布鲁诺·甘茨 饰）一同生活。活泼的海蒂在这里如鱼得水，不仅收获了羊倌彼得（奎林·阿格里皮 饰）的友情和孤僻祖父的亲情，还与山下彼得的家人打成一片。一天，海蒂同彼得在山上放羊，姨母突然出现，连哄带骗将海蒂卖到法兰克福的泽塞曼家。从此，目不识丁的海蒂成为了小姐克拉拉（伊莎贝尔·奥特曼 饰）的伴读。克拉拉幼年丧母，大病一场再不能站立，只能被困在豪宅中与轮椅相伴。父亲（马克西姆·梅米特 饰）常年在外很少回家，寂寞的克拉拉把海蒂当成了救命稻草。海蒂能适应泽塞曼家的新生活吗？远在天边的祖父和彼得还能再见吗？克拉拉的腿还有好起来的希望吗？',' 阿兰·葛斯彭纳',' 阿努克·斯特芬 / 布鲁诺·冈茨 / 昆林·艾格匹 ',6,NULL,11,2015,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/1d4ea1ee-c78b-4113-83e6-ccbcf7832b3a.webp','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/238e768b-a14e-4e1b-8d75-8d3afae92693.mp4',9.30,'合作方2','冒险','德国',2,0),(99,'寻梦环游记','热爱音乐的米格尔（安东尼·冈萨雷兹 Anthony Gonzalez 配音）不幸地出生在一个视音乐为洪水猛兽的大家庭之中，一家人只盼着米格尔快快长大，好继承家里传承了数代的制鞋产业。一年一度的亡灵节即将来临，每逢这一天，去世的亲人们的魂魄便可凭借着摆在祭坛上的照片返回现世和生者团圆。\n　　在一场意外中，米格尔竟然穿越到了亡灵国度之中，在太阳升起之前，他必须得到一位亲人的祝福，否则就将会永远地留在这个世界里。米格尔决定去寻找已故的歌神德拉库斯（本杰明·布拉特 Benjamin Bratt 配音），因为他很有可能就是自己的祖父。途中，米格尔邂逅了落魄乐手埃克托（盖尔·加西亚·贝纳尔 Gael García Bernal 配音），也渐渐发现了德拉库斯隐藏已久的秘密。','李·昂克里奇 ',' 安东尼·冈萨雷斯 / 盖尔·加西亚·贝纳尔 / 本杰明·布拉特',8,NULL,4,2017,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/91945230-8cea-4750-a9aa-c3d49660b330.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/68ae6713-633b-40ee-a13a-cdd205e157d1.mp4',9.10,'合作方2','动画','美国',2,0),(100,'龙猫','　小月的母亲生病住院了，父亲带着她与四岁的妹妹小梅到乡间的居住。她们对那里的环境都感到十分新奇，也发现了很多有趣的事情。她们遇到了很多小精灵，她们来到属于她们的环境中，看到了她们世界中很多的奇怪事物，更与一只大大胖胖的龙猫成为了朋友。龙猫与小精灵们利用他们的神奇力量，为小月与妹妹带来了很多神奇的景观，令她们大开眼界。\n　　妹妹小梅常常挂念生病中的母亲，嚷着要姐姐带着她去看母亲，但小月拒绝了。小梅竟然自己前往，不料途中迷路了，小月只好寻找她的龙猫及小精灵朋友们帮助。 ',' 宫崎骏','日高范子 / 坂本千夏 / 糸井重里 / 岛本须美 ',8,NULL,5,1988,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/c8e3c1c3-f103-4a7c-88fc-6535e8de1667.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/31bb31a7-ec14-4549-9cc7-776db83e63b2.mp4',9.20,'合作方2','动画','日本',2,0),(101,'飞屋环游记','　小男孩卡尔（Carl Fredricksen）怀揣着对于冒险的热爱偶遇假小子艾丽（Ellie），而艾丽把整个屋子当成一艘大飞船游戏居然使他对这个女孩子有些着迷，相同的爱好最终使两个人成为了一生的爱侣。\n　　他们有一个梦想，那就是有朝一日要去南美洲的“仙境瀑布”探险，但直到艾丽去世，这个梦想也未能实现。终于有一天，曾经专卖气球的老人卡尔居然用五颜六色的气球拽着他的房子飞上了天空，他决定要去实现他们未曾实现的梦想。令卡尔始料不及的是，门廊居然搭上了一个自称是“荒野开拓者”的小男孩小罗（Russell），小罗的喋喋不休让卡尔对这个小胖墩格外讨厌。\n　　一老一少在飞行中经过了千难万险终于看到了传说中的“仙境瀑布”，在相处过程中卡尔发现小罗其实是个惹人怜爱的孩子。在步行穿越一座森林时，他们遇到了不会飞的大鸟凯文（Kevin）和一只会说话的狗狗逗逗（Dug），让老人惊讶...','彼特·道格特 / 鲍勃·彼德森','爱德华·阿斯纳 / 克里斯托弗·普卢默 / 乔丹·长井',8,NULL,4,2009,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/1cd6b300-7f6d-40a9-ad80-8d6bf92fc85d.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/0ba5cdda-79f1-45ee-92f5-5049f7b3db9c.mp4',9.10,'合作方2','动画','美国',2,0),(102,'怪兽电力公司','我们不知道，在那样的世界里住着那样一群怪物。他们长相滑稽，却必须装作狰狞。因为，在夜深的时候，他们要悄悄的出现在孩子的衣橱里，吓唬刚刚甜美睡去的宝宝。一切，只因为他们是怪物电力公司的员工，而孩子的尖叫，则是怪物王国发电的全部能量。怪物们害怕孩子，却又必须让孩子尖叫。在怪物的国度里，他们都是为全民造福的英雄。\n　　毛怪苏利文（约翰•古德曼）是怪物公司最出色的员工，业绩总是摇摇领先，他吓哭的小孩儿不计其数。他与搭档大眼怪麦克（比利•克里斯托）很受大家的爱戴。一次偶然，毛怪不小心把一个两岁的小女孩阿布（玛丽•吉布斯）带回了怪物世界，引起了极大的恐慌，调皮可爱的阿布把这些可怕的怪物吓的人仰马翻。警方在追捕阿布，而坏蛋亨利（詹姆斯•柯博）也计划利用阿布进行他改革工厂的邪恶计划。\n　　另一方面，在与阿布相处的过程中，毛怪渐渐对她产生莫名的情愫，甚至因此被放逐野外。可是一..','彼特·道格特 / 大卫·西尔弗曼','约翰·古德曼 / 比利·克里斯托 / 玛丽·吉布斯',6,NULL,4,2001,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/ec0fb654-6d9c-4b6f-a9ca-131a28993be6.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/2ad4c21a-ed32-44e8-9f50-3bc946c63cb7.mp4',8.80,'合作方2','冒险','美国',2,0),(103,'玩具总动员','　小主人家境富裕，拥有一屋的玩具。其中他最爱的是牛仔玩偶胡迪，胡迪因此成为众玩具的“老大”。当小主人出门在外时，一屋的玩具自成世界，过着自己的生活。一天，小主人带回了一个新的玩意：太空战警巴斯光年。巴斯光年长相新奇，功能先进，令小主人爱不释手，威胁到了胡迪的地位。胡迪千方百计要赶走巴斯，一不小心二人一起掉出了房间窗口外，邻居的恶狗在狂吠，邻居的小孩是一个玩具虐待狂，胡迪巴斯能不能化敌为友，消灾解难？',' 约翰·拉塞特',' 汤姆·汉克斯 / 蒂姆·艾伦 / 唐·里克斯 / 吉姆·法尼',8,NULL,4,1995,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/1a11eba3-b2db-499d-a721-09e006569e06.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/d330984a-9e52-4c34-b03a-d113b1410f52.mp4',8.60,'合作方2','动画','美国',2,0),(104,'功夫熊猫','首度以人见人爱的大熊猫和中国功夫作为故事主线，《功夫熊猫》定于6月全球上映，届时配合举世瞩目的2008年北京奥运，加上武术首度被列为奥运特设项目，相信定必在全世界掀起势不可挡的中国功夫热潮，电影有望打破纪录，勇夺全球动画票房金牌！\n　　梦工厂对这部重头戏非常重视，除了出动《怪物史瑞克》、《马达加斯加》班底精心构思故事、设计角色，钻研最先进的电脑特技外，更请来最星光熠熠的声演阵容，包括搞笑巨星杰克·布莱克( Jack Black )声演熊猫阿宝、金像影帝达斯汀·霍夫曼( Dustin Hoffman )声演施福大师、成龙大哥声演灵猴、性感巨星安吉丽娜·朱丽( Angelina Jolie )声演飞虎女、《霹雳天使》华裔红星刘玉玲( Lucy Liu )声演毒蛇，如此强劲卡士绝对前所未见！\n　　梦工厂CEO杰弗瑞·卡森伯格( Jeffrey Katzenberg...',' 马克·奥斯本 / 约翰·斯蒂文森',' 杰克·布莱克 / 达斯汀·霍夫曼 / 安吉丽娜·朱莉 ',8,NULL,4,2008,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/ba44b4f3-2868-4a4e-b4b3-6cbdb7064616.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/6320763b-25be-4a91-9798-bb116cf37898.mp4',8.20,'合作方2','动画','美国',2,0),(105,'疯狂动物城','故事发生在一个所有哺乳类动物和谐共存的美好世界中，兔子朱迪（金妮弗·古德温 Ginnifer Goodwin 配音）从小就梦想着能够成为一名惩恶扬善的刑警，凭借着智慧和努力，朱迪成功的从警校中毕业进入了疯狂动物城警察局，殊不知这里是大型肉食类动物的领地，作为第一只，也是唯一的小型食草类动物，朱迪会遇到怎样的故事呢？\n　　近日里，城中接连发生动物失踪案件，就在全部警员都致力于调查案件真相之时，朱迪却被局长（伊德瑞斯·艾尔巴 Idris Elba 配音）发配成为了一名无足轻重的交警。某日，正在执勤的兔子遇见了名为尼克（杰森·贝特曼 Jason Bateman 配音）的狐狸，两人不打不相识，之后又误打误撞的接受了寻找失踪的水獭先生的任务，如果不能在两天之内找到水獭先生，朱迪就必须自愿离开警局。朱迪找到了尼克，两人联手揭露了一个隐藏在疯狂动物城之中的惊天秘密。',' 拜伦·霍华德 / 瑞奇·摩尔',' 金妮弗·古德温 / 杰森·贝特曼 / 伊德瑞斯·艾尔巴 / 珍妮·斯蕾特 ',8,NULL,4,2016,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/f413f8dc-257d-4cb1-8142-d60b11d51638.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/d75dd0c3-f70b-4194-bd45-cb077c5ee6e9.mp4',9.20,'合作方2','动画','美国',2,0),(106,'喜剧之王','尹天仇（周星驰 饰）一直醉心戏剧，想成为一名演员，平时除了做跑龙套以外，还会在街坊福利会里开设演员训练班。此时舞小姐柳飘飘在妈妈桑的带领下来到这里要求学做戏，原来柳飘飘有一段非常不愉快的经历，在尹天仇对她指导的过程中，柳飘飘对尹天仇渐生情愫，同时她也成为了夜总会里当红的小姐。尹天仇受到了极多白眼之后，终于得到了大明星鹃姐（莫文蔚 饰）的赏识，提携他担演新戏中的男主角，但没想到突然把他的角色换掉了，令他失望不已。在片场当场务的卧底警员（吴孟达 饰）身份被识穿，尹天仇阴差阳错的帮忙破了案。之后尹天仇继续活跃在街坊福利会的演员训练班里。',' 周星驰 / 李力持',' 周星驰 / 张柏芝 / 莫文蔚 / 吴孟达 / 林子善',2,NULL,2,1999,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/856e3577-f524-42fb-85dd-62c2859ab3a5.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/e57a0baf-4de8-4180-b6d2-cdecda78d2ec.mp4',8.80,'合作方1','喜剧','中国香港',1,0),(107,'逃学威龙','周星星（周星驰 饰）是飞虎队队长，奉命以卧底的身份到圣育强中学寻找警司于参观时被窃的配枪。周星星就算百般无奈还是接受了任务。他很快适应了学校的生活，功夫高强的他也受到了学校众多学生的拥戴，周星星也顺势调查失枪案件。警队的另一位卧底曹达华（吴孟达 饰）也参与了这个案件，最后也与同学一起合力，帮助周星星破获一踪大型军火贩卖案件。',' 陈嘉上',' 周星驰 / 张敏 / 吴孟达 / 张耀扬 / 黄一山',2,NULL,2,1991,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/1f020d40-8a4f-4a59-b8f9-cdf43fde5724.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/c5a96f36-c85b-4fa9-b6d2-11709aa89722.mp4',8.20,'合作方1','喜剧','中国香港',1,0),(108,'哈尔的移动城堡','　继母因无力负担生活，将苏菲和她的两个妹妹都送到了制帽店去当学徒。两个妹妹很快先后就离开了制帽店去追寻各自的梦想，只有苏菲坚持了下来。一天，小镇旁边来了一座移动堡垒，传说堡垒的主人哈尔专吸取年青姑娘的灵魂，所以小镇的姑娘都不敢靠近。\n　　一个恶毒的巫婆为了报复苏菲与哈尔见面，用巫术把她变成了一个80岁的老太婆，而且苏菲还不能对别人说出自己身中的巫术。无奈，苏菲决定独自一人逃离小镇。天黑了，虚弱的苏菲没走多远，来到了移动城堡。心想自己已经是老太婆了，苏菲壮着胆子走进了城堡。不想，遇到了和她遭遇相同的火焰魔。两人约定彼此帮助对方打破各自的咒语…… ',' 宫崎骏',' 倍赏千惠子 / 木村拓哉 / 美轮明宏 / 我修院达也',8,NULL,5,2004,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/66e11180-f4ec-4075-b895-2c74c0f788db.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/d162d2ba-fe40-46ae-8578-d6f21d9c6898.mp4',9.10,'合作方2','动画','日本',2,0),(109,' 僵尸先生','富贵乡绅任发（黄虾 饰）先父当年威逼利诱求得一块风水宝地，经风水先生指点，其父下葬二十年后起坟迁葬，以利子孙。然九叔（林正英 饰）察看墓穴得知，当年风水先生与任家私怨在身，在墓穴中做下手脚，二十年后任老太爷尸体已生恶变。九叔提议就地火化，在任老爷请求下才将尸骨移往义庄。虽经小心看护，但任老太爷仍化作僵尸，将其子任发杀害。\n　　九叔断定任老太爷和任发的僵尸将再次出现，于是命令徒弟秋生（钱小豪 饰）和文才（许冠英 饰）小心应付……',' 刘观伟','林正英 / 许冠英 / 钱小豪 / 李赛凤 / 楼南光',2,NULL,2,1985,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/9f23cd67-d01f-4ed1-8cdb-5598b6ddda8c.webp','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/fb62140b-8e8f-4c04-92a5-680b5711672c.mp4',8.50,'合作方1','喜剧','中国香港',1,0),(110,' 僵尸先生','一眉道人（林正英 饰）修为高强，擅长茅山道术，和徒弟阿豪（钱小豪 饰）住在一个小镇上；他养了一只清朝的小僵尸，小僵尸经常帮他和阿豪办事。一天，一眉道人被邻镇的人邀请去捉鬼，因为邻镇瘟疫蔓延，不时有僵尸出没。一眉道人带上阿豪和小僵尸出发了。\n　　在邻镇一眉道人他们遇上了一群修女，阿豪弄出不少笑话。一眉道人发现邻镇的引用水源都被尸毒污染，不能饮用，于是和阿豪一起寻找水源。他在教堂的地下室发现了僵尸的痕迹，原来此处本来放着一具西洋僵尸，邻镇乡公所的所长意外令西洋僵尸复活了。一场精彩的中国法术对付西洋僵尸的好戏上演了。','林正英',' 林正英 / 钱小豪 / 吕方 / 吴君如 / 楼南光',1,NULL,2,1989,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/d29d3267-4c41-46ca-a39e-ce638ae865c4.webp','',8.00,'合作方1','动作','中国香港',1,0),(111,' 新僵尸先生','善良的道长林正英（林正英 饰）开设祭坛，供奉那些被母亲堕胎以致肉体毁灭无法投胎的灵婴。祭坛中的灵婴大多天真可爱，但有三个因三番五次被堕胎，戾气十足，邪恶无比。道长命徒儿秋生（钱小豪 饰）和文才（许冠英 饰）将婴灵的偶人送至师妹蔗姑（吴君如 饰）处供养，却不慎将尚未修炼完毕的邪恶灵婴放走，附在正英旧情人莲妹（关秀媚 饰）的身上。\n　　莲妹嫁给某军阀，军阀为怪病困扰，请来正英师徒。正英检查军阀家墓穴得知，军阀父亲已幻化成僵尸，尸毒为害子嗣。另一方面，正英偶然发现邪婴出现于帅府，知其中有变，遂急忙找来……',' 刘观伟',' 钱小豪 / 林正英 / 许冠英 / 关秀媚 / 谭凯欣',7,NULL,2,1992,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/e17b2670-d6f3-4721-9b5a-abab6d89cee6.webp','',8.00,'合作方1','恐怖','中国香港',1,0),(112,'驱魔警察','重案组警察在追踪一起贩毒案时遭遇奇怪事件，运毒女子表情呆板、蛮力过人，七八个警察也不能阻止她的前进，最终一辆失控的卡车将该女子撞倒。经调查，警方发现该女子是东平洲三婆的女儿，因此要求三婆前来录口供。为了照顾三婆年迈的身体，在东平洲当警察的丰叔（林正英 饰）前来配合警方调查。丰叔是一名法术高强的警察，他在看过尸体后发现其中有所古怪，进而怀疑有人利用行尸运毒。丰叔的老搭档（午马 饰）情知案件严重，因此拜托丰叔调查。与丰叔配合的是两个不着调的小警察（林俊贤、苗侨伟 饰），他们看中丰叔的侄女（王美华 饰），因此与古板的丰叔闹出不少笑话。随着调查的深入，隐藏在幕后的邪教贩毒组织渐渐浮出水面……','董玮',' 林正英 / 苗侨伟 / 林俊贤 / 王美华 / 西协美智子',1,NULL,2,1990,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/44bde8ab-6347-41e2-a24e-60ac8f251d73.webp','',7.90,'合作方1','动作','中国香港',1,0),(113,'回魂夜','重案组警察在追踪一起贩毒案时遭遇奇怪事件，运毒女子表情呆板、蛮力过人，七八个警察也不能阻止她的前进，最终一辆失控的卡车将该女子撞倒。经调查，警方发现该女子是东平洲三婆的女儿，因此要求三婆前来录口供。为了照顾三婆年迈的身体，在东平洲当警察的丰叔（林正英 饰）前来配合警方调查。丰叔是一名法术高强的警察，他在看过尸体后发现其中有所古怪，进而怀疑有人利用行尸运毒。丰叔的老搭档（午马 饰）情知案件严重，因此拜托丰叔调查。与丰叔配合的是两个不着调的小警察（林俊贤、苗侨伟 饰），他们看中丰叔的侄女（王美华 饰），因此与古板的丰叔闹出不少笑话。随着调查的深入，隐藏在幕后的邪教贩毒组织渐渐浮出水面……','刘镇伟',' 周星驰 / 莫文蔚 / 梁家仁 / 黄一飞 / 李力持',7,NULL,2,1995,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/29e4b6b0-2e8f-4b82-95b3-49cc2f2fe114.webp','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/c803a940-4ed8-4edf-bd72-cb62af082da4.mp4',8.10,'合作方1','恐怖','中国香港',1,0),(114,'武状元苏乞儿','广州提督之子苏灿（周星驰 饰）在考取武状元时，被人设计陷害沦为乞丐。因为丐帮四大长老杀了自己的教主，入主朝廷的天理教太乙真人四处迫害丐帮，加上丐帮帮主阵亡令打狗棒法失传，丐帮一时四分五裂群龙无首。在心仪苏灿的如霜（张敏 饰）的暗中帮助下，传功长老选中苏灿为丐帮接班人，传以打狗律 法要诀。苏灿学艺成功后，成为新任帮主，开始团结各地丐帮会员自强，共同奋力对抗天理教。太乙真人（徐少强 饰）欲拥兵自立，预谋在皇帝狩猎之时下手行刺，不料消息走露传到苏灿耳中。',' 陈嘉上',' 周星驰 / 张敏 / 吴孟达 / 徐少强 / 林威',1,NULL,2,1992,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/883d50aa-7731-4a6e-abb2-299a919787d9.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/a5f621ed-bdba-4406-aa63-7dea054566e9.mp4',8.20,'合作方1','动作','中国香港',1,0),(115,'天空之城','　　古老帝国拉普达是一座漂浮在空中的巨大的机器岛，传说那里已经无人居住，蕴藏着巨大的财富。因此，无论军方还是海盗，都在找寻着这座传说中的飞行岛。\n　　矿工巴鲁这天偶遇拉普达继承人希达，两人一见如故。因为希达身上有找寻拉普达帝国的重要物件飞行石，军方和海盗两帮人马都在追杀希达。巴鲁带着希达一起逃亡，最终都没有逃出军方的手中，希达被军队掳走了。\n　　为救朋友，只能选择与海盗合作。巴鲁与海盗成功救出了希达，同时，他们也发现了军方的邪恶计划。为了阻止军方邪恶计划的实施，他们和海盗一起踏上了寻找拉普达之旅。 ','宫崎骏','田中真弓 / 横泽启子 / 初井言荣 / 寺田农 ',8,NULL,5,1986,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/749074ca-dd5c-426c-a826-6d9f98b23922.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/cc7d3829-cbbf-4cf1-adf3-5f2347a24667.mp4',9.20,'合作方2','动画','日本',2,0),(116,'怪兽大学','自幼憧憬惊吓专员职业的大眼仔麦克·华斯基（比利·克里斯托 Billy Crystal 配音），终于如愿考入曾走出过无数传奇人物的怪兽大学惊吓学院。对于这个相貌讨喜、丝毫没有任何恐怖气场的小怪物来说，死啃书本似乎是实现梦想的唯一途径。与之相对，系出惊吓名门的同学毛怪詹姆士·苏利文（约翰·古德曼 John Goodman 配音）天生是周围同学关注的焦点，完全一副什么都无所谓的浪荡公子哥做派。倒霉的是这两个脾气完全不合的家伙惹到了极其严格的院长迪安·哈德斯克莱博（海伦·米伦 Helen Mirren 配音），结果在期中考试时被三振出局，驱逐出惊吓学院。不甘失败的大眼仔抓住一线机会，集结团队报名参加兄弟会举办的惊吓游戏，只要获胜的话便有机会重返惊吓学院。而在高手云集的赛场上，大眼仔与毛怪即将迎接前所未有的挑战……\n　　本片为皮克斯动画片《怪兽电力公司》的前传。','丹·斯坎隆',' 比利·克里斯托 / 约翰·古德曼 / 史蒂夫·布西密 ',8,NULL,4,2013,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/0aa47519-396d-4be3-bf24-c8df0184e88e.webp','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/f2c49cb4-3a82-46c8-96bc-bab0cb6ba86f.mp4',8.30,'合作方2','动画','美国',2,0),(117,'神偷奶爸','超级坏蛋格鲁（史蒂夫·卡瑞尔 Steve Carell 配音）在听说埃及金字塔被盗的新闻后不满市面上新贼辈出，决定在纳法利欧博士（拉塞尔·布兰德 Russell Brand 配音）的帮助下建造火箭升空盗取月亮。在向坏蛋银行贷款的过程中，格鲁盗取的收缩射线枪被新贼维克托（杰森·席格尔 Jason Segel 配音）抢走。为了夺回收缩射线枪，格鲁决定领养三位孤儿——玛戈（米兰达·卡斯格拉夫 Miranda Cosgrove 配音）、伊迪丝（达娜·盖伊 Dana Gaier 配音）和阿格蕾丝（埃尔希·费舍 Elsie Fisher 配音），利用她们进入维克托的城堡兜售饼干的机会实施偷盗，计划成功后再偷偷处理掉三个小孩。然而在平凡的日常相处中，格鲁却发现自己越来越离不开这三个小鬼，但这样的感情用事却将严重影响周密的盗月计划……','皮埃尔·柯芬',' 史蒂夫·卡瑞尔 / 杰森·席格尔 / 拉塞尔·布兰德',2,NULL,4,2010,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/dd062076-96ba-407f-a82f-bd5b6a6c9334.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/7651304a-de44-4c3a-a2de-01b7527adae0.mp4',8.70,'合作方2','喜剧','美国',2,0),(118,'投名状','清末战火连绵民不聊生，大哥（李连杰 饰）被同僚出卖，所带军队无一生还。因为装死而活下来的大哥遇见了离家出走的莲生（徐静蕾 饰），二人一夜取暖后，莲生不告而别。大哥在街道上被三弟（金城武 饰）发现并带回村，发现竟是二虎（刘德华 饰）的妻子。被贫穷饥饿所折磨的农民在憨厚的二虎与忠诚的三弟的带领下，劫抢官银，导致官府半夜报复。大哥乘机鼓动大家参加军队赚来军饷粮食，三人纳投名状结兄弟义，浩浩荡荡地带着一百零八人出发从军。这支兄弟军不要命的拼劲，拿下不少胜仗。只是爬得越高，大哥的野心越大，二虎与三弟再也无法管束，分歧渐生；而大哥与莲生的感情被三弟发现，三弟误以为莲生是兄弟反目的原因，想借杀大嫂来解救二虎。面对朝廷的欺诈、官府的黑暗、野心的膨胀，曾经纳过投名状的三兄弟最终自相残杀…… ',' 陈可辛',' 李连杰 / 金城武 / 刘德华 / 徐静蕾 / 郭晓东',1,NULL,1,2007,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/4f64da2f-919b-445d-86d1-847adfe190fc.png','',7.80,'合作方1','动作','内地',1,0),(119,'流浪地球','　近未来，科学家们发现太阳急速衰老膨胀，短时间内包括地球在内的整个太阳系都将被太阳所吞没。为了自救，人类提出一个名为“流浪地球”的大胆计划，即倾全球之力在地球表面建造上万座发动机和转向发动机，推动地球离开太阳系，用2500年的时间奔往另外一个栖息之地。中国航天员刘培强（吴京 饰）在儿子刘启四岁那年前往国际空间站，和国际同侪肩负起领航者的重任。转眼刘启（屈楚萧 饰）长大，他带着妹妹朵朵（赵今麦 饰）偷偷跑到地表，偷开外公韩子昂（吴孟达 饰）的运输车，结果不仅遭到逮捕，还遭遇了全球发动机停摆的事件。为了修好发动机，阻止地球坠入木星，全球开始展开饱和式营救，连刘启他们的车也被强征加入。在与时间赛跑的过程中，无数的人前仆后继，奋不顾身，只为延续百代子孙生存的希望……\n　　本片根据刘慈欣的同名小说改编。',' 郭帆','吴京 / 屈楚萧 / 李光洁 / 吴孟达 / 赵今麦',4,NULL,1,2009,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/9f4a6d43-b9bd-4364-bfe0-bff73edbee52.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/bada469f-c954-426e-ae68-f18452954b58.mp4',7.90,'合作方1','科幻','内地',1,0),(120,'流浪地球2','在并不遥远的未来，太阳急速衰老与膨胀，再过几百年整个太阳系将被它吞噬毁灭。为了应对这场史无前例的危机，地球各国放下芥蒂，成立联合政府，试图寻找人类存续的出路。通过摸索与考量，最终推着地球逃出太阳系的“移山计划”获得压倒性胜利。人们着手建造上万台巨大的行星发动机，带着地球踏上漫漫征程。满腔赤诚的刘培强（吴京 饰）和韩朵朵（王智 饰）历经层层考验成为航天员大队的一员，并由此相知相恋。但是漫漫征途的前方，仿佛有一股神秘的力量不断破坏者人类的自救计划。看似渺小的刘培强、量子科学家图恒宇（刘德华 饰）、联合政府中国代表周喆直（李雪健 饰）以及无数平凡的地球人，构成了这项伟大计划的重要一环……\n　　本片根据刘慈欣同名科幻小说改编。',' 郭帆',' 吴京 / 刘德华 / 李雪健 / 沙溢 / 宁理',4,9.50,1,2023,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/35fd3ea4-dc90-4344-924d-0878b69c5d80.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/31c0442f-5d6d-4902-9222-53db02515dda.mp4',8.30,'合作方1','科幻','内地',1,3),(121,'杀破狼2','倒卖人体器官集团的主脑洪文刚（古天乐 饰）罹患严重心脏病，为了活命他甚至计划摘取亲弟弟洪文标（恭硕良 饰）的心。为了完成卧底工作不惜身染毒瘾的志杰（吴京 饰）随老大去码头劫持试图逃跑的洪文标，他的上司见叔叔陈国华（任达华 饰）接到线报后也率队赶往现场，三方随即展开了激烈 的交火。侥幸逃生的志杰被送到泰国一所监狱，而掌控这里的狱头（张晋 饰）则与洪文刚有着千丝万缕的联系。女儿罹患血癌的狱警阿猜（托尼•贾 饰）对志杰的真实身份生出许多疑惑，而之后他无意中发现了监狱里的可怕秘密。\n　　为了营救侄子，陈国华不远万里追到泰国。而洪文刚仍在做着垂死挣扎，他最终陷入癫狂……',' 郑保瑞',' 吴京 / 托尼·贾 / 张晋 / 任达华 / 卢惠光',1,NULL,2,2015,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/60572f0c-43e2-4b8d-b91b-995c8a25e2b0.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/02441696-23dd-4b47-a38d-5bd6425144f1.mp4',7.50,'合作方1','动作','中国香港',1,0),(122,'战狼2','　由于一怒杀害了强拆牺牲战友房子的恶霸，屡立功勋的冷锋（吴京 饰）受到军事法庭的判决。在押期间，亲密爱人龙小云壮烈牺牲。出狱后，冷锋辗转来到非洲，他辗转各地，只为寻找杀害小云的凶手。在此期间，冷锋逗留的国家发生叛乱，叛徒红巾军大开杀戒，血流成河。中国派出海军执行撤侨任务，期间冷锋得知有一位陈博士被困在五十五公里外的医院，而叛军则试图抓住这位博士。而从另一位华侨（于谦 饰）口中得知，杀害小云的凶手正待在这个国家。\n　　在无法得到海军支援的情况下，冷锋只身闯入硝烟四起的战场。不屈不挠的战狼，与冷酷无情的敌人展开悬殊之战……',' 吴京',' 吴京 / 弗兰克·格里罗 / 吴刚 / 张翰 / 卢靖姗',1,NULL,1,2017,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/a45bf9c1-c89e-4200-8185-eb5f430cf7f2.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/b7fbc318-8ee8-4c1c-a804-17f62985bdfb.mp4',7.10,'合作方1','动作','内地',1,0),(123,'湄公河行动','　金三角湄公河上，一处被称为“鬼门关”的河段，两艘来自中国的商船遭到不明身份之人的枪击袭击。未过多久，泰国军方召开新闻发布会，指责中国商船贩卖毒品。虽然发布会宣称船员全部逃亡，但是十三具遭受残忍杀害的中国船员尸体很快被人发现。这起胆大妄为的案件令中国警方大为震惊，云南省缉毒总队队长高刚（张涵予 饰）受命带特别行动小组前往泰国，并与情报员方新武（彭于晏 饰）合作接洽。根据现有资料显示，这件案子由盘踞在金三角的大毒枭糯卡所为。糯卡贪婪残忍，胆大包天，是湄公河流域上一颗惊扰运输安全的毒瘤。为了将这个恶棍绳之于法，中国、老挝、缅甸开展了三国联合巡逻，集中对糯卡的制毒窝点进行扫荡。而高刚等人也深入最危险境地，与丧失人性的贩毒分子进行惨烈对决……\n　　本片根据真实事件改编。',' 林超贤',' 张涵予 / 彭于晏 / 孙淳 / 陈宝国 / 冯文娟',5,NULL,1,2016,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/29349282-8896-4447-b8a0-0f17c06a77c7.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/78155f8e-f271-4036-a89f-358039dfa1f5.mp4',8.00,'合作方1','犯罪','内地',1,0),(124,'邪不压正','　七七事变前夕，华裔青年小亨德勒（彭于晏 饰）从美国远赴重洋，回到阔别十数年之久的北平从医。然而他真正的名字叫李天然，十三岁那年曾亲眼目睹师父一家遭师兄朱潜龙（廖凡 饰）和日本人根本一郎（泽田谦也 饰）灭门。侥幸逃生的天然被美国人亨德勒医生送往大洋彼岸，接受了极其严苛的训练，而今他怀着绝密的任务踏上故土。亨德勒父子租住神秘男子蓝青峰（姜文 饰）的宅子，蓝是当年辛亥革命的参与者，他与现为警察局长的朱潜龙过从甚密，却又以杀死李天然为筹码，暗中怂恿朱除掉根本一郎。复仇心切的李天然寻找到了仇人，而亨德勒医生则全力阻止养子冒险。在这一过程中，交际花唐凤仪（许晴 饰）与裁缝关巧红（周韵 饰）也卷入了男人的勾心斗角的漩涡里。直到七七事变爆发，所有的矛盾迎来了决断的时刻……\n　　本片根据张北海的小说《侠隐》改编。','姜文',' 彭于晏 / 廖凡 / 姜文 / 周韵 / 许晴',15,NULL,1,2018,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/8f167092-dbad-4b56-8f23-988861d536d5.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/551d7262-7718-42d7-bc16-502257b67e0e.mp4',7.00,'合作方1','剧情','内地',1,0),(125,'惊天魔盗团','　不夜赌城拉斯维加斯，豪华的表演大厅内正在进行一场前所未有的魔术表演，由丹尼尔·阿特拉斯（杰西·艾森伯格 Jesse Eisenberg 饰）、亨莉·里维斯（艾拉·菲舍尔 Isla Fisher 饰）、杰克·怀尔德（戴夫·弗兰科 Dave Franco 饰）和梅里特·麦克金尼（伍迪·哈里森 Woody Harrelson 饰）四位魔术师组成的“四骑士”配合天衣无缝，在众目睽睽之下偷来了某法国银行金库内350万欧元纸币，此举在现场至全世界引起轰动。FBI探员罗德（马克·鲁夫洛 Mark Ruffalo 饰）和国际刑警埃尔玛·德雷（梅拉尼·罗兰 Mélanie Laurent 饰）奉命对四人展开调查，却一无所获。无奈之下，他们只得求助于极具名气的揭露魔术师布莱德利（摩根·弗里曼 Morgan Freeman 饰）。\n　　魔术师、盗贼、FBI探员，光影交错下最精...','路易斯·莱特里尔',' 杰西·艾森伯格 / 艾拉·菲舍尔 / 伍迪·哈里森 ',10,NULL,4,2013,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/f1cd2eb4-67bf-41e5-9412-27ef942b4d64.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/a1dea234-517d-4ccd-97a1-c408208beea3.mp4',7.80,'合作方2','悬疑','美国',2,0),(126,'速度与激情7','　经历了紧张刺激的伦敦大战，多米尼克·托雷托（范·迪塞尔 Vin Diesel 饰）和他的伙伴们重新回归平静的生活，但是江湖的恩恩怨怨却决不允许他们轻易抽身而去。棘手的死对头欧文·肖瘫在医院，不得动弹，他的哥哥戴克·肖（杰森·斯坦森 Jason Stantham 饰）则发誓要为弟弟复仇。戴克曾是英国特种部队的王牌杀手，不仅身怀绝技，而且心狠手辣。他干掉了远在东京的韩，还几乎把探长卢克·霍布斯（道恩·强森 Dwayne Johnson 饰）送到另一个世界，甚至多米尼克那世外桃源般的家也被对方炸毁。\n　　复仇的利刃已经架在脖子上，多米尼克再也没有选择，他找到长久以来最为信赖的团队，与来势汹汹的戴克展开生死对决……','温子仁',' 范·迪塞尔 / 保罗·沃克 / 杰森·斯坦森',1,NULL,4,2015,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/07a809ae-30fa-4c8e-ace4-88931729ff70.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/694c01a1-d846-4c96-b041-32446d5633ee.mp4',8.40,'合作方2','动作','美国',2,0),(127,'战狼','在南疆围捕贩毒分子的行动中，特种部队狙击手冷锋（吴京 饰）公然违抗上级的命令，开枪射杀伤害了战友的暴徒武吉（周晓鸥 饰）。这一行动令冷锋遭到军方禁闭甚至强制退伍的处罚，不过各特种部队精英组成超级特种部队战狼中队的中队长龙小云（余男 饰），却十分欣赏这个敢作敢为且业务过硬的血性男儿，于是将其召入自己的麾下。在新近的一次演习中，冷锋凭借冷静的判断力从老首长处拔得一城，并且成功击退了突然出现的狼群。谁知在毫无准备的情况下，战狼遭到了一伙荷枪实弹分子的袭击。原来武吉的哥哥敏登（倪大红 饰）是一个冷酷无情的国际通缉犯，他手下豢养了一大批身怀绝技的雇佣兵。\n　　为了给弟弟报仇，敏登派出雇佣兵千里迢迢奔着冷锋而来……','吴京',' 吴京 / 余男 / 斯科特·阿金斯 / 李凯文 / 倪大红',1,NULL,1,2015,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/e480ca69-5638-4171-b258-88b195748ccc.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/59e2e9cc-3e74-4373-8a59-4716a8d82cad.mp4',7.00,'合作方1','动作','内地',1,0),(128,'西游记之大圣归来 ','五百年前，由石猴变化而成的齐天大圣孙悟空（张磊 配音）大闹天宫，最终被如来佛祖镇在了五行山下。此去经年，长安城内突然遭到山妖洗劫，童男童女哭声连连，命悬一线。危机时刻，自幼被行脚僧法明（吴文伦 配音）抚养长大的江流儿（林子杰 配音）救下了一个小女孩，结果反遭山妖追杀。经过一番追逐，江流儿无意中解除了孙悟空的封印，齐天大圣自然好好地将山妖教训了一番。因为封印未解开，悟空不得不护送江流儿和小女孩回长安，一路上又遭遇了猪八戒（刘九容 配音）和白龙马。\n　　与此同时，妖王（童自荣 配音）绝不甘心失败，他躲在暗中，等待着给孙悟空一行致命一击的良机……','田晓鹏',' 张磊 / 林子杰 / 吴文伦 / 童自荣 / 刘九容',8,NULL,1,2015,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/379de528-59fb-4d40-aa50-5bcff82f563d.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/0ae8a5a0-ece6-4df3-9ac6-705a071946aa.mp4',8.30,'合作方1','动画','内地',1,0),(129,'哪吒之魔童降世','天地灵气孕育出一颗能量巨大的混元珠，元始天尊将混元珠提炼成灵珠和魔丸，灵珠投胎为人，助周伐纣时可堪大用；而魔丸则会诞出魔王，为祸人间。元始天尊启动了天劫咒语，3年后天雷将会降临，摧毁魔丸。太乙受命将灵珠托生于陈塘关李靖家的儿子哪吒身上。然而阴差阳错，灵珠和魔丸竟然被掉包。本应是灵珠英雄的哪吒却成了混世大魔王。调皮捣蛋顽劣不堪的哪吒却徒有一颗做英雄的心。然而面对众人对魔丸的误解和即将来临的天雷的降临，哪吒是否命中注定会立地成魔？他将何去何从？',' 饺子','吕艳婷 / 囧森瑟夫 / 瀚墨 / 陈浩 / 绿绮',8,NULL,1,2019,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/5f1bb9af-d2e6-45c4-a32c-dc9997d2d14c.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/d633b41a-6dbb-4e6b-ab16-e96f6b325749.mp4',8.40,'合作方1','动画','内地',1,0),(130,'哪吒之魔童闹海','　天劫之后，哪吒、敖丙的灵魂虽保住了，但肉身很快会魂飞魄散。太乙真人打算用七色宝莲给二人重塑肉身。但是在重塑肉身的过程中却遇到重重困难，哪吒、敖丙的命运将走向何方？','饺子',' 吕艳婷 / 囧森瑟夫 / 瀚墨 / 陈浩 / 绿绮',8,NULL,1,2025,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/31f1f37c-780f-4ac6-b070-2514182312a6.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/067e872a-ed8d-4379-ad8b-6f075ce9e5fa.mp4',8.50,'合作方1','动画','内地',1,0),(131,'熊出没之年货','一年一度的春节即将到来，人们都陷入了一片欢快的节庆气氛之中。孤身一人在外的光头强（谭笑 配音）也想回家过年，只是李老板（张伟 配音）还拖欠着他的工资，光头强还期盼着能够用这笔钱给在老家的父母置办一点年货。最终，光头强找到了一份护林员的工作，和动物们一起保护森林的安全。\n　　可是，李老板似乎是诚心要给光头强找麻烦，他派出了伐木机器人来到光头强守护的树林里大肆开采。为了履行自己的职责，光头强和熊大（张伟 配音）、熊二（张秉君 配音）、毛毛（孙尧东 配音）、涂涂（万丹青 配音）等可爱的动物们一起和李老板抗争到底。',' 丁亮 / 刘富源 / 林永长',' 张秉君 / 万丹青 / 张伟 / 谭笑 / 孙尧东',8,NULL,1,2014,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/9bda5078-52c8-48b0-8613-a1413bfc58ff.png','',8.70,'合作方1','动画','内地',1,0),(132,'熊出没之过年','　春节将至，外出工作的人都归心似箭，匆匆赶回家中和亲人团聚。光头强（谭笑 配音）因为没钱买回家的车票，只能替李老板（张伟 配音）砍树来赚取路费。熊大（张伟 配音）和熊二（张秉君 配音）得知他们赖以生存的家园又要遭到光头强的破坏，于是组织了一干动物们，在光头强砍树的机器上做 了手脚，机器坏了，光头强砍树的计划自然泡了汤。\n　　无法砍树，拿不到工钱，这也就意味着光头强可能今年没办法回家过年了。得知此事，熊大和熊二动了恻隐之心，尽管光头强和他们平日里斗智斗勇，是一对冤家，但两头熊还是决定在这个节骨眼上帮助他。它们将坏掉的伐木机改装成为了汽车，打晕了光头强想要送他回家，由此引发了一连串的笑话。','丁亮',' 张秉君 / 张伟 / 辛媛 / 万丹青 / 谭笑',8,NULL,1,2013,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/3ba6ce37-d474-4604-94a5-b465fa4f64dc.png','',8.90,'合作方1','动画','内地',1,0),(133,'熊出没之雪岭熊风','终年被白雪覆盖的白熊山，可爱调皮的熊大和熊二出生在这里。伐木工整齐有力的号子响彻森林，当卡车满载原木离去的时候，熊大和熊二则与他们宿命中的敌人——少年光头强相遇。三个小家伙互相追逐的时候，熊二不小心掉入树洞，随后来到一个五彩斑斓的神秘世界。在碧蓝剔透的湖中央，熊二见到了妈妈故事中的大白熊。转眼时间来到了现代，对白熊念念不忘的熊二弄丢了朋友们过冬的口粮，为此遭到哥哥的痛骂。而就在此时，光头强带着三个行踪诡异的外地人来到森林，他们却无意中吵醒正在雪中休息的大白熊。\n　　混乱中，熊二和大白熊再度相逢，而一场意想不到的全新冒险也即将展开……','丁亮 / 刘富源',' 张伟 / 张秉君 / 谭笑 / 孟雨田 / 孙尧东',8,NULL,1,2015,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/74c7cfdb-005a-4c58-97e9-a683c89b0489.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/d850f606-0738-4f0e-aa2e-45584248fdb0.mp4',8.40,'合作方1','动画','内地',1,0),(134,'熊出没之夺宝熊兵','在一个电闪雷鸣、大雨瓢泼的夜晚，相貌凶恶的大马猴和二狗两个坏家伙驾驶汽车飞驰在森林中间的小路上，后座上放着一只他们极为看重神秘箱子。谁知半路突发意外，他们的车子被撞毁，箱子也飞到了森林中央。与此同时，光头强从李老板那里得到一套超先进的伐木工具，他冒着大雨赶赴林间作业，结果遭遇熊大和熊二的阻挠。两只熊抢走了工具箱，光头强急忙追上前去。混乱之中，工具箱和大马猴他们的搞混，被光头强阴差阳错带回家中。第二天一早，光头强突然发现家里多了个小女孩，原来这正是大马猴和二狗两人绑架而来的孩子。\n　　全不知情的光头强带着女孩外出，路上遭遇警察的追捕。混乱就此开始，小女孩的命运该如何呢？','丁亮 / 刘富源',' 张秉君 / 张伟 / 谭笑 / 陈光 / 孙尧东',8,NULL,1,2014,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/93e82dba-e364-458b-9d7b-5e6e03846a47.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/08d105e5-20a6-4096-86a8-ae8689e4b93e.mp4',8.20,'合作方1','动画','内地',1,0),(135,'战争之王','　本来美国移民尤瑞（尼古拉斯•凯奇 Nicolas Cage 饰）的家族生意是开饭馆。但是一个偶然的机会令他踏入了军火生意的大门，从此开始了贩卖武器的“职业生涯”。尤瑞遇事机智，胆大心细，这不仅让他成功俘获了美女埃娃的心，还使得他在地下军火生意中愈战愈勇。但是，不顺心的事情也随之而来：出现了生意上的死对头和一名老是盯着他的国际警察；弟弟染上毒瘾，并在一单生意交易中丧了命，而且，尽管他在竭力维护自己在家庭里的正义形象，但却掩盖不了真相。尤瑞开始反省自己生意的正义性，拷问自己的良心，但一切太迟，他已经众叛亲离……','安德鲁·尼科尔',' 尼古拉斯·凯奇 / 布里吉特·莫伊纳汉 / 杰瑞德·莱托 / 伊安·霍姆',5,NULL,4,2005,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/89e28b6f-9dcd-47cc-ac0a-179cabfae6b2.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/8377daa0-69ac-456f-97d8-e35b45317917.mp4',8.70,'合作方2','犯罪','美国',2,0),(136,'环太平洋','　本来美国移民尤瑞（尼古拉斯•凯奇 Nicolas Cage 饰）的家族生意是开饭馆。但是一个偶然的机会令他踏入了军火生意的大门，从此开始了贩卖武器的“职业生涯”。尤瑞遇事机智，胆大心细，这不仅让他成功俘获了美女埃娃的心，还使得他在地下军火生意中愈战愈勇。但是，不顺心的事情也随之而来：出现了生意上的死对头和一名老是盯着他的国际警察；弟弟染上毒瘾，并在一单生意交易中丧了命，而且，尽管他在竭力维护自己在家庭里的正义形象，但却掩盖不了真相。尤瑞开始反省自己生意的正义性，拷问自己的良心，但一切太迟，他已经众叛亲离……','吉尔莫·德尔·托罗',' 查理·汉纳姆 / 菊地凛子 / 伊德瑞斯·艾尔巴 / 查理·戴',4,NULL,4,2013,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/d3cc2e02-9a1f-4dfa-b760-de997a9597e2.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/920037f5-6d70-40a4-94fa-b2b845852f12.mp4',7.80,'合作方2','科幻','美国',2,2),(137,'哥斯拉','拥有幸福美满生活的大兵福德·布罗迪（亚伦·泰勒-约翰逊 Aaron Taylor-Johnson 饰），内心隐藏着一个挥之不去的阴影。15年前，他和父亲乔伊（布莱恩·科兰斯顿 Bryan Cranston 饰）、母亲桑德拉（朱丽叶·比诺什 Juliette Binoch e 饰）生活在日本。父母供职于一座大型核电站。就在福德的爸爸生日当天，一场突如其来的灾难摧毁了核电站，他的母亲在灾难中丧生，语焉不详的政府隐瞒真相，以防止核辐射的名义封锁了该地区。但是乔伊却从种种异状觉察到反常之处，十五年来他一直试图揭开当天的灾难之谜，终于发现这一切都是由一只如山一般巨大的怪兽所引起。\n　　怪兽哥斯拉从沉睡中苏醒，令人难以预测的灾难席卷而来…… ',' 加里斯·爱德华斯','亚伦·泰勒-约翰逊 / 卡梅隆·CJ·亚当斯 / 渡边谦',11,NULL,5,2014,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/589482ae-b2cc-4bdd-9f7a-02560eae768b.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/6a89eafc-4ca7-403d-b33f-3bb132bb332d.mp4',6.70,'合作方2','灾难','日本',2,0),(138,'我们的父辈第一季','　1941年，德军准备入侵苏联，德国男青年Wilhelm和他的弟弟Friedhelm响应希特勒的号召应征入伍，即将奔赴前线。女青年Charlotte立志为国家服务，成了一名女护士，也将前往战场救助伤员。女青年Greta美丽活泼，歌声动人，她希望有朝一日成为一名女歌星。她的情人是一个犹太人Viktor，他是一名裁缝的儿子。五人是最好的朋友，他们在启程的前夜载歌载舞，喝酒庆祝，约定圣诞节再相聚。\n　　分离之前，他们都是意气风发的年轻人；分离之后，他们的命运便和这场战争紧紧联系在一起。对于这一辈的德国人来说，这是他们的父辈、他们的母辈对于这场战争的记忆。','菲利普·卡德尔巴赫',' 沃尔克·布鲁赫 / 汤姆·希林 / 卡塔琳娜·舒特勒',9,NULL,11,2013,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/7611ed66-99e8-47da-8ead-ce136e8eaa22.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/90d4f9c2-960d-466d-923b-d3d7ec140149.mp4',9.60,'合作方2','战争','德国',2,0),(139,'我们的父辈第三季','　1941年，德军准备入侵苏联，德国男青年Wilhelm和他的弟弟Friedhelm响应希特勒的号召应征入伍，即将奔赴前线。女青年Charlotte立志为国家服务，成了一名女护士，也将前往战场救助伤员。女青年Greta美丽活泼，歌声动人，她希望有朝一日成为一名女歌星。她的情人是一个犹太人Viktor，他是一名裁缝的儿子。五人是最好的朋友，他们在启程的前夜载歌载舞，喝酒庆祝，约定圣诞节再相聚。\n　　分离之前，他们都是意气风发的年轻人；分离之后，他们的命运便和这场战争紧紧联系在一起。对于这一辈的德国人来说，这是他们的父辈、他们的母辈对于这场战争的记忆。','菲利普·卡德尔巴赫',' 沃尔克·布鲁赫 / 汤姆·希林 / 卡塔琳娜·舒特勒',9,NULL,11,2013,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/c008c8d5-76b5-42b8-ac81-c0a8209ccb3d.png','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/67b08a0c-3f7d-4b1b-9339-223940712ade.mp4',9.60,'合作方2','战争','德国',2,0),(146,'演员的诞生','这才是真正的老戏骨','Joyau','吴海涛，Joyau, dyian101',14,NULL,1,2025,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/1d871731-4dfb-4f87-b842-02401eaadbfd.jpg','',10.00,'合作方1','历史','内地',1,0),(147,'飞驰人生','曾经叱咤风云的拉力赛车手张驰（沈腾 饰），五年前因私自赛车而被禁赛。从天堂跌落谷底，张驰饱尝生活的艰辛。他忍辱负重，洗心革面，终于争取到了解禁的判决。在此之后，他重新找到亲如兄弟的领航员孙宇强（尹正 饰），决心共同冲击本年度的巴音布鲁克拉力赛。然而在此之前，张驰必须重考驾照，改装赛车，拉到赞助。每一步都充满艰难，他忍受着旁人的奚落嘲讽，忍受着现实的冰冷残酷，无论如何都不改变前进的目标。当他好不容易走到了赛场，还将面对禁赛这几年崛起的新秀林臻东（黄景瑜 饰）的挑战。\n　　张驰的时代是否就此远去……','沈腾',' 沈腾 / 黄景瑜 / 尹正 / 张本煜 / 尹昉 ',2,NULL,1,2019,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/ea2e640a-81e5-435d-8544-f8aa3d3459ac.webp','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/moviePoster/video/6f683fbe-3881-4d9b-985c-123fd850c986.mp4',6.80,'合作方1','喜剧','内地',1,0);
/*!40000 ALTER TABLE `movie` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `movie_actor`
--

DROP TABLE IF EXISTS `movie_actor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `movie_actor` (
  `id` int NOT NULL AUTO_INCREMENT,
  `actor` varchar(50) DEFAULT NULL COMMENT '演员名称',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户端演员推荐表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `movie_actor`
--

LOCK TABLES `movie_actor` WRITE;
/*!40000 ALTER TABLE `movie_actor` DISABLE KEYS */;
INSERT INTO `movie_actor` VALUES (1,'邓超'),(2,'段奕宏'),(3,'张译'),(4,'张丰毅'),(5,'王宝强'),(6,'葛优'),(7,'姜文');
/*!40000 ALTER TABLE `movie_actor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `movie_hall`
--

DROP TABLE IF EXISTS `movie_hall`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `movie_hall` (
  `id` int NOT NULL AUTO_INCREMENT,
  `address` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '地址信息，不能重复',
  `latitude` decimal(10,7) DEFAULT NULL COMMENT '纬度信息',
  `longitude` decimal(10,7) DEFAULT NULL COMMENT '经度信息',
  `city` varchar(10) DEFAULT NULL COMMENT '所在城市',
  `pic` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '图片',
  `status` tinyint DEFAULT NULL COMMENT '是否正常营业1正常0不正常',
  `box_number` int DEFAULT NULL COMMENT '该影厅的包厢数量',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `rent` decimal(10,3) DEFAULT NULL COMMENT '月租金',
  `admin_id` int DEFAULT NULL COMMENT '管理员的id,冗余字段',
  `admin_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '管理员的name,冗余字段',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_address` (`address`) USING BTREE COMMENT '地址信息的唯一性约束'
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='影厅信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `movie_hall`
--

LOCK TABLES `movie_hall` WRITE;
/*!40000 ALTER TABLE `movie_hall` DISABLE KEYS */;
INSERT INTO `movie_hall` VALUES (1,'江西省新余市新余火车站站前东路贝壳酒店二楼',27.8092150,114.9384960,'新余市','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/67e4bf92-d7fb-40ea-b436-cd50267f0fcc.jpg',1,6,'2025-01-24 10:48:00',19999.990,1,'孙悟空'),(2,'江西省南昌市南昌火车站前',27.8092150,114.9384960,'南昌市','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/cinema/%E7%94%9F%E6%88%90%E5%95%86%E5%9C%BA%E5%9B%BE%E7%89%87.png',1,6,'2025-03-21 16:04:03',19999.990,5,'David'),(3,'江西省赣州市赣州火车站',27.8092150,114.9384960,'赣州市','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/cinema/%E7%94%9F%E6%88%90%E5%95%86%E5%9C%BA%E5%9B%BE%E7%89%87001.png',1,6,'2025-03-21 16:54:21',19999.990,11,'喜羊羊'),(4,'江西省新余市新亚新二楼',27.8092150,114.9384960,'新余市','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/cinema/%E7%94%9F%E6%88%90%E5%95%86%E5%9C%BA%E5%9B%BE%E7%89%87002.png',1,6,'2025-04-18 02:25:32',19999.990,15,'光头强'),(5,'江西省新余市亨泰城四楼',27.8092150,114.9384960,'新余市','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/cinema/%E7%94%9F%E6%88%90%E5%95%86%E5%9C%BA%E5%9B%BE%E7%89%87003.png',1,6,'2025-04-19 01:46:22',19999.990,19,'东方求败'),(6,'江西省南昌市青山湖万达三楼',27.8092150,114.9384960,'南昌市','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/cinema/%E7%94%9F%E6%88%90%E5%95%86%E5%9C%BA%E5%9B%BE%E7%89%87004.png',0,6,NULL,19999.990,NULL,NULL),(7,'江苏省苏州市苏州梅友国际机场旁贝壳酒店三楼',27.8092150,114.9384960,'苏州市','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/cinema/%E7%94%9F%E6%88%90%E5%95%86%E5%9C%BA%E5%9B%BE%E7%89%87005.png',0,6,NULL,19999.990,NULL,NULL),(12,'江西省九江市浔阳区龙开河路安福商厦三楼',29.7177805,115.9855081,'九江市','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/cinema/%E7%94%9F%E6%88%90%E5%95%86%E5%9C%BA%E5%9B%BE%E7%89%87006.png',0,10,'2025-03-21 16:09:59',9000.000,NULL,NULL),(13,'北京市海淀区旺科东路兴隆庄',40.0440121,116.2768204,'北京市','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/ac76fa14-8ad6-4745-940e-091090246e3b.jpg',1,6,'2025-04-19 01:00:54',9000.000,25,'哆啦A梦');
/*!40000 ALTER TABLE `movie_hall` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `movie_region`
--

DROP TABLE IF EXISTS `movie_region`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `movie_region` (
  `id` int NOT NULL AUTO_INCREMENT,
  `region` varchar(20) DEFAULT NULL COMMENT '地区',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='电影所属地区表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `movie_region`
--

LOCK TABLES `movie_region` WRITE;
/*!40000 ALTER TABLE `movie_region` DISABLE KEYS */;
INSERT INTO `movie_region` VALUES (1,'内地'),(2,'中国香港'),(3,'中国台湾'),(4,'美国'),(5,'日本'),(6,'韩国'),(7,'泰国'),(8,'印度'),(9,'英国'),(10,'法国'),(11,'德国'),(12,'加拿大'),(13,'西班牙'),(14,'意大利'),(15,'澳大利亚'),(16,'其它');
/*!40000 ALTER TABLE `movie_region` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `movie_type`
--

DROP TABLE IF EXISTS `movie_type`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `movie_type` (
  `id` int NOT NULL AUTO_INCREMENT,
  `type` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '类型的名字',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='电影类型表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `movie_type`
--

LOCK TABLES `movie_type` WRITE;
/*!40000 ALTER TABLE `movie_type` DISABLE KEYS */;
INSERT INTO `movie_type` VALUES (1,'动作'),(2,'喜剧'),(3,'爱情'),(4,'科幻'),(5,'犯罪'),(6,'冒险'),(7,'恐怖'),(8,'动画'),(9,'战争'),(10,'悬疑'),(11,'灾难'),(12,'青春'),(13,'文艺'),(14,'历史'),(15,'剧情');
/*!40000 ALTER TABLE `movie_type` ENABLE KEYS */;
UNLOCK TABLES;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'STRICT_TRANS_TABLES,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `movieType_trigger_movie` AFTER UPDATE ON `movie_type` FOR EACH ROW BEGIN
update movie set movie.type = new.type where movie.type_id = new.id;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `moviehall_admin`
--

DROP TABLE IF EXISTS `moviehall_admin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `moviehall_admin` (
  `id` int NOT NULL,
  `movieHall_id` int DEFAULT NULL COMMENT '哪个影厅',
  `admin_id` int DEFAULT NULL COMMENT '管理员是谁',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='关联表\r\n影厅与管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `moviehall_admin`
--

LOCK TABLES `moviehall_admin` WRITE;
/*!40000 ALTER TABLE `moviehall_admin` DISABLE KEYS */;
/*!40000 ALTER TABLE `moviehall_admin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `mylogs`
--

DROP TABLE IF EXISTS `mylogs`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `mylogs` (
  `id` int NOT NULL AUTO_INCREMENT,
  `module` varchar(30) DEFAULT NULL,
  `user_id` int DEFAULT NULL,
  `user_role` tinyint DEFAULT NULL,
  `name` varchar(30) DEFAULT NULL,
  `time` datetime DEFAULT NULL,
  `remark` varchar(255) DEFAULT NULL,
  `type` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='日志表，记录员工的一些操作数据';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `mylogs`
--

LOCK TABLES `mylogs` WRITE;
/*!40000 ALTER TABLE `mylogs` DISABLE KEYS */;
INSERT INTO `mylogs` VALUES (1,'员工模块',2,2,'孙悟空','2025-03-20 20:55:18','为员工请假或销假','修改'),(3,'员工模块',2,2,'孙悟空','2025-03-20 22:46:37','修改员工信息','修改'),(4,'影厅模块',2,2,'孙悟空','2025-03-20 22:48:11','新增包厢','新增'),(5,'影厅模块',2,2,'孙悟空','2025-03-20 22:48:23','删除一个包厢','删除'),(6,'影厅模块',2,2,'孙悟空','2025-03-20 22:48:45','修改包厢信息','修改'),(7,'信息提交模块',2,2,'孙悟空','2025-03-20 22:49:04','发起一条待审核消息','新增'),(9,'跟单模块',2,2,'孙悟空','2025-03-20 22:52:26','完成一个包厢订单','完成'),(10,'订单模块',2,2,'孙悟空','2025-03-20 22:59:02','接单','接单'),(11,'订单模块',2,2,'孙悟空','2025-03-20 23:01:18','拒单','拒单'),(12,'员工模块',2,2,'孙悟空','2025-03-20 23:03:52','更换影厅管理员','修改'),(16,'订单模块',11,2,'喜羊羊','2025-04-09 16:40:00','接单','接单'),(17,'订单模块',11,2,'喜羊羊','2025-04-18 02:35:38','接单','接单'),(18,'订单模块',25,2,'哆啦A梦','2025-04-19 01:34:54','接单','接单'),(19,'跟单模块',25,2,'哆啦A梦','2025-04-19 01:35:41','完成一个包厢订单','完成'),(20,'订单模块',25,2,'哆啦A梦','2025-04-19 01:39:17','接单','接单'),(21,'订单模块',25,2,'哆啦A梦','2025-04-19 15:38:46','接单','接单');
/*!40000 ALTER TABLE `mylogs` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `notice`
--

DROP TABLE IF EXISTS `notice`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `notice` (
  `id` int NOT NULL AUTO_INCREMENT,
  `content` varchar(255) DEFAULT NULL COMMENT '公告的内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='公告表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `notice`
--

LOCK TABLES `notice` WRITE;
/*!40000 ALTER TABLE `notice` DISABLE KEYS */;
INSERT INTO `notice` VALUES (2,'自2025-01-01起，会员套餐进行调整，新增联合会员，对影视和零食均有优惠，如果用户购买了联合会员，将优先于其它会员生效'),(6,'测试公告1'),(7,'测试公告2');
/*!40000 ALTER TABLE `notice` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orders` (
  `id` int NOT NULL AUTO_INCREMENT,
  `orders_number` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '唯一的订单号',
  `status` tinyint DEFAULT NULL COMMENT '付款状态0未付款1已付款，2已取消',
  `user_id` int DEFAULT NULL COMMENT '付款人的id',
  `create_time` datetime DEFAULT NULL COMMENT '下单时间',
  `pay_time` datetime DEFAULT NULL COMMENT '付款时间',
  `price` decimal(10,2) DEFAULT NULL COMMENT '订单总金额，优惠后的价格',
  `movie_hall` int DEFAULT NULL COMMENT '影厅的id',
  `box_id` int DEFAULT NULL COMMENT '包厢的id',
  `movie_id` int DEFAULT NULL COMMENT '电影id，可以不选电影，也可以不选择电影，直接预定包厢',
  `box_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '包厢的图片',
  `span` double DEFAULT NULL COMMENT '预约了几个小时',
  `pay_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '支付宝支付成功后返回的支付id',
  `orders_type` varchar(30) DEFAULT NULL COMMENT '订单类型，默认值（包厢预定）',
  `remark` varchar(255) DEFAULT NULL COMMENT '订单备注',
  `start_time` datetime DEFAULT NULL COMMENT '该订单预定的开始时间',
  `user_name` varchar(255) DEFAULT NULL COMMENT '下单人的昵称',
  `user_phone` varchar(20) DEFAULT NULL COMMENT '下单人的手机号',
  `hall_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '预定的影厅的地址',
  `movie_name` varchar(255) DEFAULT NULL COMMENT '观看的电影名称，可以为空',
  `box_name` varchar(255) DEFAULT NULL COMMENT '包厢的名称',
  `checking` tinyint DEFAULT NULL COMMENT '是否在审核中，0审核中，1通过，2驳回',
  `reason` varchar(255) DEFAULT NULL COMMENT '如果审核被驳回，这里表示驳回原因',
  `pay_channel` varchar(255) DEFAULT NULL COMMENT '支付通道名称',
  `expire_time` datetime DEFAULT NULL COMMENT '订单过期时间，为创建时间加15分钟',
  `amount` decimal(10,2) DEFAULT NULL COMMENT '订单未优惠前的价格',
  `employee_id` int DEFAULT NULL COMMENT '该订单的服务人员id',
  `employee_role` tinyint DEFAULT NULL COMMENT '服务人员角色',
  `finished` tinyint DEFAULT NULL COMMENT '订单是否已完成，已完成的订单不会在跟单中显示，1表示已完成',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=53 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='电影订单表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orders`
--

LOCK TABLES `orders` WRITE;
/*!40000 ALTER TABLE `orders` DISABLE KEYS */;
INSERT INTO `orders` VALUES (17,'250228153839651000',1,1,'2025-02-28 15:38:40','2025-02-28 15:46:37',82.50,1,3,14,NULL,1.5,'2025022822001419330505169867','包厢预定','123','2025-03-01 00:00:00','ikun','13766358347','江西省新余市新余火车站站前东路贝壳酒店二楼','阿甘正传','遨游宇宙包厢',1,NULL,'支付宝支付','2025-02-28 15:53:57',NULL,1,NULL,1),(18,'250228182627231000',1,1,'2025-02-28 18:26:27','2025-02-28 18:31:57',48.00,2,2,14,NULL,2,'2025022822001419330505178431','包厢预定','这是备注','2025-02-28 00:00:00','ikun','13766358347','江西省南昌市南昌火车站前','阿甘正传','梦幻空间包厢',1,NULL,'支付宝支付','2025-02-28 18:46:15',60.00,NULL,NULL,1),(20,'250228203644751000',1,2,'2025-02-28 20:36:45','2025-02-28 20:39:27',80.00,1,1,NULL,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/e24ea834-f61e-420b-a631-7e9f324d2313.jpeg',2.5,'2025022822001419330505180092','包厢预定','我是奶龙，我来测试能否正确分配员工','2025-02-28 00:00:00','奶龙','13766358348','江西省新余市新余火车站站前东路贝壳酒店二楼','','梦幻空间包厢_测试',1,NULL,'支付宝支付','2025-02-28 20:52:17',80.00,2,2,1),(21,'250228221726901000',1,2,'2025-02-28 22:17:27','2025-02-28 22:19:48',64.00,1,1,7,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/e24ea834-f61e-420b-a631-7e9f324d2313.jpeg',2,'2025022822001419330505175245','包厢预定','奶龙的第一单，观察观影次数是否有变化','2025-02-28 00:00:00','奶龙','13766358348','江西省新余市新余火车站站前东路贝壳酒店二楼','泰坦尼克号','梦幻空间包厢_测试',1,NULL,'支付宝支付','2025-02-28 22:33:47',64.00,2,2,1),(23,'250316151224511000',1,2,'2025-03-16 15:12:25','2025-03-16 15:17:45',32.00,1,1,NULL,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/e24ea834-f61e-420b-a631-7e9f324d2313.jpeg',1,'2025031622001419330505330382','包厢预定','备注','2025-03-16 16:15:00','奶龙','13766358348','江西省新余市新余火车站站前东路贝壳酒店二楼','','梦幻空间包厢_测试',1,NULL,'支付宝支付','2025-03-16 15:27:51',32.00,2,2,1),(25,'250318200150271000',1,1,'2025-03-18 20:01:50','2025-03-18 20:13:39',44.00,1,3,120,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/3d921562-2cae-43a1-9e8f-21deea87543a.jpg',1,'weChat614521','包厢预定','无','2025-03-18 21:00:00','ikun','13766358347','江西省新余市新余火车站站前东路贝壳酒店二楼','流浪地球2','遨游宇宙包厢',1,NULL,'微信支付','2025-03-18 20:17:23',55.00,2,2,1),(27,'250318205036511003',1,16,'2025-03-18 20:50:37','2025-03-18 20:51:47',40.00,2,6,68,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/6bbfa8db-6430-4147-aff4-d699e02dca35.png',1,'2025031822001419330505345260','包厢预定','比较晚哈','2025-03-18 21:51:15','GG_Bond','13766358346','江西省南昌市南昌火车站前','高山下的花环','大床包厢',1,NULL,'支付宝支付','2025-03-18 21:06:00',40.00,3,2,0),(31,'250319195303581002',1,17,'2025-03-19 19:53:04','2025-03-19 19:56:15',100.00,1,8,15,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/c067017e-ef39-4951-9a22-9226ce1baae0.jpg',1,'weChat274312','包厢预定','','2025-03-19 20:53:48','痞老板','13766358723','江西省新余市新余火车站站前东路贝壳酒店二楼','让子弹飞','商务包厢',1,NULL,'微信支付','2025-03-19 20:08:19',100.00,2,2,0),(32,'250319195723671003',0,17,'2025-03-19 19:57:24',NULL,50.00,1,9,30,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/4681699b-4ddb-43f0-b9ac-0c89d386b85a.png',1,NULL,'包厢预定','','2025-03-19 20:58:06','痞老板','13766358723','江西省新余市新余火车站站前东路贝壳酒店二楼','泰坦尼克号','科技感包厢',2,'包厢已满',NULL,NULL,50.00,NULL,NULL,0),(33,'250319200226781000',1,7,'2025-03-19 20:02:27','2025-03-19 20:08:44',50.00,2,5,136,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/6b87a78a-7a95-4c56-a339-3da1a792e131.jpg',1,'weChat255540','包厢预定','较晚来哈','2025-03-19 21:03:02','玉面手雷王','13766358349','江西省南昌市南昌火车站前','环太平洋','新式包厢',1,NULL,'微信支付','2025-03-19 20:18:13',50.00,3,2,0),(34,'250319200959801001',0,7,'2025-03-19 20:10:00',NULL,40.00,2,6,136,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/6bbfa8db-6430-4147-aff4-d699e02dca35.png',1,NULL,'包厢预定','','2025-03-19 20:01:02','玉面手雷王','13766358349','江西省南昌市南昌火车站前','环太平洋','大床包厢',2,'包厢已满',NULL,NULL,40.00,NULL,NULL,0),(35,'250320225654061000',1,6,'2025-03-20 22:56:54','2025-03-20 23:00:07',50.00,1,9,14,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/4681699b-4ddb-43f0-b9ac-0c89d386b85a.png',1,'weChat623100','包厢预定','有点晚哈，希望别打烊','2025-03-20 23:55:29','亚洲一哥们','15634567890','江西省新余市新余火车站站前东路贝壳酒店二楼','阿甘正传','科技感包厢',1,NULL,'微信支付','2025-03-20 23:14:03',50.00,2,2,0),(36,'250320230049201001',0,6,'2025-03-20 23:00:49',NULL,55.00,1,3,14,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/3d921562-2cae-43a1-9e8f-21deea87543a.jpg',1,NULL,'包厢预定','','2025-03-20 23:01:39','亚洲一哥们','15634567890','江西省新余市新余火车站站前东路贝壳酒店二楼','阿甘正传','遨游宇宙包厢',2,'时间太晚，本店已打烊',NULL,NULL,55.00,NULL,NULL,0),(38,'250321154705091000',0,6,'2025-03-21 15:47:05',NULL,80.00,3,12,83,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/7e2a0f61-492f-4b0e-9141-b9c521e69b6b.png',1,NULL,'包厢预定','记得准备好零食','2025-03-21 19:01:00','亚洲一哥们','15634567890','江西省赣州市赣州火车站','情书','中式商务',0,NULL,NULL,NULL,80.00,NULL,NULL,0),(39,'250322105722161000',0,6,'2025-03-22 10:57:22',NULL,55.00,1,3,83,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/3d921562-2cae-43a1-9e8f-21deea87543a.jpg',1,NULL,'包厢预定','马上就来哈','2025-03-22 10:58:03','亚洲一哥们','15634567890','江西省新余市新余火车站站前东路贝壳酒店二楼','情书','遨游宇宙包厢',2,'包厢维修中，请更换包厢重试',NULL,NULL,55.00,NULL,NULL,0),(41,'250322111132511002',0,18,'2025-03-22 11:11:33',NULL,55.00,1,3,102,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/3d921562-2cae-43a1-9e8f-21deea87543a.jpg',1,NULL,'包厢预定','','2025-03-22 11:12:11','贝利亚大王','13766354567','江西省新余市新余火车站站前东路贝壳酒店二楼','怪兽电力公司','遨游宇宙包厢',2,'设备调试中，请稍后再试',NULL,NULL,55.00,NULL,NULL,0),(43,'250322113038781001',0,18,'2025-03-22 11:30:39',NULL,55.00,1,3,102,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/3d921562-2cae-43a1-9e8f-21deea87543a.jpg',1,NULL,'包厢预定','','2025-03-22 11:02:00','贝利亚大王','13766354567','江西省新余市新余火车站站前东路贝壳酒店二楼','怪兽电力公司','遨游宇宙包厢',0,NULL,NULL,NULL,55.00,NULL,NULL,0),(45,'250322113835271003',0,15,'2025-03-22 11:38:35',NULL,100.00,1,8,135,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/c067017e-ef39-4951-9a22-9226ce1baae0.jpg',1,NULL,'包厢预定','','2025-03-22 11:39:26','fantasy1741579785888','15180015768','江西省新余市新余火车站站前东路贝壳酒店二楼','战争之王','商务包厢',0,NULL,NULL,NULL,100.00,NULL,NULL,0),(47,'250418022712591000',1,28,'2025-04-18 02:27:13','2025-04-18 02:36:07',80.00,3,12,136,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/7e2a0f61-492f-4b0e-9141-b9c521e69b6b.png',1,'weChat572670','包厢预定','晚点来','2025-04-18 02:02:02','高人','13754321765','江西省赣州市赣州火车站','环太平洋','中式商务',1,NULL,'微信支付','2025-04-18 02:50:38',80.00,13,3,0),(48,'250419013159211000',1,1,'2025-04-19 01:31:59','2025-04-19 01:35:26',44.00,13,15,120,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/3d921562-2cae-43a1-9e8f-21deea87543a.jpg',1,'weChat961258','包厢预定','123','2025-04-19 01:32:46','ikun','13766358347','北京市海淀区旺科东路兴隆庄','流浪地球2','遨游宇宙包厢',1,NULL,'微信支付','2025-04-19 01:49:54',55.00,25,2,1),(49,'250419013853331001',1,28,'2025-04-19 01:38:53','2025-04-19 01:39:50',80.00,13,19,35,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/c067017e-ef39-4951-9a22-9226ce1baae0.jpg',1,'weChat474346','包厢预定','123','2025-04-19 03:43:37','高人','13754321765','北京市海淀区旺科东路兴隆庄','寄生虫','商务包厢',1,NULL,'微信支付','2025-04-19 01:54:17',100.00,25,2,0),(50,'250419153818341001',1,30,'2025-04-19 15:38:18','2025-04-19 15:39:53',40.00,13,17,120,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/6bbfa8db-6430-4147-aff4-d699e02dca35.png',1,'2025041922001419330505640523','包厢预定','','2025-04-19 16:38:08','user001','13766358347','北京市海淀区旺科东路兴隆庄','流浪地球2','大床包厢',1,NULL,'支付宝支付','2025-04-19 15:53:46',40.00,25,2,0),(51,'250423005322411000',1,1,'2025-04-23 00:53:22','2025-04-23 00:54:29',40.00,13,17,25,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/6bbfa8db-6430-4147-aff4-d699e02dca35.png',1,'weChat584335','包厢预定','晚点','2025-04-23 01:54:10','ikun','13766358347','北京市海淀区旺科东路兴隆庄','芳华','大床包厢',1,NULL,'微信支付','2025-04-23 01:09:19',40.00,25,2,0),(52,'250423005603421001',0,1,'2025-04-23 00:56:03',NULL,30.00,13,18,56,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/movieHall/a613b3f2-20e9-49a5-9567-8859d35dae79.jpg',1,NULL,'包厢预定','两个人来','2025-04-23 02:57:40','ikun','13766358347','北京市海淀区旺科东路兴隆庄','八佰','巨幕',0,NULL,NULL,NULL,30.00,NULL,NULL,0);
/*!40000 ALTER TABLE `orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `partner`
--

DROP TABLE IF EXISTS `partner`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `partner` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(20) DEFAULT NULL COMMENT '合作方的名字',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='合作方表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `partner`
--

LOCK TABLES `partner` WRITE;
/*!40000 ALTER TABLE `partner` DISABLE KEYS */;
INSERT INTO `partner` VALUES (1,'合作方1'),(2,'合作方2'),(3,'合作方3');
/*!40000 ALTER TABLE `partner` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `senior_admin`
--

DROP TABLE IF EXISTS `senior_admin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `senior_admin` (
  `id` int NOT NULL AUTO_INCREMENT,
  `account` varchar(20) NOT NULL COMMENT '账号',
  `name` varchar(10) DEFAULT NULL COMMENT '真实姓名',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '密码md5',
  `gender` tinyint(1) DEFAULT NULL COMMENT '性别,1表示男，0表示女',
  `phone` varchar(15) DEFAULT NULL COMMENT '手机号',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '头像路径',
  `create_admin` int DEFAULT NULL COMMENT '是哪个人创建的，只有高级管理员能够创建高级管理员',
  `role` tinyint unsigned DEFAULT NULL COMMENT '高级管理员角色，冗余字段，在该表中永远为1',
  `email` varchar(20) NOT NULL COMMENT '高级管理员邮箱',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='高级管理员表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `senior_admin`
--

LOCK TABLES `senior_admin` WRITE;
/*!40000 ALTER TABLE `senior_admin` DISABLE KEYS */;
INSERT INTO `senior_admin` VALUES (1,'sa_admin','彭鱼彦','123',1,'13566775431','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/c43621df-5354-4800-bb26-f77d8779029e.jpg',NULL,1,'3543520679@qq.com'),(2,'sa_admin02','周星星','123',1,'13766358347','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/eb7f3f16-7e28-4f10-8664-21ac43f16a50.jpg',NULL,1,'joyau5214@gmail.com'),(3,'sakjEF7fXx','刘华德','OgYWNjOQ',1,'13565431234','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/7c769dcc-6496-4d9d-9f6e-264e1a313e5e.jpg',1,1,''),(4,'saqnYn5RPb','创建者测试','$VnygT$F',0,'1508918920',NULL,1,1,'3178648291@qq.com'),(6,'saDdsH$_oJ','周劫轮','8eYPX1Yi',1,'','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/154f1887-1de1-4bad-b54a-86080712b791.jpg',1,1,'');
/*!40000 ALTER TABLE `senior_admin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sensitive_words`
--

DROP TABLE IF EXISTS `sensitive_words`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sensitive_words` (
  `id` int NOT NULL AUTO_INCREMENT,
  `words` varchar(100) NOT NULL COMMENT '敏感词',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=49 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='敏感词表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sensitive_words`
--

LOCK TABLES `sensitive_words` WRITE;
/*!40000 ALTER TABLE `sensitive_words` DISABLE KEYS */;
/*!40000 ALTER TABLE `sensitive_words` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `snack_shoppingcart`
--

DROP TABLE IF EXISTS `snack_shoppingcart`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `snack_shoppingcart` (
  `id` int NOT NULL,
  `snack_id` int DEFAULT NULL COMMENT '零食id',
  `snack_pic` varchar(255) DEFAULT NULL COMMENT '零食图片',
  `snack_name` varchar(255) DEFAULT NULL COMMENT '零食名称',
  `snack_price` decimal(10,2) DEFAULT NULL COMMENT '零食单价',
  `snack_sum` decimal(10,2) DEFAULT NULL COMMENT '这个零食的价钱之和',
  `snack_count` int DEFAULT NULL COMMENT '这个零食的份数',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='零食的购物车表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `snack_shoppingcart`
--

LOCK TABLES `snack_shoppingcart` WRITE;
/*!40000 ALTER TABLE `snack_shoppingcart` DISABLE KEYS */;
/*!40000 ALTER TABLE `snack_shoppingcart` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `snacks`
--

DROP TABLE IF EXISTS `snacks`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `snacks` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(20) DEFAULT NULL COMMENT '名称',
  `price` decimal(7,2) DEFAULT NULL COMMENT '价格，售价',
  `status` tinyint DEFAULT NULL COMMENT '销售状态1启售0停售',
  `pic` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '图片',
  `count` int unsigned DEFAULT '0' COMMENT '多少人购买过，默认值0',
  `category` varchar(40) DEFAULT NULL COMMENT '分类名称',
  `cost` decimal(10,2) DEFAULT NULL COMMENT '成本',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=28 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='零食表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `snacks`
--

LOCK TABLES `snacks` WRITE;
/*!40000 ALTER TABLE `snacks` DISABLE KEYS */;
INSERT INTO `snacks` VALUES (1,'卫龙辣条',26.90,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/0fc2c81e-62cd-4bef-9461-aa83ab642e60.png',1,'零食',22.90),(2,'盐津铺子辣卤大礼包',29.90,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/3da0db6f-8bbc-4de9-90bf-6e8cbf2ed8c0.jfif',0,'零食',25.90),(3,'鞋底辣片',12.90,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/b28fb0b2-c52f-4fad-bbeb-7b2dd74a83fb.jpg',3,'零食',10.90),(4,'阳光玫瑰',20.90,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/3789f2dc-51e1-4564-9b7d-365cd54f5b56.jpg',1,'水果',15.90),(5,'红富士',19.90,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/25f76168-9e1c-41a5-99db-876e931ccca0.jpg',2,'水果',15.60),(6,'可口可乐_罐装_原味',3.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/676ff83d-773c-4a83-b03c-51d3f21aa5b3.jpg',3,'饮料',2.50),(7,'百事可乐罐装',3.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/eec36c3e-3080-4fd5-81d2-3b985ab71feb.jpg',0,'饮料',2.50),(8,'大瓶冰红茶',4.50,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/24123e92-d5e2-4381-8003-d096d8fdacb9.jpg',0,'饮料',3.50),(9,'小瓶冰红茶',2.50,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/4eca6244-5901-4e5c-b1f5-84994f87a53d.jpg',2,'饮料',3.00),(12,'百事无糖生可乐_罐装',3.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/6b8d5860-7436-4689-b2fa-58a8d4980088.jpg',0,'饮料',2.50),(13,'经典百事可乐',4.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/c5493639-a3fa-4d45-b30e-63ac8a2d33b5.jpg',0,'饮料',3.00),(14,'康师傅冰红茶',4.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/585bedff-615c-4b36-8a27-5067bbcb3952.jfif',2,'饮料',3.00),(15,'经典原味可口可乐',3.50,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/57657074-1755-4fc1-84a4-ab2c175b63b3.jpg',0,'饮料',3.00),(16,'冰镇可口可乐',7.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/974846d2-d788-440e-aa23-1385db63ab19.png',4,'饮料',5.00),(17,'麻辣王子大包',12.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/d47e4cb3-d959-4189-b2bb-c9833f0c260e.png',6,'零食',10.00),(18,'马卡龙',20.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/1ad40055-3f64-4e69-880a-712bcae7e94d.jpg',0,'零食',10.00),(19,'超级棒棒糖',5.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/d7cfe0d6-2304-4618-98b5-5681d055a9bf.jpg',0,'零食',2.00),(20,'爆米花',12.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/1d5f6b50-dc9d-4d12-bfd3-0b55bc281109.jpg',1,'零食',10.00),(21,'魔芋爽',8.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/0073e0ea-c747-4c60-9b4f-a5fe9df443ee.jpg',0,'零食',5.00),(22,'特色甜品',30.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/52d0caed-3d8a-405e-9b1b-80306d18028e.jpg',1,'零食',20.00),(23,'葡萄',15.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/27616fb1-0f92-445f-810a-cf99664296d3.jpg',0,'水果',10.00),(24,'水蜜桃',15.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/1688501c-a236-4308-9aac-86f5a56b5050.jpg',0,'水果',10.00),(25,'西瓜',5.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/d42f0d55-751d-40f8-b0ee-43ae08b41003.jpg',2,'水果',3.00),(26,'毛桃',6.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/77446e84-716c-4ad1-906a-46ba8a5fc7f2.jpg',0,'水果',5.00),(27,'哈密瓜',6.00,1,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/fcf2eeac-d6c1-4677-925a-a2a794669191.jpg',0,'水果',5.00);
/*!40000 ALTER TABLE `snacks` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `snacks_orders`
--

DROP TABLE IF EXISTS `snacks_orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `snacks_orders` (
  `id` int NOT NULL AUTO_INCREMENT,
  `orders_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '唯一订单号',
  `status` tinyint unsigned DEFAULT NULL COMMENT '0未付款1已支付',
  `user_id` int DEFAULT NULL COMMENT '付款人id',
  `create_time` datetime DEFAULT NULL COMMENT '下单时间',
  `pay_time` datetime DEFAULT NULL COMMENT '付款时间',
  `price` decimal(10,2) DEFAULT NULL COMMENT '订单总金额，优惠后的价格，即实付金额',
  `pay_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '支付宝生成的支付id',
  `orders_type` varchar(50) DEFAULT NULL COMMENT '订单类型，默认值（零食购买）',
  `pay_channel` varchar(255) DEFAULT NULL COMMENT '支付通道',
  `expire_time` datetime DEFAULT NULL COMMENT '订单过期时间，为创建时间加15分钟',
  `amount` decimal(10,2) DEFAULT NULL COMMENT '订单总价， 优惠前的价格',
  `finished` tinyint DEFAULT NULL COMMENT '是否已完成，0未完成，1已完成',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='零食订单表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `snacks_orders`
--

LOCK TABLES `snacks_orders` WRITE;
/*!40000 ALTER TABLE `snacks_orders` DISABLE KEYS */;
INSERT INTO `snacks_orders` VALUES (17,'250318202136221000',1,1,'2025-03-18 20:21:36','2025-03-18 20:21:51',78.24,'weChat751944','零食购买','支付宝支付','2025-03-18 20:36:36',96.80,1),(18,'250318205602101004',1,16,'2025-03-18 20:56:02','2025-03-18 20:57:06',52.70,'2025031822001419330505347045','零食购买','支付宝支付','2025-03-18 21:11:02',51.70,0),(19,'250418022751541001',1,28,'2025-04-18 02:27:52','2025-04-18 02:36:55',68.80,'2025041822001419330505635123','零食购买','支付宝支付','2025-04-18 02:42:52',67.80,0),(20,'250419014051081002',1,28,'2025-04-19 01:40:51','2025-04-19 01:40:56',29.60,'weChat355664','零食购买','支付宝支付','2025-04-19 01:55:51',36.00,0),(21,'250420151820221000',1,2,'2025-04-20 15:18:20','2025-04-20 15:20:50',49.00,'2025042022001419330505657706','零食购买','支付宝支付','2025-04-20 15:33:20',48.00,0);
/*!40000 ALTER TABLE `snacks_orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `snacks_orders_detail`
--

DROP TABLE IF EXISTS `snacks_orders_detail`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `snacks_orders_detail` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(20) DEFAULT NULL COMMENT '零食名称',
  `pic` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '零食图片',
  `order_id` int DEFAULT NULL COMMENT '关联的订单编号id',
  `snack_id` int DEFAULT NULL COMMENT '关联的零食编号id',
  `number` int DEFAULT NULL COMMENT '份数',
  `small_total` decimal(10,2) DEFAULT NULL COMMENT '在这个订单中这个零食的小计',
  `price` decimal(10,2) DEFAULT NULL COMMENT '这个零食的单价',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=53 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='零食订单明细表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `snacks_orders_detail`
--

LOCK TABLES `snacks_orders_detail` WRITE;
/*!40000 ALTER TABLE `snacks_orders_detail` DISABLE KEYS */;
INSERT INTO `snacks_orders_detail` VALUES (35,'卫龙辣条','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/0fc2c81e-62cd-4bef-9461-aa83ab642e60.png',17,1,1,26.90,26.90),(36,'红富士','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/25f76168-9e1c-41a5-99db-876e931ccca0.jpg',17,5,1,19.90,19.90),(37,'冰镇可口可乐','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/974846d2-d788-440e-aa23-1385db63ab19.png',17,16,2,14.00,7.00),(38,'麻辣王子大包','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/d47e4cb3-d959-4189-b2bb-c9833f0c260e.png',17,17,3,36.00,12.00),(39,'阳光玫瑰','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/3789f2dc-51e1-4564-9b7d-365cd54f5b56.jpg',18,4,1,20.90,20.90),(40,'鞋底辣片','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/b28fb0b2-c52f-4fad-bbeb-7b2dd74a83fb.jpg',18,3,2,25.80,12.90),(41,'小瓶冰红茶','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/4eca6244-5901-4e5c-b1f5-84994f87a53d.jpg',18,9,2,5.00,2.50),(42,'可口可乐_罐装_原味','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/676ff83d-773c-4a83-b03c-51d3f21aa5b3.jpg',19,6,1,3.00,3.00),(43,'康师傅冰红茶','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/585bedff-615c-4b36-8a27-5067bbcb3952.jfif',19,14,2,8.00,4.00),(44,'鞋底辣片','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/b28fb0b2-c52f-4fad-bbeb-7b2dd74a83fb.jpg',19,3,1,12.90,12.90),(45,'麻辣王子大包','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/d47e4cb3-d959-4189-b2bb-c9833f0c260e.png',19,17,2,24.00,12.00),(46,'红富士','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/25f76168-9e1c-41a5-99db-876e931ccca0.jpg',19,5,1,19.90,19.90),(47,'麻辣王子大包','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/d47e4cb3-d959-4189-b2bb-c9833f0c260e.png',20,17,1,12.00,12.00),(48,'西瓜','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/d42f0d55-751d-40f8-b0ee-43ae08b41003.jpg',20,25,2,10.00,5.00),(49,'冰镇可口可乐','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/974846d2-d788-440e-aa23-1385db63ab19.png',20,16,2,14.00,7.00),(50,'爆米花','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/1d5f6b50-dc9d-4d12-bfd3-0b55bc281109.jpg',21,20,1,12.00,12.00),(51,'特色甜品','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/52d0caed-3d8a-405e-9b1b-80306d18028e.jpg',21,22,1,30.00,30.00),(52,'可口可乐_罐装_原味','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/snack/676ff83d-773c-4a83-b03c-51d3f21aa5b3.jpg',21,6,2,6.00,3.00);
/*!40000 ALTER TABLE `snacks_orders_detail` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `topic`
--

DROP TABLE IF EXISTS `topic`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `topic` (
  `id` int NOT NULL AUTO_INCREMENT,
  `pic` varchar(255) DEFAULT NULL COMMENT '封面',
  `title` text COMMENT '标题',
  `content` text COMMENT '正文内容',
  `auth_id` int DEFAULT NULL COMMENT '作者id',
  `publish_time` datetime DEFAULT NULL COMMENT '发表时间',
  `page_view` int NOT NULL DEFAULT '0' COMMENT '浏览量',
  `love` int NOT NULL DEFAULT '0' COMMENT '点赞量',
  `heat` int NOT NULL DEFAULT '0' COMMENT '热度，讨论量',
  `width` int DEFAULT NULL COMMENT '图片宽度',
  `height` int DEFAULT NULL COMMENT '图片高度',
  `offsetX` int DEFAULT NULL COMMENT '横向偏移量',
  `offsetY` int DEFAULT NULL COMMENT '纵向偏移量',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='话题社区表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `topic`
--

LOCK TABLES `topic` WRITE;
/*!40000 ALTER TABLE `topic` DISABLE KEYS */;
INSERT INTO `topic` VALUES (2,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/50d585d4-7208-40ac-bdb6-b318ef2fe248.jpg','这是一个测试话题','## 标题\n有什么想说的，来聊聊吧😀\n~~~java\npublic class HelloWorld{\n  public static void main(String[] args){\n    System.out.println(\"Hello world\");\n  }\n}\n~~~\n![](https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/8de5a755-1d67-4346-8fd5-bc8ac7146c7d.png)\n',1,'2025-04-01 15:19:32',101,3,9,220,0,245,10),(3,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/dcdb821a-add1-40a5-a36c-80a6de044c09.png','快来接龙','## 奶龙接龙大战\n用一张图证明你是奶龙\n![](https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/4ee6924c-d8ee-451f-8294-24132226b46f.gif)\n',2,'2025-04-01 17:29:56',17,1,2,130,100,100,40),(4,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/ee6ad7bc-7ac1-4026-8a70-5be5b1ed5ff6.jpg','我宣布，世界上已经没有任何图片可以逗笑我了，不服来试试','## 搞笑图片大赛\n在评论区发表一张你认为好笑的图片吧\n看看谁更胜一筹😀',2,'2025-04-01 22:12:04',80,1,0,220,200,245,10),(8,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/576dd341-c1b4-44be-83c8-010e2d55adc7.jpg','“要比比谁更阴吗”  # 环太平洋 # 机甲','<video src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/video/164c020b-771b-43b7-ba7b-ccac1ccd0a41.mp4\" controls />',3,'2025-04-09 20:35:39',9,0,3,0,0,0,0),(9,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/f2f37390-d162-49de-9620-84679b9a7378.jpg','“你知道影视中哪些经典的战争场面”','<video src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/video/93d5da65-4ef3-4b55-abb1-189c4e24d7c3.mp4\" controls />',3,'2025-04-09 20:38:43',4,0,0,0,0,0,0),(10,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/6a5ad81a-9083-4ac2-af6b-927fc57e2627.jpg','影视剧中的神级站位','<video src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/video/343344d7-8fdb-48c5-8ee6-748bb94dd157.mp4\" controls />',26,'2025-04-09 20:45:53',3,0,0,0,0,0,0),(11,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/c2cb97ea-d1b7-4254-9b3e-8a198e74f9fb.png','影视剧作品中，有哪些令你印象深刻的回眸  # 电影 # 演技','<video src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/video/5188bc90-ca91-4d2d-bebc-368d0e33622f.mp4\" controls />',26,'2025-04-09 20:51:22',3,0,0,0,0,0,0),(12,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/d2d146cd-e756-45b6-986a-d7b2e3ba7322.jpg','“它讲人情，又残酷无情”   #那些深刻的台词','<video src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/video/f6576d85-26cc-4d92-a0f1-44610d1f738a.mp4\" controls />',26,'2025-04-09 20:58:14',2,0,0,0,0,0,0),(13,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/2e2e0554-5e6b-44bc-b8dd-96c7f6f8c844.jpg','\"若为自由故，万事皆可抛！\"','<video src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/video/550b7596-452d-4244-b645-ee58b5902721.mp4\" controls />',27,'2025-04-09 21:03:12',4,0,0,0,0,0,0),(14,'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/2e2e0554-5e6b-44bc-b8dd-96c7f6f8c844.jpg','图片偏移量测试001','看看图片的位移数据是否被正确保存',27,'2025-04-09 22:06:52',3,0,0,400,0,135,5);
/*!40000 ALTER TABLE `topic` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `topic_comment`
--

DROP TABLE IF EXISTS `topic_comment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `topic_comment` (
  `id` int NOT NULL AUTO_INCREMENT,
  `comment` text COMMENT '内容',
  `publisher` int DEFAULT NULL COMMENT '发表的人',
  `topic_id` int DEFAULT NULL COMMENT '关联哪篇文章',
  `target_id` int DEFAULT NULL COMMENT '回复哪个人',
  `pid` int DEFAULT NULL COMMENT '父级评论的id',
  `create_time` datetime DEFAULT NULL COMMENT '发表事件',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='话题的评论表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `topic_comment`
--

LOCK TABLES `topic_comment` WRITE;
/*!40000 ALTER TABLE `topic_comment` DISABLE KEYS */;
INSERT INTO `topic_comment` VALUES (1,'奶龙发出的测试评论001',1,2,NULL,NULL,'2025-04-03 11:42:09'),(2,'奶龙回复Ikun的测试评论002',2,2,1,1,'2025-04-03 11:42:59'),(3,'我是奶龙，我正在回复自己',2,2,2,1,'2025-04-03 13:59:58'),(4,'奶龙发表的第一个根评论，观察图片如何显示<div><img src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/9b1c32aa-15f8-4f45-99be-6648a1b276d9.jpg\" class=\"\"><br></div>',2,2,NULL,NULL,'2025-04-03 14:01:48'),(5,'我是GG Bond<div><img src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/e0d4f15e-4f15-4274-b191-e9fd691d27d8.png\" class=\"\"><br></div>',3,2,NULL,NULL,'2025-04-03 14:06:58'),(6,'试试能不能回复ikun',3,2,1,1,'2025-04-03 14:08:56'),(7,'试试能不能回复奶龙',3,2,2,1,'2025-04-03 14:09:22'),(8,'发表一个评论，查看热度是否有变化',3,3,NULL,NULL,'2025-04-03 14:15:58'),(9,'注意，热度不同于点赞数，不是立即更新的，需要刷新页面，这样可以优化一些性能',3,3,3,8,'2025-04-03 14:19:46'),(16,'看看大图能否正常显示<div><img src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/topic/1f971ed7-7c66-4900-b76e-fa6a54ef512c.jpg\" class=\"\"><br></div>',3,2,NULL,NULL,'2025-04-03 16:54:47'),(17,'危险流浪者：你再看看你后面呢😃',27,8,NULL,NULL,'2025-04-09 22:14:30'),(18,'这简直是我😎',2,8,NULL,NULL,'2025-04-09 22:17:00'),(19,'憋笑挑战吗？我输了🤣👌',27,8,2,18,'2025-04-09 22:18:01'),(20,'user001...测试回复',30,2,2,1,'2025-04-19 13:33:36');
/*!40000 ALTER TABLE `topic_comment` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nickname` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '昵称，不能重复，可以使用昵称加密码登录，也可使用手机号加验证码登录',
  `realname` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '真实姓名',
  `gender` tinyint DEFAULT NULL COMMENT '性别1男',
  `age` int DEFAULT NULL COMMENT '年龄',
  `phone` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '手机号，使用手机号进行登录',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '头像',
  `register_time` datetime DEFAULT NULL COMMENT '注册时间',
  `email` varchar(20) DEFAULT NULL COMMENT '邮箱',
  `open_id` varchar(30) DEFAULT NULL COMMENT '微信用户标识',
  `password` varchar(100) DEFAULT NULL COMMENT 'md5加密后的密码',
  `address` varchar(50) DEFAULT NULL COMMENT '地址',
  `viewing` int DEFAULT NULL COMMENT '观影次数',
  `birthday` datetime DEFAULT NULL COMMENT '生日',
  `ban` tinyint DEFAULT '0' COMMENT '账号是否被禁用，0正常，1禁用',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_nickname` (`nickname`,`password`) USING BTREE COMMENT 'nickname，password的索引及约束'
) ENGINE=InnoDB AUTO_INCREMENT=32 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'ikun','张三丰',1,21,'13766358347','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/cc170370-6483-463a-90e4-c9460e9be0a9.jpg','2024-12-25 17:59:21','3543520679@qq.com',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市西湖区',3,'2003-10-29 00:00:00',0),(2,'奶龙','张三',1,22,'13766358348','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/d3fb8502-fe23-470d-a2f7-e22584ecbd19.jpg','2024-12-25 17:59:21','3543520679@qq.com',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市',2,NULL,0),(3,'GG Bond','张三',1,23,'13765342391','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/40a7cda3-09f5-457c-9ba5-ddae04afe53f.jpg','2025-04-01 19:57:51','3543520679@qq.com',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市',NULL,NULL,0),(4,'joyau','张三',1,24,'13765342392','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/userAvatar/%E5%BD%AD%E9%B1%BC%E5%BD%A6.jpg','2025-04-02 19:58:00','3543520679@qq.com',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市',NULL,NULL,0),(5,'快哉','张三',1,25,'13765342393','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/userAvatar/%E5%BF%AB%E5%93%89.jpg','2025-04-03 19:58:04','3543520679@qq.com',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市',NULL,NULL,0),(6,'亚洲一哥们','张三',1,26,'15634567890','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/bed6e03b-6405-455c-9df7-54b253b7752e.png','2025-04-03 19:58:08','3543520679@qq.com',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市',1,NULL,0),(7,'玉面手雷王','张三',1,27,'13766358349','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/25407641-3fd0-48bf-b099-0a0de530bc65.png','2025-02-11 09:53:23','3543520679@qq.com',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市',1,NULL,0),(8,'玉面手雷王2','张三',1,28,'13766358349','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/7ebf3981-4e8f-4e2d-bcf7-489bff2ce571.png','2025-02-12 09:53:23','3543520679@qq.com',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市',NULL,NULL,0),(9,'玉面手雷王3','张三',1,43,'13766358349','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/userAvatar/%E7%8E%89%E9%9D%A2%E6%89%8B%E9%9B%B7%E7%8E%8B3.jfif','2025-02-13 09:53:23','3543520679@qq.com',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市',NULL,NULL,0),(10,'玉面手雷王4','张三',1,43,'13766358349','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/userAvatar/%E7%8E%89%E9%9D%A2%E6%89%8B%E9%9B%B7%E7%8E%8B4.webp','2025-02-14 09:53:23','3543520679@qq.com',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市',NULL,NULL,0),(11,'玉面手雷王5','张三',1,43,'13766358349','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/userAvatar/%E7%8E%89%E9%9D%A2%E6%89%8B%E9%9B%B7%E7%8E%8B5.png','2025-02-14 09:53:23','3543520679@qq.com',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市',NULL,NULL,0),(13,'大米_001','张三',0,22,'13766358349','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/csbDefaultAvatar.png','2025-04-05 19:58:12','joyau5214@gmail.com',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市',NULL,NULL,0),(15,'fantasy1741579785888','张三',0,21,'15180015768','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/csbDefaultAvatar.png','2025-04-05 19:58:19','joyau5214@gmail.com',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市',NULL,NULL,0),(16,'GG_Bond','张三',1,21,'13766358346','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/954a20a2-e581-4835-8586-a8399cd72e9e.png','2025-04-05 19:58:23','joyau5214@gmail.com',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市',1,NULL,0),(17,'痞老板','张三',1,21,'13766358723','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/42197140-ef3b-42e8-921f-8f718bfc7ec8.png','2025-04-05 19:58:27','joyau5214@gmail.com',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市',1,NULL,0),(18,'贝利亚大王','张三',1,20,'13766354567','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/59480c33-cca1-40f7-84f6-7bea8bd069f9.jpg','2025-04-05 19:58:32','joyau5214@gmail.com',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市',NULL,NULL,0),(24,'来财','张三',1,44,'13766354567','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/userAvatar/%E6%9D%A5%E8%B4%A2.jpg','2025-04-03 17:51:33','joyau5214@proton.me',NULL,'202cb962ac59075b964b07152d234b70','江西省南昌市',NULL,NULL,0),(25,'fantasy1743674141423','张三',0,20,'13912341234','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/csbDefaultAvatar.png','2025-04-07 19:58:36','joyau5214@proton.me',NULL,'e10adc3949ba59abbe56e057f20f883e','江西省南昌市',NULL,NULL,0),(26,'梁潮尾','梁朝伟',1,50,'13912341234','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/userAvatar/%E6%A2%81%E6%BD%AE%E5%B0%BE.jpg','2025-04-08 20:42:37','joyau5214@proton.me',NULL,'202cb962ac59075b964b07152d234b70','香港特别行政区旺角',NULL,NULL,0),(27,'周星星','周星驰',1,50,'13912341234','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/myselfUpload/userAvatar/%E5%91%A8%E6%98%9F%E6%98%9F.jpg','2025-04-09 21:00:13','joyau5214@proton.me',NULL,'202cb962ac59075b964b07152d234b70','香港特别行政区尖沙咀',NULL,NULL,0),(28,'高人','姚铭',NULL,NULL,'13754321765','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/1105793d-0d94-4350-ab3d-15ebef43a517.png','2025-04-18 02:23:21','3546731234@qq.com',NULL,'202cb962ac59075b964b07152d234b70',NULL,2,NULL,0),(29,'皮卡丘','皮卡丘',1,NULL,'13754321678','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/0349b2da-8cf9-4e79-90f3-8c49871453fb.png','2025-04-19 01:48:19',NULL,NULL,'202cb962ac59075b964b07152d234b70',NULL,NULL,NULL,0),(30,'user001','zhangsan',1,NULL,'13766358347','https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/6569e27e-9bd6-4cff-86f1-b65dea7721cf.png','2025-04-19 13:31:08','3543520679@qq.com',NULL,'202cb962ac59075b964b07152d234b70','江西省新余市渝水区',1,NULL,0),(31,'dyian101','吴海涛',1,21,NULL,NULL,NULL,'3090005043@qq.com',NULL,NULL,'江西省南昌市',NULL,NULL,0);
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_appeal`
--

DROP TABLE IF EXISTS `user_appeal`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_appeal` (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int DEFAULT NULL COMMENT '提交申诉的用户id',
  `content` text COMMENT '内容',
  `finished` tinyint DEFAULT '0' COMMENT '是否已完成，1已完成，0没有',
  `create_time` datetime DEFAULT NULL COMMENT '申诉提交时间',
  `finished_time` datetime DEFAULT NULL COMMENT '申诉处理完的时间',
  `del_flag` tinyint DEFAULT '0' COMMENT '是否被逻辑删除，用户提交后可以删除，1被删除，管理端只能查看没有被删除的申诉',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户向高级管理员提交的申诉';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_appeal`
--

LOCK TABLES `user_appeal` WRITE;
/*!40000 ALTER TABLE `user_appeal` DISABLE KEYS */;
INSERT INTO `user_appeal` VALUES (1,2,'<p>我是奶龙</p><p>这是我提交的一个申诉： xxx</p><p>请及时处理</p>',0,'2025-03-13 21:43:42','2025-03-15 22:15:06',0),(2,1,'<p>1、电影选择</p><p>如图所示：</p><p><img src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/emailPic/c4b76716-2f11-4b0e-9dc5-281f638bd550.png\" alt=\"\" data-href=\"\" style=\"width: 1472.00px;height: 574.91px;\"/></p><p>在电影资源页面选择一部您想要观看的影片，进入详情页面，点击我要观看，该电影将被自动添加到片单，下次预定包厢时，该电影会自动加入到订单信息中，如下图：</p><p><img src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/emailPic/5ec06ce5-b4bb-481e-bb04-35e766aa0e73.png\" alt=\"\" data-href=\"\" style=\"\"/></p><p>2、包厢选择</p><p>包厢选择是该网站的核心业务，您可以在搜索框中按条件检索，你想要预定的影厅的位置，当然，我们提供了定位功能，您可以点击侧边栏的location按钮，之后会弹出地图选项，你可以随意选择中国境内的位置，选择完成后，点击影厅选择页面中右上角的按钮，如图所示：</p><p><img src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/emailPic/61a130a6-8253-43bb-bfd2-ab23fd1b6d58.png\" alt=\"\" data-href=\"\" style=\"\"/></p><p>系统会为您自动推荐距离您较近的影厅，当然，目前梦影空间正逐步进行扩张，某些地区暂未开设影厅，敬请谅解</p><p>3、会员购买</p><p>本站会员可以用于福利减免等，具体规则键会员页面</p><p>4、支付下单</p><p>本店共提供了三种可购买的物品，为了防止用户在多个页面间频繁跳转，下单后，系统不会自动跳转到结账页面，当用户选择好所有需要购买的物品后，可前往我的订单页面，进行结账，您的所有支付记录会保存于此，需要注意的是，本店为了防止用户频繁下单而不进行结账，导致出现大量无效订单，系统设置了下单后15min后自动删除订单的功能，当然，对于需要审核的包厢订单，会在审核通过后开始计时</p><p>5、申诉</p><p>若您对于本店服务有任何的不满意，可进行申诉，我们将尽快为您解决问题</p><p>6、联系方式</p><p>3543523306@qq.com</p><p>您在本店遇到困难，无法解决，欢迎致电，对此造成的不便，敬请谅解</p>',1,'2025-03-17 13:40:16','2025-03-17 18:51:25',0),(3,1,'<p>1、电影选择</p><p>如图所示：</p><p><img src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/emailPic/80f5afff-dfe0-40b4-8158-7a0d31af8bd0.png\" alt=\"\" data-href=\"\" style=\"\"/></p><p>在电影资源页面选择一部您想要观看的影片，进入详情页面，点击我要观看，该电影将被自动添加到片单，下次预定包厢时，该电影会自动加入到订单信息中，如下图：</p><p><img src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/emailPic/f986041c-329c-4288-b8be-0a40b4e2dc0b.png\" alt=\"\" data-href=\"\" style=\"\"/></p><p>2、包厢选择</p><p>包厢选择是该网站的核心业务，您可以在搜索框中按条件检索，你想要预定的影厅的位置，当然，我们提供了定位功能，您可以点击侧边栏的location按钮，之后会弹出地图选项，你可以随意选择中国境内的位置，选择完成后，点击影厅选择页面中右上角的按钮，如图所示：</p><p><img src=\"https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/emailPic/61a130a6-8253-43bb-bfd2-ab23fd1b6d58.png\" alt=\"\" data-href=\"\" style=\"\"/></p><p>系统会为您自动推荐距离您较近的影厅，当然，目前梦影空间正逐步进行扩张，某些地区暂未开设影厅，敬请谅解</p><p>3、会员购买</p><p>本站会员可以用于福利减免等，具体规则键会员页面</p><p>4、支付下单</p><p>本店共提供了三种可购买的物品，为了防止用户在多个页面间频繁跳转，下单后，系统不会自动跳转到结账页面，当用户选择好所有需要购买的物品后，可前往我的订单页面，进行结账，您的所有支付记录会保存于此，需要注意的是，本店为了防止用户频繁下单而不进行结账，导致出现大量无效订单，系统设置了下单后15min后自动删除订单的功能，当然，对于需要审核的包厢订单，会在审核通过后开始计时</p><p>5、申诉</p><p>若您对于本店服务有任何的不满意，可进行申诉，我们将尽快为您解决问题</p><p>6、联系方式</p><p>3543523306@qq.com</p><p>您在本店遇到困难，无法解决，欢迎致电，对此造成的不便，敬请谅解</p>',0,'2025-03-17 13:47:38',NULL,0);
/*!40000 ALTER TABLE `user_appeal` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_memebership`
--

DROP TABLE IF EXISTS `user_memebership`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_memebership` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `userId` int NOT NULL COMMENT '谁的会员',
  `membership_type` tinyint NOT NULL COMMENT '会员类型，冗余字段',
  `membership_id` int NOT NULL COMMENT '哪种会员',
  `past_time` datetime NOT NULL COMMENT '给会员的过期时间',
  `membership_number` varchar(255) DEFAULT NULL COMMENT '会员号',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户-会员表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_memebership`
--

LOCK TABLES `user_memebership` WRITE;
/*!40000 ALTER TABLE `user_memebership` DISABLE KEYS */;
/*!40000 ALTER TABLE `user_memebership` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_movierate`
--

DROP TABLE IF EXISTS `user_movierate`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_movierate` (
  `id` int NOT NULL AUTO_INCREMENT,
  `userId` int DEFAULT NULL COMMENT '哪个用户评的分',
  `movieId` int DEFAULT NULL COMMENT '评价的哪部电影',
  `rate` decimal(3,1) DEFAULT NULL COMMENT '评分',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='电影-用户评分中间表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_movierate`
--

LOCK TABLES `user_movierate` WRITE;
/*!40000 ALTER TABLE `user_movierate` DISABLE KEYS */;
INSERT INTO `user_movierate` VALUES (1,1,14,8.5),(2,1,120,9.5);
/*!40000 ALTER TABLE `user_movierate` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_topic_bookmarks`
--

DROP TABLE IF EXISTS `user_topic_bookmarks`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_topic_bookmarks` (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL COMMENT '哪个用户',
  `topic_id` int NOT NULL COMMENT '哪篇文章',
  `operation_time` datetime DEFAULT NULL COMMENT '收藏时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户与话题收藏的联系表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_topic_bookmarks`
--

LOCK TABLES `user_topic_bookmarks` WRITE;
/*!40000 ALTER TABLE `user_topic_bookmarks` DISABLE KEYS */;
INSERT INTO `user_topic_bookmarks` VALUES (3,1,4,'2025-04-02 14:55:39'),(4,1,3,'2025-04-02 15:10:10'),(5,3,2,'2025-04-03 14:53:32');
/*!40000 ALTER TABLE `user_topic_bookmarks` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_topic_like`
--

DROP TABLE IF EXISTS `user_topic_like`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_topic_like` (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL COMMENT '哪个用户',
  `topic_id` int NOT NULL COMMENT '哪个文章',
  `operation_time` datetime DEFAULT NULL COMMENT '点赞时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='话题点赞表，记录用户与话题之间的点赞关系';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_topic_like`
--

LOCK TABLES `user_topic_like` WRITE;
/*!40000 ALTER TABLE `user_topic_like` DISABLE KEYS */;
INSERT INTO `user_topic_like` VALUES (7,1,4,'2025-04-02 14:08:59'),(8,1,3,'2025-04-02 14:27:14'),(12,1,2,'2025-04-02 19:07:17'),(13,3,2,'2025-04-03 14:09:52'),(16,2,2,'2025-04-27 14:11:31');
/*!40000 ALTER TABLE `user_topic_like` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-09-08 13:28:30
