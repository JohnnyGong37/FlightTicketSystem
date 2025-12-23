-- MySQL dump 10.13  Distrib 8.0.43, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: flight
-- ------------------------------------------------------
-- Server version	8.0.43

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `admin`
--

DROP TABLE IF EXISTS `admin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `admin` (
  `id` varchar(50) NOT NULL,
  `password` varchar(45) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `admin`
--

LOCK TABLES `admin` WRITE;
/*!40000 ALTER TABLE `admin` DISABLE KEYS */;
INSERT INTO `admin` VALUES ('admin','admin');
/*!40000 ALTER TABLE `admin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orders` (
  `id` varchar(50) NOT NULL COMMENT '订单号ID',
  `user_id` varchar(255) NOT NULL COMMENT '用户ID',
  `flight_number` varchar(50) NOT NULL COMMENT '航班号',
  `departure_date` date NOT NULL COMMENT '起飞日期',
  `departure_time` time NOT NULL COMMENT '起飞时间',
  `departure_location` varchar(100) NOT NULL COMMENT '起飞地点',
  `arrival_location` varchar(100) NOT NULL COMMENT '降落地点',
  `order_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '下单时间',
  `status` varchar(20) NOT NULL DEFAULT '已预订' COMMENT '订单状态（已预订、已取消）',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_flight_number` (`flight_number`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orders`
--

LOCK TABLES `orders` WRITE;
/*!40000 ALTER TABLE `orders` DISABLE KEYS */;
INSERT INTO `orders` VALUES ('O1766046091363','2460607806@qq.com','CA1802','2025-12-18','08:00:00','北京','上海','2025-12-18 16:21:31','已预订'),('O1766375315866','2460607806@qq.com','CZ1809','2025-12-18','15:00:00','北京','上海','2025-12-22 11:48:36','已预订');
/*!40000 ALTER TABLE `orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ticket`
--

DROP TABLE IF EXISTS `ticket`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ticket` (
  `flight_number` varchar(50) NOT NULL COMMENT '航班号',
  `price` int NOT NULL COMMENT '票价',
  `departure_date` date NOT NULL COMMENT '起飞日期',
  `arrival_date` date NOT NULL COMMENT '降落日期',
  `departure_time` time NOT NULL COMMENT '起飞时间',
  `arrival_time` time NOT NULL COMMENT '降落时间',
  `departure_location` varchar(100) NOT NULL COMMENT '起飞地点',
  `arrival_location` varchar(100) NOT NULL COMMENT '降落地点',
  `remaining_seats` int DEFAULT '4',
  PRIMARY KEY (`flight_number`,`departure_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ticket`
--

LOCK TABLES `ticket` WRITE;
/*!40000 ALTER TABLE `ticket` DISABLE KEYS */;
INSERT INTO `ticket` VALUES ('BN9876',899,'2025-12-20','2025-12-20','02:30:00','03:30:00','北京','上海',5),('CA1801',850,'2025-12-18','2025-12-18','07:00:00','09:15:00','北京','上海',4),('CA1801',850,'2025-12-24','2025-12-24','06:00:00','08:30:00','北京','上海',180),('CA1802',880,'2025-12-18','2025-12-18','08:00:00','10:20:00','北京','上海',4),('CA1802',860,'2025-12-25','2025-12-25','06:00:00','08:30:00','北京','上海',185),('CA1803',890,'2025-12-24','2025-12-24','12:00:00','14:30:00','北京','上海',189),('CA1804',900,'2025-12-25','2025-12-25','12:00:00','14:30:00','北京','上海',195),('CA1805',920,'2025-12-24','2025-12-24','19:30:00','22:00:00','北京','上海',199),('CA1806',930,'2025-12-25','2025-12-25','19:30:00','22:00:00','北京','上海',205),('CA1807',1000,'2025-12-18','2025-12-18','13:00:00','15:45:00','北京','上海',4),('CA1810',1080,'2025-12-18','2025-12-18','16:00:00','18:00:00','北京','上海',3),('CA1901',860,'2025-12-19','2025-12-19','07:30:00','09:45:00','北京','上海',3),('CA1902',890,'2025-12-19','2025-12-19','08:30:00','10:50:00','北京','上海',4),('CA1907',1010,'2025-12-19','2025-12-19','13:30:00','16:15:00','北京','上海',4),('CA1910',1090,'2025-12-19','2025-12-19','16:30:00','18:30:00','北京','上海',4),('CZ1805',950,'2025-12-18','2025-12-18','11:00:00','13:35:00','北京','上海',4),('CZ1806',980,'2025-12-18','2025-12-18','12:00:00','14:40:00','北京','上海',4),('CZ1809',1050,'2025-12-18','2025-12-18','15:00:00','17:55:00','北京','上海',3),('CZ1905',960,'2025-12-19','2025-12-19','11:30:00','14:05:00','北京','上海',4),('CZ1906',990,'2025-12-19','2025-12-19','12:30:00','15:10:00','北京','上海',4),('CZ1909',1060,'2025-12-19','2025-12-19','15:30:00','18:25:00','北京','上海',4),('CZ3201',820,'2025-12-24','2025-12-24','09:00:00','11:30:00','北京','上海',150),('CZ3202',830,'2025-12-25','2025-12-25','09:00:00','11:30:00','北京','上海',155),('CZ3203',840,'2025-12-24','2025-12-24','16:00:00','18:30:00','北京','上海',180),('CZ3204',850,'2025-12-25','2025-12-25','16:00:00','18:30:00','北京','上海',185),('HU7801',760,'2025-12-24','2025-12-24','10:30:00','13:00:00','北京','上海',160),('HU7802',750,'2025-12-25','2025-12-25','10:30:00','13:00:00','北京','上海',165),('HU7803',770,'2025-12-24','2025-12-24','18:00:00','20:30:00','北京','上海',140),('HU7804',780,'2025-12-25','2025-12-25','18:00:00','20:30:00','北京','上海',145),('MU1803',900,'2025-12-18','2025-12-18','09:00:00','11:25:00','北京','上海',4),('MU1804',920,'2025-12-18','2025-12-18','10:00:00','12:30:00','北京','上海',4),('MU1808',1020,'2025-12-18','2025-12-18','14:00:00','16:50:00','北京','上海',3),('MU1903',910,'2025-12-19','2025-12-19','09:30:00','11:55:00','北京','上海',4),('MU1904',930,'2025-12-19','2025-12-19','10:30:00','13:00:00','北京','上海',5),('MU1908',1030,'2025-12-19','2025-12-19','14:30:00','17:20:00','北京','上海',4),('MU5101',780,'2025-12-24','2025-12-24','07:30:00','10:00:00','北京','上海',200),('MU5102',790,'2025-12-25','2025-12-25','07:30:00','10:00:00','北京','上海',195),('MU5103',800,'2025-12-24','2025-12-24','14:00:00','16:30:00','北京','上海',170),('MU5104',810,'2025-12-25','2025-12-25','14:00:00','16:30:00','北京','上海',175),('MU5105',810,'2025-12-24','2025-12-24','21:00:00','23:30:00','北京','上海',150),('MU5106',820,'2025-12-25','2025-12-25','21:00:00','23:30:00','北京','上海',155);
/*!40000 ALTER TABLE `ticket` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `id` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `password` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES ('2460607806@qq.com','422624zhao'),('suxahb@gmail.com','123456'),('test@example.com','123456');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-12-23 16:38:43
