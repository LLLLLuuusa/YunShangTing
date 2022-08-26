/*
SQLyog Ultimate v13.1.1 (64 bit)
MySQL - 5.5.28 : Database - rentalparking
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`rentalparking` /*!40100 DEFAULT CHARACTER SET utf8 */;

USE `rentalparking`;

/*Table structure for table `hirestable` */

DROP TABLE IF EXISTS `hirestable`;

CREATE TABLE `hirestable` (
  `Local` varchar(20) DEFAULT NULL,
  `Village` int(10) DEFAULT NULL,
  `Region` varchar(40) DEFAULT NULL,
  `Time` int(10) DEFAULT NULL,
  `HID` int(11) NOT NULL AUTO_INCREMENT,
  PRIMARY KEY (`HID`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

/*Data for the table `hirestable` */

insert  into `hirestable`(`Local`,`Village`,`Region`,`Time`,`HID`) values 
('北京',1,'地下',1,1),
('上海',2,'地府',2,2);

/*Table structure for table `user_hire` */

DROP TABLE IF EXISTS `user_hire`;

CREATE TABLE `user_hire` (
  `UID` int(11) NOT NULL,
  `HID` int(11) NOT NULL,
  PRIMARY KEY (`UID`,`HID`),
  KEY `user_hire_ibfk_2` (`HID`),
  CONSTRAINT `user_hire_ibfk_1` FOREIGN KEY (`UID`) REFERENCES `userstable` (`UID`),
  CONSTRAINT `user_hire_ibfk_2` FOREIGN KEY (`HID`) REFERENCES `hirestable` (`HID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Data for the table `user_hire` */

insert  into `user_hire`(`UID`,`HID`) values 
(1,1);

/*Table structure for table `userstable` */

DROP TABLE IF EXISTS `userstable`;

CREATE TABLE `userstable` (
  `UID` int(11) NOT NULL AUTO_INCREMENT,
  `licenseNumber` varchar(10) DEFAULT NULL,
  `Password` varchar(20) DEFAULT NULL,
  `Email` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`UID`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8;

/*Data for the table `userstable` */

insert  into `userstable`(`UID`,`licenseNumber`,`Password`,`Email`) values 
(1,'闽A88888','123456','123@123.com'),
(2,'贵A88888','123456','1904269603@qq.com'),
(3,'闽A66666','123456a','1904269603@qq.com'),
(4,'闽A33333','123456a','1904269603@qq.com'),
(5,'闽A77777','123456a','1904269603@qq.com');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
