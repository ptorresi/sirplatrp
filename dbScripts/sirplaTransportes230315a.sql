-- MySQL dump 10.13  Distrib 8.0.21, for Win64 (x86_64)
--
-- Host: 168.181.184.162    Database: transportedesarrollo
-- ------------------------------------------------------
-- Server version	8.0.32-0ubuntu0.20.04.2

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
-- Table structure for table `choferes`
--

DROP TABLE IF EXISTS `choferes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `choferes` (
  `idChoferes` varchar(50) NOT NULL,
  `Nombre` varchar(45) NOT NULL,
  `Apellido` varchar(45) NOT NULL,
  `NroRegistro` varchar(20) NOT NULL,
  `Categoria` varchar(5) NOT NULL,
  `Vencimiento` date NOT NULL,
  `Email` varchar(60) DEFAULT NULL,
  `Calle` varchar(45) DEFAULT NULL,
  `Numero` varchar(20) DEFAULT NULL,
  `Piso` varchar(3) DEFAULT NULL,
  `Dto` varchar(3) DEFAULT NULL,
  `CodPost` varchar(10) DEFAULT NULL,
  `Localidad` varchar(45) DEFAULT NULL,
  `Provincia` varchar(45) DEFAULT NULL,
  `Pais` varchar(45) DEFAULT NULL,
  `IdUbicacion` varchar(50) NOT NULL,
  `UserName` varchar(10) NOT NULL,
  `IdEmpresa` varchar(50) NOT NULL,
  `Telefono` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`idChoferes`),
  UNIQUE KEY `idChoferes_UNIQUE` (`idChoferes`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 COMMENT='Tabla Choferes';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `choferes`
--

LOCK TABLES `choferes` WRITE;
/*!40000 ALTER TABLE `choferes` DISABLE KEYS */;
INSERT INTO `choferes` VALUES ('927929e3-324a-44b4-83fb-c683180ca4bc','ak','af','4567','1','2022-10-18','alvaro@gmail.com','2','2','22','212','1','Lomas del Mirador','corrientes','Argentina','0001','PTORRESI','0001','112'),('98620e3a-ea04-425f-96d1-2f31ce67fdb2','12','1','21','1','2023-02-20','2@hotmail.com','1','1','1','1','1','Lomas del Mirador','corrientes','Argentina','0001','PTORRESI','0001','1'),('a8e0dd2b-2eb0-481f-8773-e5d021778584','Alvaro','dom','210','2','2022-10-04','alvaro@gmail.com','2','26/6','1','1','1221','Lomas del Mirador','2121','Argentina','0001','PTORRESI','0001','4659 0210'),('b541ff25-8f74-461d-8afc-aca20f02344b','Juan','Mingone','saassa','21','2023-02-13','22@gmail.com','Bolivar','211221','111','1','1221','22121','212121','Argentina','0001','PTORRESI','0001','2128'),('ca4ec500-cc3a-4d29-9f26-f9f937fdb2c0','julian','ass','22','2','2023-02-01','ImBatman@gmail.com','1','26/6','21','1','1221','Lomas del Mirador','2121','2121','0001','PTORRESI','0001','111'),('f6d65d1f-b20d-4dc9-a5bf-063d1256f4af','sasasasa','aaaa','22','hola','2023-02-20','saas@gmail.com','3','3','3','1','2121','Lomas del Mirador','Buenos Aires','2121','0001','PTORRESI','0001','2128');
/*!40000 ALTER TABLE `choferes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `clientes`
--

DROP TABLE IF EXISTS `clientes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `clientes` (
  `idCliente` varchar(50) NOT NULL,
  `Nombre` varchar(60) NOT NULL,
  `Apellido` varchar(45) DEFAULT '',
  `Telefono` varchar(45) DEFAULT NULL,
  `Email` varchar(60) DEFAULT NULL,
  `Calle` varchar(45) DEFAULT NULL,
  `Numero` varchar(20) DEFAULT NULL,
  `Piso` varchar(3) DEFAULT NULL,
  `Dto` varchar(3) DEFAULT NULL,
  `CodPost` varchar(10) DEFAULT NULL,
  `Localidad` varchar(45) DEFAULT NULL,
  `Provincia` varchar(45) DEFAULT NULL,
  `Pais` varchar(45) DEFAULT NULL,
  `CondicionIva` varchar(2) DEFAULT 'CF',
  `Documento` varchar(13) NOT NULL,
  `NombreFantasia` varchar(45) DEFAULT NULL,
  `TipoDoc` varchar(4) DEFAULT NULL,
  `id_empresa` varchar(50) NOT NULL,
  `id_Ubicacion` varchar(50) NOT NULL DEFAULT '',
  `userName` varchar(10) NOT NULL DEFAULT '',
  PRIMARY KEY (`idCliente`),
  UNIQUE KEY `idCliente_UNIQUE` (`idCliente`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 COMMENT='Datos del Cliente';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `clientes`
--

LOCK TABLES `clientes` WRITE;
/*!40000 ALTER TABLE `clientes` DISABLE KEYS */;
INSERT INTO `clientes` VALUES ('216e4c41-f0a0-4f57-89ea-8359571bb8cc','Juan Pablo','Torresi','222222','g@gmail.cpm','ssaassasaas','212','212','212','1706','Lomas del Mirador','Buenos Aires','Argentina','CF','212212121',NULL,'DNI','0001','0001','PTORRESI'),('218811e7-34ab-483f-9852-a6269cafc6c3','julian','catram','21212121','saas@gmail.com','Bolivar','2121','111','311','1234','Lomas del Mirador','corrientes','Argentina','EX','2121212112',NULL,'DNI','0001','0001','PTORRESI'),('9fa113fc-fa35-4520-acf0-6bbcd20657da','Pablo','Torresi','01159758893','pmtorresi@gmail.com','Colon','2124','pb','3','1750','Lomas del Mirador','Buenos Aires','Argentina','CF','22448911',NULL,'DNI','0001','0001','PTORRESI'),('d8bee18d-8238-4c3b-a139-c1e7bf3104c8','asassa','sasasasa','111','js@gmail.com','1221','2','2','1','1234','2121','bs as','Argentina','MO','1',NULL,'PSP','0001','0001','PTORRESI');
/*!40000 ALTER TABLE `clientes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `empresas`
--

