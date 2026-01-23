-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: localhost    Database: ngohoanggiangmodule3test
-- ------------------------------------------------------
-- Server version	8.0.44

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
-- Table structure for table `matbang`
--

DROP TABLE IF EXISTS `matbang`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `matbang` (
  `ma_mat_bang` varchar(10) NOT NULL,
  `trang_thai` enum('Trống','Hạ tầng','Đầy đủ') NOT NULL,
  `dien_tich` float DEFAULT NULL,
  `tang` enum('1','2','3','4','5','6','7','8','9','10','11','12','13','14','15') NOT NULL,
  `loai_mat_bang` enum('Văn phòng chia sẻ','Văn phòng trọn gói') NOT NULL,
  `gia_tien` bigint DEFAULT NULL,
  `ngay_bat_dau` date NOT NULL,
  `ngay_ket_thuc` date NOT NULL,
  PRIMARY KEY (`ma_mat_bang`),
  CONSTRAINT `chk_dien_tich` CHECK ((`dien_tich` > 20)),
  CONSTRAINT `chk_gia` CHECK ((`gia_tien` > 1000000)),
  CONSTRAINT `chk_tang` CHECK ((`tang` between 1 and 15)),
  CONSTRAINT `matbang_chk_1` CHECK ((`dien_tich` > 20)),
  CONSTRAINT `matbang_chk_2` CHECK ((`tang` between 1 and 15)),
  CONSTRAINT `matbang_chk_3` CHECK ((`gia_tien` > 1000000))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `matbang`
--

LOCK TABLES `matbang` WRITE;
/*!40000 ALTER TABLE `matbang` DISABLE KEYS */;
INSERT INTO `matbang` VALUES ('mb001','Hạ tầng',100,'10','Văn phòng chia sẻ',2000000,'2025-06-01','2025-12-02');
/*!40000 ALTER TABLE `matbang` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-01-23 21:04:42
