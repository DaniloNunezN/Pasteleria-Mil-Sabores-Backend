-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: localhost    Database: mil_sabores
-- ------------------------------------------------------
-- Server version	8.0.44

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
-- Current Database: `mil_sabores`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `mil_sabores` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `mil_sabores`;

--
-- Table structure for table `boleta`
--

DROP TABLE IF EXISTS `boleta`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `boleta` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `estado` varchar(255) NOT NULL,
  `fecha` datetime(6) NOT NULL,
  `total` decimal(12,2) NOT NULL,
  `usuario_id` bigint NOT NULL,
  `cupon` varchar(50) DEFAULT NULL,
  `descuento` decimal(12,2) DEFAULT NULL,
  `subtotal` decimal(12,2) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK62vn7tni2jyc0y0xv0ewyb6sj` (`usuario_id`),
  CONSTRAINT `FK62vn7tni2jyc0y0xv0ewyb6sj` FOREIGN KEY (`usuario_id`) REFERENCES `usuario` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `boleta`
--

LOCK TABLES `boleta` WRITE;
/*!40000 ALTER TABLE `boleta` DISABLE KEYS */;
INSERT INTO `boleta` VALUES (1,'PENDIENTE','2026-12-01 21:34:22.117148',55000.00,1,NULL,NULL,NULL),(4,'PENDIENTE','2026-12-01 23:27:03.464273',5000.00,1,NULL,NULL,NULL),(5,'PENDIENTE','2026-12-02 00:00:43.506268',4500.00,1,'FELICES50',500.00,5000.00);
/*!40000 ALTER TABLE `boleta` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `categoria`
--

DROP TABLE IF EXISTS `categoria`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `categoria` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `nombre` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK35t4wyxqrevf09uwx9e9p6o75` (`nombre`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `categoria`
--

LOCK TABLES `categoria` WRITE;
/*!40000 ALTER TABLE `categoria` DISABLE KEYS */;
INSERT INTO `categoria` VALUES (4,'Pastelería Tradicional'),(2,'Postres Individuales'),(3,'Productos Sin Azúcar'),(1,'Productos Sin Gluten'),(5,'Productos Vegana'),(8,'Tortas Circulares'),(6,'Tortas Cuadradas'),(7,'Tortas Especiales');
/*!40000 ALTER TABLE `categoria` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `detalle_boleta`
--

DROP TABLE IF EXISTS `detalle_boleta`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalle_boleta` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cantidad` int NOT NULL,
  `precio_unitario` decimal(12,2) NOT NULL,
  `subtotal` decimal(12,2) NOT NULL,
  `boleta_id` bigint NOT NULL,
  `producto_codigo` varchar(20) NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK6ao8lmippvqnncrgwnfjjch18` (`boleta_id`),
  KEY `FKe2yvxxfswwv4duilyp5cc11b2` (`producto_codigo`),
  CONSTRAINT `FK6ao8lmippvqnncrgwnfjjch18` FOREIGN KEY (`boleta_id`) REFERENCES `boleta` (`id`),
  CONSTRAINT `FKe2yvxxfswwv4duilyp5cc11b2` FOREIGN KEY (`producto_codigo`) REFERENCES `producto` (`codigo`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detalle_boleta`
--

LOCK TABLES `detalle_boleta` WRITE;
/*!40000 ALTER TABLE `detalle_boleta` DISABLE KEYS */;
INSERT INTO `detalle_boleta` VALUES (1,1,45000.00,45000.00,1,'TC001'),(2,2,5000.00,10000.00,1,'PI001'),(5,1,5000.00,5000.00,4,'PI001'),(6,1,5000.00,5000.00,5,'PI001');
/*!40000 ALTER TABLE `detalle_boleta` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `producto`
--

DROP TABLE IF EXISTS `producto`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `producto` (
  `codigo` varchar(20) NOT NULL,
  `categoria` varchar(255) DEFAULT NULL,
  `descripcion` varchar(2000) DEFAULT NULL,
  `imagen` varchar(1000) DEFAULT NULL,
  `nombre` varchar(255) NOT NULL,
  `precio` decimal(12,2) NOT NULL,
  `stock` int DEFAULT NULL,
  `stock_critico` int DEFAULT NULL,
  `categoria_id` bigint DEFAULT NULL,
  PRIMARY KEY (`codigo`),
  KEY `fk_producto_categoria` (`categoria_id`),
  CONSTRAINT `fk_producto_categoria` FOREIGN KEY (`categoria_id`) REFERENCES `categoria` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `producto`
--

LOCK TABLES `producto` WRITE;
/*!40000 ALTER TABLE `producto` DISABLE KEYS */;
INSERT INTO `producto` VALUES ('PG001','Productos Sin Gluten','Rico y denso, este brownie es perfecto para quienes necesitan evitar el gluten sin sacrificar el sabor.','https://images.unsplash.com/photo-1606313564200-e75d5e30476c?w=500','Brownie Sin Gluten',4000.00,14,3,1),('PG002','Productos Sin Gluten','Suave y esponjoso, ideal para sandwiches o para acompañar cualquier comida.','https://images.unsplash.com/photo-1589367920969-ab8e050bbb04?w=500','Pan Sin Gluten',3500.00,18,4,1),('PI001','Postres Individuales','Postre individual cremoso y suave, hecho con chocolate de alta calidad, ideal para los amantes del chocolate.','https://images.unsplash.com/photo-1673551494277-92204546b504?w=500','Mousse de Chocolate',5000.00,16,5,2),('PI002','Postres Individuales','Un postre italiano individual con capas de café, mascarpone y cacao, perfecto para finalizar cualquier comida.','https://plus.unsplash.com/premium_photo-1695028378225-97fbe39df62a?w=500','Tiramisú Clásico',5500.00,15,4,2),('PSA001','Productos Sin Azúcar','Torta ligera y deliciosa, endulzada naturalmente, ideal para quienes buscan opciones más saludables.','https://images.unsplash.com/photo-1668887461930-44237b5eb558?w=500','Torta Sin Azúcar de Naranja',48000.00,6,2,3),('PSA002','Productos Sin Azúcar','Suave y cremoso, este cheesecake es una opción perfecta para disfrutar sin culpa.','https://images.unsplash.com/photo-1533134242443-d4fd215305ad?w=500','Cheesecake Sin Azúcar',47000.00,5,1,3),('PT001','Pastelería Tradicional','Pastelería tradicional rellena de manzanas especiadas, perfecta para un dulce desayuno o merienda.','https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRJs3__ovLHyOIO10JTwr07sTyiQjkSTfU20laVGrqp8lCdMZBLQoHg-30&s=10','Empanada de Manzana',3000.00,25,5,4),('PT002','Pastelería Tradicional','Tradicional tarta española hecha con almendras, azúcar, y huevos, una delicia para los amantes de los postres clásicos.','https://cdn.pixabay.com/photo/2021/12/28/22/28/tarta-6900298_1280.jpg','Tarta de Santiago',6000.00,10,2,4),('PV001','Productos Vegana','Torta de chocolate húmeda y deliciosa, hecha sin productos de origen animal, perfecta para veganos.','https://images.unsplash.com/photo-1586985289688-ca3cf47d3e6e?w=500','Torta Vegana de Chocolate',50000.00,8,2,5),('PV002','Productos Vegana','Crujientes y sabrosas, estas galletas son una excelente opción para un snack saludable y vegano.','https://images.unsplash.com/photo-1499636136210-6f4ee915583e?w=500','Galletas Veganas de Avena',4500.00,30,6,5),('TC001','Tortas Cuadradas','Deliciosa torta de chocolate con capas de ganache y un toque de avellanas. Personalizable con mensajes especiales.','https://images.unsplash.com/photo-1761637597044-d2eb3b989c78?w=500','Torta Cuadrada de Chocolate',45000.00,9,2,6),('TC002','Tortas Cuadradas','Una mezcla de frutas frescas y crema chantilly sobre un suave bizcocho de vainilla, ideal para celebraciones.','https://cdn.pixabay.com/photo/2022/06/24/15/41/delicious-7281894_1280.jpg','Torta Cuadrada de Frutas',50000.00,8,2,6),('TE001','Tortas Especiales','Diseñada especialmente para celebraciones, personalizable con decoraciones y mensajes únicos.','https://cdn.pixabay.com/photo/2023/04/24/16/50/cake-7948556_1280.jpg','Torta Especial de Cumpleaños',55000.00,5,1,7),('TE002','Tortas Especiales','Elegante y deliciosa, esta torta está diseñada para ser el centro de atención en cualquier boda.','https://images.unsplash.com/photo-1604702433171-33756f3f3825?w=500','Torta Especial de Boda',60000.00,3,1,7),('TT001','Tortas Circulares','Bizcocho de vainilla clásico relleno con crema pastelera y cubierto con un glaseado dulce, perfecto para cualquier ocasión.','https://images.unsplash.com/photo-1692640848099-325af9b3f75f?w=500','Torta Circular de Vainilla',40000.00,12,3,8),('TT002','Tortas Circulares','Torta tradicional chilena con manjar y nueces, un deleite para los amantes de los sabores dulces y clásicos.','https://images.unsplash.com/photo-1588195538326-c5b1e9f80a1b?w=500','Torta Circular de Manjar',42000.00,7,2,8);
/*!40000 ALTER TABLE `producto` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `activo` bit(1) DEFAULT NULL,
  `apellido` varchar(255) DEFAULT NULL,
  `direccion` varchar(255) DEFAULT NULL,
  `email` varchar(255) NOT NULL,
  `nombre` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `rol` varchar(255) NOT NULL,
  `telefono` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK5171l57faosmj8myawaucatdw` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (1,_binary '','Prueba','Santiago','cliente@milsabores.cl','Cliente','$2a$10$Gfp10TVFnJY5XVEh68n9Dem98BdgDuyzpOWZMsRy99lwbiz.2Afpi','CLIENTE','912345678'),(2,_binary '','Mil Sabores','Santiago','admin@milsabores.cl','Administrador','$2a$10$NyHQ6KhkKqtI83hmR.8dEOoMZPFR6HNzFVCevIgFIMjKjO40Ypuym','ADMINISTRADOR','912345678'),(3,_binary '','Mil Sabores','Santiago','vendedor@milsabores.cl','Vendedor','$2a$10$kWQOzucVgMDk6A3fF6uJyOFiXKF4ejV88POHKU61Jh5qGPhdLnuTK','VENDEDOR','912345678');
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-02  0:10:03