DROP TABLE IF EXISTS `empresas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `empresas` (
  `id_empresa` varchar(50) NOT NULL,
  `nombre` varchar(60) NOT NULL,
  `identificador` varchar(10) NOT NULL,
  PRIMARY KEY (`id_empresa`),
  UNIQUE KEY `UK_tdtlvgv5tt6003wnalmdd5p4b` (`nombre`),
  UNIQUE KEY `UK_6o6wh641j1uf3t8j5i9xeh53d` (`identificador`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `empresas`
--

LOCK TABLES `empresas` WRITE;
/*!40000 ALTER TABLE `empresas` DISABLE KEYS */;
INSERT INTO `empresas` VALUES ('0001','Transporte Padrino','Padrino'),('0002','Conectar a lo Grande','Contalog');
/*!40000 ALTER TABLE `empresas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `listaprecio`
--

DROP TABLE IF EXISTS `listaprecio`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `listaprecio` (
  `idlistaprecio` varchar(50) NOT NULL,
  `nombre` varchar(45) NOT NULL,
  `fechaCreacion` date NOT NULL,
  `Estado` tinyint NOT NULL,
  `idUsuario` varchar(50) NOT NULL,
  `idEmpresa` varchar(50) NOT NULL,
  `idUbicacion` varchar(50) NOT NULL,
  PRIMARY KEY (`idlistaprecio`),
  UNIQUE KEY `idlistaprecio_UNIQUE` (`idlistaprecio`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 COMMENT='Listas de Precios	';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `listaprecio`
--

LOCK TABLES `listaprecio` WRITE;
/*!40000 ALTER TABLE `listaprecio` DISABLE KEYS */;
INSERT INTO `listaprecio` VALUES ('0001','LISTA NUEVA','2023-02-13',0,'1','0001','0001'),('0002','OTRA LISTA','2023-02-13',0,'1','0001','0001'),('0ded627e-2e45-4717-bb58-88c48258a145','Nueva Lista Clonada','2023-03-14',0,'1','0001','0001'),('14809f36-48ef-4f1b-bb96-b93d96e37282','Nueva Lista Clonada','2023-03-14',0,'1','0001','0001'),('4cb33826-8a33-4e88-8122-cf96dca87794','Nueva Lista Clonada','2023-03-14',0,'1','0001','0001'),('57ebf052-1534-45ab-b23e-a3c32fd8719c','Nueva Lista Clonada','2023-03-14',0,'1','0001','0001'),('5efa1b70-4bb0-40a6-9e81-1055b8190af2','Nueva Lista Clonada','2023-03-14',0,'1','0001','0001'),('60c0d1cf-9e19-480e-81bd-0331fd6a533f','LOLOLO','2015-05-06',0,'1','0001','0001'),('660f3143-0b25-4b67-b4a2-55da8779c310','Nueva Lista Clonada','2023-03-14',0,'1','0001','0001'),('6ba9458d-9b19-40ee-b7f1-50d686081169','Nueva Lista Clonada','2023-03-14',0,'1','0001','0001'),('6d2b7fa1-a023-4db7-98a2-ca338e4d0922','Nueva Lista Clonada','2023-03-14',0,'1','0001','0001'),('9ac6f68d-ca14-4642-9a38-f014819ce1be','prueba 21','2023-03-14',0,'1','0001','0001'),('f02dd80e-57d9-4780-9421-519d9d4e6fa2','Nueva Lista Clonada','2023-03-14',0,'1','0001','0001');
/*!40000 ALTER TABLE `listaprecio` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `listapreciodet`
--

DROP TABLE IF EXISTS `listapreciodet`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `listapreciodet` (
  `idlistaPrecioDet` varchar(50) NOT NULL,
  `IdListaPrecio` varchar(50) DEFAULT NULL,
  `limiteMin` double DEFAULT NULL,
  `limiteMax` double DEFAULT NULL,
  `tipoMagnitud` varchar(1) DEFAULT NULL,
  `precio` double DEFAULT NULL,
  `esFragil` tinyint DEFAULT '0',
  `impuesto1` double DEFAULT NULL,
  `impuesto2` double DEFAULT NULL,
  `precioTotal` double DEFAULT NULL,
  PRIMARY KEY (`idlistaPrecioDet`),
  UNIQUE KEY `idlistaPrecioDet_UNIQUE` (`idlistaPrecioDet`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `listapreciodet`
--

LOCK TABLES `listapreciodet` WRITE;
/*!40000 ALTER TABLE `listapreciodet` DISABLE KEYS */;
INSERT INTO `listapreciodet` VALUES ('0001','0001',0,10,'K',200,0,NULL,NULL,NULL),('0002','0001',10.1,15,'K',250,0,NULL,NULL,NULL),('0003','0001',15.1,20,'K',300,0,NULL,NULL,NULL),('0004','0001',0,5,'V',250,0,NULL,NULL,NULL),('0005','0001',5.1,10,'V',360,0,NULL,NULL,NULL),('0006','0001',10.1,15,'V',480,0,NULL,NULL,NULL),('00709673-5a1c-40a7-89b6-cb4f4cd4f112','660f3143-0b25-4b67-b4a2-55da8779c310',0,10,'1',250.5,0,10.5,1.5,0),('05db4cc6-fd94-4307-ac35-3942bc62e735','57ebf052-1534-45ab-b23e-a3c32fd8719c',15.1,20,'K',300,0,0,0,0),('097fe0ec-d115-4dfe-93ba-dec8dd3b0c61','0001',1,1,'2',1,1,1,1,0),('0bc760d2-5507-42f6-96a9-a37102db5767','f02dd80e-57d9-4780-9421-519d9d4e6fa2',210,211,'2',538,1,1,100,0),('0e443e08-cf19-4cf8-8e4e-87642dde2dc7','57ebf052-1534-45ab-b23e-a3c32fd8719c',3,200,'1',210,1,21,0,0),('0f4133a3-ec58-4692-8b92-4d62a2c44c4a','0002',1,2,'2',2121,0,65,112,0),('1302c7ca-3274-4fad-823f-4e3e96d522ac','0001',3,200,'1',210,1,21,0,0),('1525ae1f-3d3c-49fd-98aa-9a10259e55c0','f02dd80e-57d9-4780-9421-519d9d4e6fa2',1,12,'1',399,0,23,5,0),('1b9b4925-f08f-4363-a507-348bbdb9498d','f02dd80e-57d9-4780-9421-519d9d4e6fa2',3,200,'1',210,1,21,0,0),('1cdc0a06-d456-401a-9836-df6625dd606d','0002',0,10,'1',250.5,0,10.5,1.5,0),('1e08970d-bdfa-4227-b4a5-4a605ec8ccec','a533e2a2-c7eb-43c9-ab94-34108a23e216',5.1,10,'V',360,0,0,0,0),('24307b13-8540-4d5b-b5f2-4f985bbaf025','6ba9458d-9b19-40ee-b7f1-50d686081169',0,10,'1',250.5,0,10.5,1.5,0),('25b0c3ca-def7-4409-b7bb-47e8b3cb02d6','57ebf052-1534-45ab-b23e-a3c32fd8719c',1,1,'2',1,1,1,1,0),('25b9aad2-d1c4-4809-b898-5106963c4517','57ebf052-1534-45ab-b23e-a3c32fd8719c',30,40,'3',1500,1,21,1.5,5678),('276c9c57-6bcf-4636-abd1-9c96fd04d562','f02dd80e-57d9-4780-9421-519d9d4e6fa2',10.1,15,'V',480,0,0,0,0),('2869ce34-ce8b-4fd1-9d10-c05f7ec9aa73','57ebf052-1534-45ab-b23e-a3c32fd8719c',10.1,15,'K',250,0,0,0,0),('2d2ed0f6-a536-4ee9-b929-fe366a38a97f','f02dd80e-57d9-4780-9421-519d9d4e6fa2',90,100,'2',300,1,21,1,0),('2e2ae83e-eb01-4cb3-8019-5cfac3a166f5','f02dd80e-57d9-4780-9421-519d9d4e6fa2',1,2,'1',121,1,222,2,0),('303207ca-3010-4a75-87ea-6fc2f64fa76d','f02dd80e-57d9-4780-9421-519d9d4e6fa2',1,2,'1',1212,1,0,21,0),('30b27908-abeb-42db-84f8-44ad7ec70fae','a533e2a2-c7eb-43c9-ab94-34108a23e216',210,211,'2',538,1,1,100,0),('338e57b0-2cda-4cc8-afb8-5308b2d3fd5e','a533e2a2-c7eb-43c9-ab94-34108a23e216',0,5,'V',250,0,0,0,0),('3681aab0-4ae5-4301-8463-7358819e3979','a533e2a2-c7eb-43c9-ab94-34108a23e216',30,40,'3',1500,1,21,1.5,5678),('381cd341-e655-47a8-b11e-1e1e67cf1108','0002',15.1,20,'2',352.1,0,21,1.5,0),('39638639-c9f2-4e88-b5a0-f9d841ebcbd2','6ba9458d-9b19-40ee-b7f1-50d686081169',1,2,'2',211111,0,65,112,0),('3a833cdd-563e-45c7-a4cc-1f32a4e02c68','a533e2a2-c7eb-43c9-ab94-34108a23e216',1,12,'1',144,0,5,1,152.712),('3b77eca3-a15b-4668-9a08-6feba0336688','a533e2a2-c7eb-43c9-ab94-34108a23e216',0,10,'K',200,0,0,0,0),('3d53020d-3ffb-4e82-bd58-2ec63f1960aa','57ebf052-1534-45ab-b23e-a3c32fd8719c',1,1,'2',1,1,1,1,0),('3e7f3695-9266-4933-b897-bc37932d4332','a533e2a2-c7eb-43c9-ab94-34108a23e216',1,12,'1',399,0,23,5,0),('3ea34f6c-b09b-4969-aab9-5065c3603149','0001',10,1,'2',12,0,21,54,0),('3eb40c34-435f-4f33-8169-5b03c8b0ed5d','0001',1,1,'1',100,0,21,1,0),('424ebf41-fb4f-4130-9f5d-2c5534114b33','0001',1,1,'2',1,1,1,1,0),('42ba5b62-4aef-41c2-9817-08c9c43b21be','0001',1,2,'1',121,1,222,2,0),('47ca9d3e-399b-4a6b-9240-2a9599737107','f02dd80e-57d9-4780-9421-519d9d4e6fa2',0,10,'1',252,0,21,1.5,0),('4cb54cd9-298c-4793-a585-73da56630d17','0002',1,2,'2',211111,0,65,112,0),('52ca12a6-3945-4c6c-8cd4-034d1b1acce9','f02dd80e-57d9-4780-9421-519d9d4e6fa2',10,1,'2',12,0,21,54,0),('53727e6f-bed7-4686-97a1-5fc0c5872d78','f02dd80e-57d9-4780-9421-519d9d4e6fa2',1,1,'2',1,1,1,1,0),('5d6a1d28-f655-4089-80e2-bff6b652a003','dfc82e69-46c0-4c13-b8d0-f2db24108961',15.1,20,'2',352.1,0,21,1.5,0),('5eaf3c92-0c04-4a0a-83ee-4003a48501dc','f02dd80e-57d9-4780-9421-519d9d4e6fa2',10.1,15,'K',250,0,0,0,0),('5ef0f6d3-bb2e-434a-81cd-eb1c34fba3b4','f02dd80e-57d9-4780-9421-519d9d4e6fa2',5.1,10,'V',360,0,0,0,0),('60800b51-3c55-42b9-b2c6-972355c8a75f','a533e2a2-c7eb-43c9-ab94-34108a23e216',1,2,'1',1212,1,0,21,0),('64765c45-6323-4c4b-a06b-426a21eccbc5','57ebf052-1534-45ab-b23e-a3c32fd8719c',0,10,'K',200,0,0,0,0),('64e98345-4e13-4ade-bc6e-14b900d48f58','a533e2a2-c7eb-43c9-ab94-34108a23e216',0,10,'1',252,0,21,1.5,0),('65edd051-2f8f-4355-aab2-956bf1fb1273','f02dd80e-57d9-4780-9421-519d9d4e6fa2',1,1,'1',100,0,21,1,0),('6cc443a3-29cf-40ba-8265-31ed040a87c5','b9cd684f-f401-4798-aa04-9066489bc642',0,20,'1',25,0,21,1,0),('796b0685-17ed-4d53-80ce-b5102e083cc5','57ebf052-1534-45ab-b23e-a3c32fd8719c',90,100,'2',300,1,21,1,0),('797c13ae-a486-4fc2-802b-4e08aaa128dd','dfc82e69-46c0-4c13-b8d0-f2db24108961',1,2,'2',2121,0,65,112,0),('7a1b596b-fe6f-4a80-9110-9019ed34a4ed','6ba9458d-9b19-40ee-b7f1-50d686081169',15.1,20,'2',352.1,0,21,1.5,0),('7a718665-3f44-464e-8aed-e7e087633112','6ba9458d-9b19-40ee-b7f1-50d686081169',1,2,'2',2121,0,65,112,0),('7bb4aec9-1a86-4df8-8628-30477824a577','a533e2a2-c7eb-43c9-ab94-34108a23e216',1,1,'1',100,0,21,1,0),('7c2dc8b1-718f-42cf-8c27-5828d3a9b180','6ba9458d-9b19-40ee-b7f1-50d686081169',10.1,15,'2',202.2,0,21,1.5,0),('7da217b5-3fbb-41d5-882d-cb073a5be404','a533e2a2-c7eb-43c9-ab94-34108a23e216',90,100,'2',300,1,21,1,0),('821e5995-2475-46d7-ad6e-55b55ba05fc5','0001',1,12,'1',144,0,5,1,152.712),('86c9051f-3d9f-43e5-9d1a-06539a712544','6d2b7fa1-a023-4db7-98a2-ca338e4d0922',0,10,'1',250.5,0,10.5,1.5,0),('8a655fbd-807d-4dd9-9ddb-942e16d62058','0001',0,10,'1',252,0,21,1.5,0),('8c6072f8-bf8c-4017-bef9-575b8798b868','14809f36-48ef-4f1b-bb96-b93d96e37282',10.1,15,'2',202.2,0,21,1.5,0),('8d7ff129-ca94-4976-b368-41de97a23900','14809f36-48ef-4f1b-bb96-b93d96e37282',15.1,20,'2',352.1,0,21,1.5,0),('96cb3f4d-2d1a-4833-ad0e-e8f3a0ad4b92','57ebf052-1534-45ab-b23e-a3c32fd8719c',210,211,'2',538,1,1,100,0),('972affc5-3ad6-4a38-aacf-e66b3bb55826','f02dd80e-57d9-4780-9421-519d9d4e6fa2',0,10,'K',200,0,0,0,0),('977a96b7-8efe-4c44-9340-e94ed89ff2b9','f02dd80e-57d9-4780-9421-519d9d4e6fa2',30,40,'3',1500,1,21,1.5,5678),('9a5c190f-2a54-4c25-977f-35cdb0fee171','660f3143-0b25-4b67-b4a2-55da8779c310',1,2,'2',211111,0,65,112,0),('9a908c85-d71b-4ae7-8d93-0d874573e19d','0001',210,211,'2',538,1,1,100,0),('9d4cfb3d-d3cf-4454-afa8-6742f6fba535','14809f36-48ef-4f1b-bb96-b93d96e37282',1,2,'2',2121,0,65,112,0),('9fd735ce-4cbd-42a6-a40c-85d3970e26c6','0001',90,100,'2',300,1,21,1,0),('a49abce9-6bc4-4974-84f6-bb89615da82c','6d2b7fa1-a023-4db7-98a2-ca338e4d0922',15.1,20,'2',352.1,0,21,1.5,0),('a6abc68d-328d-460e-abb1-662d7e2ea870','57ebf052-1534-45ab-b23e-a3c32fd8719c',0,10,'1',252,0,21,1.5,0),('a92c67ba-accc-4e18-bdef-535f05fd2ac7','dfc82e69-46c0-4c13-b8d0-f2db24108961',0,10,'1',250.5,0,10.5,1.5,0),('ac82b878-acf5-4606-adf1-023e91d70da9','14809f36-48ef-4f1b-bb96-b93d96e37282',1,2,'2',211111,0,65,112,0),('ad43015b-3f18-4405-8873-6895ae1a38a5','57ebf052-1534-45ab-b23e-a3c32fd8719c',1,1,'1',100,0,21,1,0),('afbc7eb0-247b-48f8-98e3-932ee30850e5','dfc82e69-46c0-4c13-b8d0-f2db24108961',10.1,15,'2',202.2,0,21,1.5,0),('b6f5af7f-7838-4722-b147-abb8e9b9f8db','a533e2a2-c7eb-43c9-ab94-34108a23e216',10.1,15,'V',480,0,0,0,0),('b97dbb3a-0427-4575-a750-b7cf4385f1b6','0002',10.1,15,'2',202.2,0,21,1.5,0),('bd28c351-a1aa-403c-a848-5cb4ce9749d0','f02dd80e-57d9-4780-9421-519d9d4e6fa2',15.1,20,'K',300,0,0,0,0),('c06c87a3-db35-487a-86f2-f73ebbbf96af','a533e2a2-c7eb-43c9-ab94-34108a23e216',10.1,15,'K',250,0,0,0,0),('c2f4987a-cf35-4634-9e10-70d9788cfd21','a533e2a2-c7eb-43c9-ab94-34108a23e216',15.1,20,'K',300,0,0,0,0),('c34e39e0-af8c-4357-b2a4-0731d600396c','6d2b7fa1-a023-4db7-98a2-ca338e4d0922',10.1,15,'2',202.2,0,21,1.5,0),('c3d8309a-b40a-47c8-b80f-b35e240d965e','f02dd80e-57d9-4780-9421-519d9d4e6fa2',1,1,'2',1,1,1,1,0),('c3e99ecd-e5b8-4d25-a0a6-ad42330b2213','57ebf052-1534-45ab-b23e-a3c32fd8719c',5.1,10,'V',360,0,0,0,0),('c83a23d0-1b4a-4a1e-845e-5e4db4baa0d1','6d2b7fa1-a023-4db7-98a2-ca338e4d0922',1,2,'2',2121,0,65,112,0),('caac0c2e-0a45-4710-a9cd-b6a14e552f9b','660f3143-0b25-4b67-b4a2-55da8779c310',10.1,15,'2',202.2,0,21,1.5,0),('cbeaa463-9c1b-4baa-9020-aa1b020d3110','',1,1,'2',1,0,1,1,0),('cc248fb2-0680-435e-8e87-67e03b6a9be1','14809f36-48ef-4f1b-bb96-b93d96e37282',0,10,'1',250.5,0,10.5,1.5,0),('cc45f8bf-8e04-4b93-982a-02d6983ff7c5','0001',1,12,'1',399,0,23,5,0),('ce51ce72-55c5-4086-bcc7-e743dbc528b4','a533e2a2-c7eb-43c9-ab94-34108a23e216',1,2,'1',121,1,222,2,0),('ceebe04c-c8e3-4f8a-b2d7-5ed360183c43','57ebf052-1534-45ab-b23e-a3c32fd8719c',1,2,'1',1212,1,0,21,0),('d18906b0-355d-4eb7-a60f-61bb850c8056','f02dd80e-57d9-4780-9421-519d9d4e6fa2',1,12,'1',144,0,5,1,152.712),('d1da5b75-5845-4559-aa4b-46e78041012e','6d2b7fa1-a023-4db7-98a2-ca338e4d0922',1,2,'2',211111,0,65,112,0),('d35ad3b7-7077-47e8-8f54-3b0f8a325a05','57ebf052-1534-45ab-b23e-a3c32fd8719c',0,5,'V',250,0,0,0,0),('d365463b-2219-4feb-8b75-abf15cf37500','b9cd684f-f401-4798-aa04-9066489bc642',0,5,'1',789.2,1,21,1.5,0),('e132543a-1d8e-46bb-8dfc-bde73098333c','57ebf052-1534-45ab-b23e-a3c32fd8719c',1,2,'1',121,1,222,2,0),('e162a419-8b3b-4acd-b75b-7bd864c09d75','660f3143-0b25-4b67-b4a2-55da8779c310',15.1,20,'2',352.1,0,21,1.5,0),('e20c9bce-7dcc-469e-87b3-f35ee25fc929','57ebf052-1534-45ab-b23e-a3c32fd8719c',1,12,'1',399,0,23,5,0),('e3430eda-1ddf-4586-b82e-3e7a1fad4aac','a533e2a2-c7eb-43c9-ab94-34108a23e216',10,1,'2',12,0,21,54,0),('e43b5298-3ac5-47b1-9653-b488460fde69','b9cd684f-f401-4798-aa04-9066489bc642',30.01,40,'2',520.36,1,21,1.5,0),('ef6dbf3a-5d0e-41a2-9e7a-9e970e14826d','a533e2a2-c7eb-43c9-ab94-34108a23e216',1,1,'2',1,1,1,1,0),('f15cf3b2-39c6-48f5-a3ec-883a9a35a871','0001',30,40,'3',1500,1,21,1.5,5678),('f42a9a9f-72e2-4b4b-9867-0ed852b53c09','f02dd80e-57d9-4780-9421-519d9d4e6fa2',0,5,'V',250,0,0,0,0),('f54363c5-47e9-45b5-ace9-9549b3d51399','57ebf052-1534-45ab-b23e-a3c32fd8719c',10,1,'2',12,0,21,54,0),('f78391c0-3942-4696-b333-ee92b954f569','57ebf052-1534-45ab-b23e-a3c32fd8719c',1,12,'1',144,0,5,1,152.712),('f783b828-0398-4484-80dc-ce02876e9346','660f3143-0b25-4b67-b4a2-55da8779c310',1,2,'2',2121,0,65,112,0),('f79f3516-b45a-4ce5-8579-e32543df44a3','dfc82e69-46c0-4c13-b8d0-f2db24108961',1,2,'2',211111,0,65,112,0),('f9ce0b13-7a63-4f80-8b2b-aa319ffba06d','b9cd684f-f401-4798-aa04-9066489bc642',20.01,30,'2',254.21,1,21,1.5,0),('f9ef3c56-a1cb-4b3e-8840-86accdce3b86','ba711658-71c7-4484-8542-27a4e5c7f17a',0,10,'2',230.3,0,21,10.5,0),('fa64d7e5-6989-421f-adc7-17312569cdd9','0001',1,2,'1',1212,1,0,21,0),('fa721dbd-a7e2-4657-a98d-605fbd2fef95','57ebf052-1534-45ab-b23e-a3c32fd8719c',10.1,15,'V',480,0,0,0,0),('ff9ec390-a8e2-4286-9d35-d9fb92d492c2','a533e2a2-c7eb-43c9-ab94-34108a23e216',1,1,'2',1,1,1,1,0),('ffb5ba22-da36-4cbc-9148-13075ccf7b9f','a533e2a2-c7eb-43c9-ab94-34108a23e216',3,200,'1',210,1,21,0,0);
/*!40000 ALTER TABLE `listapreciodet` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `moviles`
--

DROP TABLE IF EXISTS `moviles`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `moviles` (
  `idMovil` varchar(50) NOT NULL,
  `Marca` varchar(45) NOT NULL,
  `Modelo` varchar(45) NOT NULL,
  `Descripcion` varchar(45) DEFAULT NULL,
  `Patente` varchar(45) NOT NULL,
  `Tara` int DEFAULT NULL,
  `CargaMax` int DEFAULT NULL,
  `NroBien` varchar(10) DEFAULT NULL,
  `IdUbicacion` varchar(50) NOT NULL,
  `UserName` varchar(10) NOT NULL,
  `IdEmpresa` varchar(50) NOT NULL,
  PRIMARY KEY (`idMovil`),
  UNIQUE KEY `idCamiones_UNIQUE` (`idMovil`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `moviles`
--

LOCK TABLES `moviles` WRITE;
/*!40000 ALTER TABLE `moviles` DISABLE KEYS */;
INSERT INTO `moviles` VALUES ('0005','HELVETICA','HEL-32','ACOPLADO','MXR-345',NULL,NULL,'06-A003','0001','PTORRESI','0001'),('0006','BONANO','BON-23','SEMIREMOLQUE','AA-957-KV',NULL,NULL,'06-A004','0001','PTORRESI','0001'),('0007','MERCEDES BENZ','AXOR','CAMION TRACTOR','AA-235-JS',2,3,'0001','0005','DCORONEL','0002'),('0008','HELVETICA','HEL-32','ACOPLADO','MXR-345',4,5,'0002','0005','DCORONEL','0002'),('151537a3-61e8-4e6b-8970-88c042ed7d3f','Ford','f100','Camion Playo','LMZ-235',4000,5800,'03-5326','0001','PTORRESI','0001'),('24cfc580-c1bf-45a0-bc1e-e6eed5e57b28','dacia','twingo','21212121','aa538sm',2,2,'212112','0001','PTORRESI','0001'),('45437c10-f1ff-4d88-92ca-f11a5a09b71c','MERCEDES','VITO 114','jj','MMM 111',1,1,'00-2221','0001','PTORRESI','0001'),('58cdc12d-a894-4c4d-888d-6c288112a10c','Renault','Kangoo','Multiuso Miniflete','AA-854-PT',2000,3100,'02-8545','0001','PTORRESI','0001'),('5ce14e3e-ada8-4147-8061-814bcd95449a','prueba1','prueba1','prueba 1','aa536qqcm',0,0,'23233232','0001','PTORRESI','0001'),('6c15f8b3-b4b8-4faf-b03f-a2f402834757','dffdfd','fd','fd','fdf',3223,32,'3232','0001','PTORRESI','0001'),('90b87aa8-4ba6-4efc-8f61-c3545aa4746b','HONDA','ACCORD','AUTO','AA11',2,2,'111','0001','PTORRESI','0001'),('ad3ec171-27bd-46b5-8677-7876990fa16e','ford','ecosport','rodolfo','aa538cm',1,5,'33','0001','PTORRESI','0001'),('b4c7c269-48de-4389-a984-3219f19a48d5','dacia','sttepway','aa','21khh',1,1,'22122','0001','PTORRESI','0001'),('c55de338-c25b-4aea-8abf-edabaed6a7a5','assaasas','gfgfgfgfgf','sasasa','1221',21,122121,'212121','0001','PTORRESI','0001'),('fbc83ba7-fe33-4715-bb61-8c5c86ef79b4','citroen','fluence','pat','aa555ty',3,7777,'4','0001','PTORRESI','0001'),('fe1e330d-22a5-4373-bad3-e45bf57df277','volvo','s60R','automotor','a12212',12,2,'s','0001','PTORRESI','0001');
/*!40000 ALTER TABLE `moviles` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ordencarga`
--

DROP TABLE IF EXISTS `ordencarga`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ordencarga` (
  `idordencarga` varchar(50) NOT NULL,
  `idCamion` varchar(50) DEFAULT NULL,
  `IdChofer` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`idordencarga`),
  UNIQUE KEY `idordencarga_UNIQUE` (`idordencarga`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ordencarga`
--

LOCK TABLES `ordencarga` WRITE;
/*!40000 ALTER TABLE `ordencarga` DISABLE KEYS */;
/*!40000 ALTER TABLE `ordencarga` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ordencargadet`
--

DROP TABLE IF EXISTS `ordencargadet`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ordencargadet` (
  `idordencargadet` varchar(50) NOT NULL,
  `IdOrdenCarga` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`idordencargadet`),
  UNIQUE KEY `idordencargadet_UNIQUE` (`idordencargadet`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ordencargadet`
--

LOCK TABLES `ordencargadet` WRITE;
/*!40000 ALTER TABLE `ordencargadet` DISABLE KEYS */;
/*!40000 ALTER TABLE `ordencargadet` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `servdet`
--

DROP TABLE IF EXISTS `servdet`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `servdet` (
  `idservdet` varchar(50) NOT NULL,
  `idservicio` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`idservdet`),
  UNIQUE KEY `idservdet_UNIQUE` (`idservdet`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `servdet`
--

LOCK TABLES `servdet` WRITE;
/*!40000 ALTER TABLE `servdet` DISABLE KEYS */;
/*!40000 ALTER TABLE `servdet` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `servicio`
--

DROP TABLE IF EXISTS `servicio`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `servicio` (
  `idservicio` varchar(50) NOT NULL,
  PRIMARY KEY (`idservicio`),
  UNIQUE KEY `idservicio_UNIQUE` (`idservicio`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `servicio`
--

LOCK TABLES `servicio` WRITE;
/*!40000 ALTER TABLE `servicio` DISABLE KEYS */;
/*!40000 ALTER TABLE `servicio` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ubicaciones`
--

DROP TABLE IF EXISTS `ubicaciones`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ubicaciones` (
  `id_ubicacion` varchar(50) NOT NULL,
  `cod_ubicacion` varchar(5) NOT NULL,
  `id_empresa` varchar(50) NOT NULL,
  `nombre_ubicacion` varchar(45) NOT NULL,
  PRIMARY KEY (`id_ubicacion`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ubicaciones`
--

LOCK TABLES `ubicaciones` WRITE;
/*!40000 ALTER TABLE `ubicaciones` DISABLE KEYS */;
INSERT INTO `ubicaciones` VALUES ('0001','BUE','0001','CABA'),('0004','USU','0001','USUAHIA'),('0005','BUE','0002','CABA'),('0006','BAH','0002','BAHIA BLANCA'),('0007','USU','0002','USUAHIA'),('0008','RGD','0002','RIO GRANDE'),('0009','ROS','0002','ROSARIO'),('0010','CBA','0002','CORDOBA'),('0011','ROS','0001','ROSARIO'),('0012','CBA','0001','CORDOB'),('36b3ed52-cd38-4d89-9b05-cd310cc1360a','BUE','0001','CAB'),('787b72cd-0c49-4ba8-b71e-6fa9eb7e5c16','BUE','0001','CABAaa'),('7c2f3556-d13b-4955-9865-172d066b5ab8','BUE','0001','CAB'),('9e64a2fc-f875-4fa2-8c1e-1e0f63f53456','DD','0001','FFF'),('b5570747-0d51-4285-b5ef-fce1a2b4be3b','1652','0001','rodo'),('c5db891e-d8e7-4f1b-85aa-40bfbb029646','eree','0001','tertr'),('d3e46f36-1f8a-4e47-acb0-0faeb10f1235','BUE','0001','CABAll'),('f7422e3d-47e1-44b0-bb9d-0ebb5a384f4f','AR','0001','ARGE');
/*!40000 ALTER TABLE `ubicaciones` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuarios`
--

DROP TABLE IF EXISTS `usuarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuarios` (
  `id_usuario` varchar(50) NOT NULL,
  `apellido` varchar(25) DEFAULT NULL,
  `email` varchar(60) NOT NULL,
  `id_empresa` varchar(50) NOT NULL,
  `id_ubicacion` varchar(50) NOT NULL,
  `nombre` varchar(25) NOT NULL,
  `pass` varchar(128) NOT NULL,
  `tipo_permiso` int NOT NULL,
  `user_name` varchar(10) NOT NULL,
  PRIMARY KEY (`id_usuario`),
  UNIQUE KEY `UK_kfsp0s1tflm1cwlj8idhqsad0` (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuarios`
--

LOCK TABLES `usuarios` WRITE;
/*!40000 ALTER TABLE `usuarios` DISABLE KEYS */;
INSERT INTO `usuarios` VALUES ('1','TORRESI','pmtorresi@gmail.com','0001','0001','PABLO','123456',1,'PTORRESI'),('2','COLLI','jcolli@gmail.com','0002','0001','JULIAN','123456',1,'JCOLLI'),('3','TORRESI','jptorresi@gmail.com','0001','0002','JUAN PABLO','123456',1,'JPTORRESI'),('4','CORONEL','coronel.danielosvaldo@gmail.com','0002','0005','DANIEL OSVALDO','123456',1,'DCORONEL'),('5','MACHUCA','ylujanmachuca@gmail.com','0002','0005','YAMILA LUJAN','123456',1,'YMACHUCA'),('6','BENITEZ','fernando.benitez27rg@gmail.com','0002','0008','FERNANDO','123456',1,'FBENITEZ'),('7','CHAVEZ','hectorchavez825@gmail.com','0002','0008','HECTOR','123456',1,'HCHAVEZ'),('8','CORONEL','aracelicoronel602@gmail.com','0002','0008','ARACELI','123456',1,'ACORONEL');
/*!40000 ALTER TABLE `usuarios` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping events for database 'transportedesarrollo'
--

--
-- Dumping routines for database 'transportedesarrollo'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2023-03-15 10:46:49
