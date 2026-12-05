-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: localhost
-- Generation Time: Dec 05, 2026 at 02:12 AM
-- Server version: 8.0.46
-- PHP Version: 8.2.33

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `bdpukaraladrillos2026`
--
CREATE DATABASE IF NOT EXISTS `bdpukaraladrillos2026` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `bdpukaraladrillos2026`;

-- --------------------------------------------------------

--
-- Table structure for table `cliente`
--

DROP TABLE IF EXISTS `cliente`;
CREATE TABLE `cliente` (
  `codcli` int NOT NULL,
  `nombre` varchar(60) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `apellidopaterno` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `apellidomaterno` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `numerodocumento` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `direccion` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `telefono` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `celular` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `correo` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `estado` bit(1) NOT NULL DEFAULT b'1',
  `coddis` int NOT NULL,
  `codtipd` int NOT NULL,
  `fechanacimiento` date NOT NULL,
  `nacionalidad` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `codsex` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `cliente`
--

INSERT INTO `cliente` (`codcli`, `nombre`, `apellidopaterno`, `apellidomaterno`, `numerodocumento`, `direccion`, `telefono`, `celular`, `correo`, `estado`, `coddis`, `codtipd`, `fechanacimiento`, `nacionalidad`, `codsex`) VALUES
(1, 'Constructora Andina SAC', 'Obras', 'Civiles', '20541239871', 'Av. Los Constructores 450', '066315010', '987654321', 'compras@andina.pe', b'1', 2, 2, '1998-01-06', 'Peruana', 2),
(2, 'Jorge', 'Salazar', 'Navarro', '76000002', 'Jr. Comercio 128', '066315020', '950000002', 'jsalazar@gmail.com', b'1', 1, 1, '1990-06-06', 'Peruana', 1),
(3, 'Pepe', 'Ventura', 'Luque', '89984542', 'Jr Azafrán 556', '332342', '24232423', 'Pepito@pepe.com', b'1', 1, 3, '1996-02-03', 'Chilena', 1),
(4, 'Kenjo', 'Otsuka', 'Salinas', '8962523232', 'Jr cale', '88655', '5891232', 'a@aaa.com', b'1', 1, 1, '2008-02-06', 'Peruana', 1);

-- --------------------------------------------------------

--
-- Table structure for table `conductor`
--

DROP TABLE IF EXISTS `conductor`;
CREATE TABLE `conductor` (
  `codcond` int NOT NULL,
  `nombre` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `apellidopaterno` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `apellidomaterno` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `numerodocumento` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `licencia` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `categoria` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `celular` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `estado` bit(1) NOT NULL DEFAULT b'1',
  `codtipd` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `conductor`
--

INSERT INTO `conductor` (`codcond`, `nombre`, `apellidopaterno`, `apellidomaterno`, `numerodocumento`, `licencia`, `categoria`, `celular`, `estado`, `codtipd`) VALUES
(1, 'Roberto', 'Tito', 'Quispe', '40112233', 'Q40112233', 'A-IIIb', '966777888', b'1', 1);

-- --------------------------------------------------------

--
-- Table structure for table `detallepedido`
--

DROP TABLE IF EXISTS `detallepedido`;
CREATE TABLE `detallepedido` (
  `nrodetped` int NOT NULL,
  `nroped` int NOT NULL,
  `codpro` int NOT NULL,
  `canped` int NOT NULL,
  `preped` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `detallepedido`
--

INSERT INTO `detallepedido` (`nrodetped`, `nroped`, `codpro`, `canped`, `preped`) VALUES
(1, 1, 1, 5, 850),
(2, 1, 2, 3, 620),
(3, 3, 1, 10, 850),
(4, 3, 3, 10, 710),
(5, 4, 3, 3, 710),
(6, 4, 1, 10, 850);

-- --------------------------------------------------------

--
-- Table structure for table `distrito`
--

DROP TABLE IF EXISTS `distrito`;
CREATE TABLE `distrito` (
  `coddis` int NOT NULL,
  `nombre` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `estado` bit(1) NOT NULL DEFAULT b'1'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `distrito`
--

INSERT INTO `distrito` (`coddis`, `nombre`, `estado`) VALUES
(1, 'Ayacucho', b'1'),
(2, 'San Juan Bautista', b'1'),
(3, 'Carmen Alto', b'1'),
(4, 'Jesús Nazareno', b'1'),
(5, 'Sivia', b'1');

-- --------------------------------------------------------

--
-- Table structure for table `empleado`
--

DROP TABLE IF EXISTS `empleado`;
CREATE TABLE `empleado` (
  `codemp` int NOT NULL,
  `nombre` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `apellidopaterno` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `apellidomaterno` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `numerodocumento` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `direccion` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `telefono` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `celular` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `correo` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `usuemp` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `claemp` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `estado` bit(1) NOT NULL DEFAULT b'1',
  `coddis` int NOT NULL,
  `codrol` int NOT NULL,
  `codtipd` int NOT NULL,
  `codestc` int NOT NULL,
  `fechanacimiento` date NOT NULL,
  `nacionalidad` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `codsex` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `empleado`
--

INSERT INTO `empleado` (`codemp`, `nombre`, `apellidopaterno`, `apellidomaterno`, `numerodocumento`, `direccion`, `telefono`, `celular`, `correo`, `usuemp`, `claemp`, `estado`, `coddis`, `codrol`, `codtipd`, `codestc`, `fechanacimiento`, `nacionalidad`, `codsex`) VALUES
(1, 'Carlos', 'Mendoza', 'Quispe', '45127890', 'Av. Principal 100', '066312001', '966111222', 'admin@pukaraladrillos.com', 'admin01', '$2a$10$KbUF0DMNURKb.xIh346Ys.YHgQv.0A7U3zOsvjuh2fW9nKagCiS0a', b'1', 3, 1, 1, 1, '1998-01-11', 'Peruana', 1),
(2, 'Lucía', 'Huamán', 'Rojas', '46891234', 'Jr. Libertad 240', '066312002', '966333444', 'despacho@pukaraladrillos.com', 'despacho01', '$2a$10$37Wve7nUPQDzE9doCkO6ruiZbodz0rxeMY53hf6gEReRFgX2g0qBS', b'1', 2, 3, 1, 1, '1992-07-16', 'Peruana', 1),
(3, 'María', 'Torres', 'Flores', '47123456', 'Jr. Callao 315', '066312005', '966555666', 'vendedor@pukaraladrillos.com', 'vendedor01', '$2a$10$coQsprrVHets5jOAddDywOCaMZfqrAj.gg5l8seIk02Ajz32Zwt/G', b'1', 1, 2, 1, 2, '2004-09-22', 'Peruana', 1),
(4, 'Kenjo', 'Otsuka', 'Salinas', '89962565', 'Jr No se', '8892221', '59552555', 'a@A.com', 'kenjo', '$2a$10$a4bN3.OnkfFNJCMAb0fOsOpBI5IpOxO6pfUdq5/SJMz6/XQnQxQNW', b'1', 4, 1, 1, 4, '1998-06-17', 'Peruana', 1),
(5, 'abc', 'abc', 'abc', '7885555', 'Jr. Claveles', '855222112', '8622522', 'an@a.com', 'abc1', '$2a$10$BfV1uPK2TL10XDEBlndJUOXRz8QokGggBlkiKllZgl5jsSWYc/l12', b'1', 2, 2, 1, 1, '2026-12-10', 'Peruana', 1);

-- --------------------------------------------------------

--
-- Table structure for table `estadocivil`
--

DROP TABLE IF EXISTS `estadocivil`;
CREATE TABLE `estadocivil` (
  `codestc` int NOT NULL,
  `nombre` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `estado` bit(1) NOT NULL DEFAULT b'1'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `estadocivil`
--

INSERT INTO `estadocivil` (`codestc`, `nombre`, `estado`) VALUES
(1, 'Soltero', b'1'),
(2, 'Casado', b'1'),
(3, 'Divorciado', b'1'),
(4, 'Viudo', b'1'),
(5, 'Conviviente', b'1');

-- --------------------------------------------------------

--
-- Table structure for table `estadoentrega`
--

DROP TABLE IF EXISTS `estadoentrega`;
CREATE TABLE `estadoentrega` (
  `codestent` int NOT NULL,
  `nombre` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `descripcion` varchar(150) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` bit(1) NOT NULL DEFAULT b'1'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `estadoentrega`
--

INSERT INTO `estadoentrega` (`codestent`, `nombre`, `descripcion`, `estado`) VALUES
(1, 'REGISTRADO', 'Pedido registrado y pendiente de programación', b'1'),
(2, 'EN_PREPARACION', 'Carguío de ladrillos en planta Pukara', b'1'),
(3, 'EN_RUTA', 'Unidad de transporte en camino a la obra', b'1'),
(4, 'ENTREGADO', 'Entrega conforme recibida por el cliente', b'1'),
(5, 'REPROGRAMADO', 'Entrega reprogramada por coordinación', b'1');

-- --------------------------------------------------------

--
-- Table structure for table `pedido`
--

DROP TABLE IF EXISTS `pedido`;
CREATE TABLE `pedido` (
  `nroped` int NOT NULL,
  `fecped` datetime NOT NULL,
  `fecentrega` date NOT NULL,
  `direntrega` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `coddis` int NOT NULL,
  `observacion` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estped` bit(1) NOT NULL DEFAULT b'1',
  `codcli` int NOT NULL,
  `codemp` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `pedido`
--

INSERT INTO `pedido` (`nroped`, `fecped`, `fecentrega`, `direntrega`, `coddis`, `observacion`, `estped`, `codcli`, `codemp`) VALUES
(1, '2026-11-30 09:30:00', '2026-12-02', 'Av. Los Constructores 450 - Obra San Juan', 1, 'Descargar cerca al portón principal', b'1', 1, 2),
(2, '2026-12-02 23:33:42', '2026-12-11', 'dada', 1, 'sdaddad', b'1', 1, 1),
(3, '2026-12-04 00:00:24', '2026-12-17', 'JR Mayo', 3, 'Ninguna', b'1', 2, 2),
(4, '2026-12-04 20:49:04', '2026-12-16', 'Jr mas', 2, 'Ninguna', b'1', 1, 5);

-- --------------------------------------------------------

--
-- Table structure for table `productoladrillo`
--

DROP TABLE IF EXISTS `productoladrillo`;
CREATE TABLE `productoladrillo` (
  `codpro` int NOT NULL,
  `nompro` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `despro` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `prepro` double NOT NULL,
  `canpro` int NOT NULL,
  `estpro` bit(1) NOT NULL DEFAULT b'1',
  `codtipolad` int NOT NULL,
  `codunimed` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `productoladrillo`
--

INSERT INTO `productoladrillo` (`codpro`, `nompro`, `despro`, `prepro`, `canpro`, `estpro`, `codtipolad`, `codunimed`) VALUES
(1, 'Ladrillo King Kong 18H Industrial', 'Ladrillo estructural de arcilla cocida de 18 huecos', 850, 120, b'1', 1, 1),
(2, 'Ladrillo Pandereta Acanalado', 'Ladrillo liviano para tabiquería y muros divisorios', 620, 200, b'1', 2, 1),
(3, 'Ladrillo Pastelero 24x24x3', 'Ladrillo de cobertura térmica para techos y azoteas', 710, 90, b'1', 3, 1);

-- --------------------------------------------------------

--
-- Table structure for table `rol`
--

DROP TABLE IF EXISTS `rol`;
CREATE TABLE `rol` (
  `codrol` int NOT NULL,
  `nombre` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `estado` bit(1) NOT NULL DEFAULT b'1'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `rol`
--

INSERT INTO `rol` (`codrol`, `nombre`, `estado`) VALUES
(1, 'Administrador', b'1'),
(2, 'Vendedor', b'1'),
(3, 'Despachador', b'1');

-- --------------------------------------------------------

--
-- Table structure for table `seguimientoentrega`
--

DROP TABLE IF EXISTS `seguimientoentrega`;
CREATE TABLE `seguimientoentrega` (
  `idseg` int NOT NULL,
  `nroped` int NOT NULL,
  `codestent` int NOT NULL,
  `codveh` int NOT NULL,
  `codcond` int NOT NULL,
  `fecevento` datetime NOT NULL,
  `detalleevento` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estseg` bit(1) NOT NULL DEFAULT b'1'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `seguimientoentrega`
--

INSERT INTO `seguimientoentrega` (`idseg`, `nroped`, `codestent`, `codveh`, `codcond`, `fecevento`, `detalleevento`, `estseg`) VALUES
(1, 1, 1, 1, 1, '2026-11-30 09:35:00', 'Pedido registrado y asignado a cola de despacho', b'1'),
(2, 1, 3, 1, 1, '2026-12-02 07:45:00', 'Camión cargado con 8 millares en ruta a obra', b'1'),
(3, 1, 5, 1, 1, '2026-12-03 20:59:15', 'Cambio de fecha de entrega, el próximo viernes', b'1'),
(4, 1, 1, 1, 1, '2026-12-04 00:48:46', 'Prueba 2', b'1'),
(5, 4, 1, 1, 1, '2026-12-04 20:49:53', 'En proceso de inscripcion', b'1'),
(6, 1, 5, 1, 1, '2026-12-04 20:50:39', 'No se', b'1'),
(7, 1, 5, 1, 1, '2026-12-04 21:04:05', 'adadad', b'1');

-- --------------------------------------------------------

--
-- Table structure for table `sexo`
--

DROP TABLE IF EXISTS `sexo`;
CREATE TABLE `sexo` (
  `codsex` int NOT NULL,
  `nombre` varchar(50) COLLATE utf8mb4_general_ci NOT NULL,
  `estado` bit(1) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `sexo`
--

INSERT INTO `sexo` (`codsex`, `nombre`, `estado`) VALUES
(1, 'Masculino', b'1'),
(2, 'Femenino', b'1'),
(3, 'No Binario', b'1'),
(4, 'Otro', b'1'),
(5, 'Prefiere no decir', b'1');

-- --------------------------------------------------------

--
-- Table structure for table `tipodocumento`
--

DROP TABLE IF EXISTS `tipodocumento`;
CREATE TABLE `tipodocumento` (
  `codtipd` int NOT NULL,
  `nombre` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `estado` bit(1) NOT NULL DEFAULT b'1'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `tipodocumento`
--

INSERT INTO `tipodocumento` (`codtipd`, `nombre`, `estado`) VALUES
(1, 'DNI', b'1'),
(2, 'RUC', b'1'),
(3, 'Carnet Extranjería', b'1');

-- --------------------------------------------------------

--
-- Table structure for table `tipoladrillo`
--

DROP TABLE IF EXISTS `tipoladrillo`;
CREATE TABLE `tipoladrillo` (
  `codtipolad` int NOT NULL,
  `nombre` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `estado` bit(1) NOT NULL DEFAULT b'1'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `tipoladrillo`
--

INSERT INTO `tipoladrillo` (`codtipolad`, `nombre`, `estado`) VALUES
(1, 'King Kong 18 Huecos', b'1'),
(2, 'Pandereta', b'1'),
(3, 'Pastelero', b'1'),
(4, 'Tabique', b'1');

-- --------------------------------------------------------

--
-- Table structure for table `unidadmedida`
--

DROP TABLE IF EXISTS `unidadmedida`;
CREATE TABLE `unidadmedida` (
  `codunimed` int NOT NULL,
  `nombre` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `abreviatura` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `estado` bit(1) NOT NULL DEFAULT b'1'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `unidadmedida`
--

INSERT INTO `unidadmedida` (`codunimed`, `nombre`, `abreviatura`, `estado`) VALUES
(1, 'MILLAR', 'MLL', b'1'),
(2, 'UNIDAD', 'UND', b'1'),
(3, 'CIENTO', 'CTO', b'1'),
(4, 'PALETA', 'PLT', b'1');

-- --------------------------------------------------------

--
-- Table structure for table `vehiculo`
--

DROP TABLE IF EXISTS `vehiculo`;
CREATE TABLE `vehiculo` (
  `codveh` int NOT NULL,
  `placa` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `marca` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `modelo` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `capacidad_millares` decimal(10,2) NOT NULL,
  `estado` bit(1) NOT NULL DEFAULT b'1'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `vehiculo`
--

INSERT INTO `vehiculo` (`codveh`, `placa`, `marca`, `modelo`, `capacidad_millares`, `estado`) VALUES
(1, 'ABC-789', 'Volvo', 'FMX', 10.00, b'1');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `cliente`
--
ALTER TABLE `cliente`
  ADD PRIMARY KEY (`codcli`),
  ADD KEY `coddis` (`coddis`),
  ADD KEY `codtipd` (`codtipd`),
  ADD KEY `fk_cliente_sexo` (`codsex`);

--
-- Indexes for table `conductor`
--
ALTER TABLE `conductor`
  ADD PRIMARY KEY (`codcond`),
  ADD KEY `numerodocumento` (`numerodocumento`),
  ADD KEY `licencia` (`licencia`),
  ADD KEY `codtipd` (`codtipd`);

--
-- Indexes for table `detallepedido`
--
ALTER TABLE `detallepedido`
  ADD PRIMARY KEY (`nrodetped`),
  ADD KEY `nroped` (`nroped`),
  ADD KEY `codpro` (`codpro`);

--
-- Indexes for table `distrito`
--
ALTER TABLE `distrito`
  ADD PRIMARY KEY (`coddis`);

--
-- Indexes for table `empleado`
--
ALTER TABLE `empleado`
  ADD PRIMARY KEY (`codemp`),
  ADD UNIQUE KEY `usuemp` (`usuemp`),
  ADD KEY `coddis` (`coddis`),
  ADD KEY `codrol` (`codrol`),
  ADD KEY `codtipd` (`codtipd`),
  ADD KEY `codestc` (`codestc`),
  ADD KEY `fk_empleado_sexo` (`codsex`);

--
-- Indexes for table `estadocivil`
--
ALTER TABLE `estadocivil`
  ADD PRIMARY KEY (`codestc`);

--
-- Indexes for table `estadoentrega`
--
ALTER TABLE `estadoentrega`
  ADD PRIMARY KEY (`codestent`);

--
-- Indexes for table `pedido`
--
ALTER TABLE `pedido`
  ADD PRIMARY KEY (`nroped`),
  ADD KEY `codcli` (`codcli`),
  ADD KEY `codemp` (`codemp`),
  ADD KEY `pedido_ibfk_3` (`coddis`);

--
-- Indexes for table `productoladrillo`
--
ALTER TABLE `productoladrillo`
  ADD PRIMARY KEY (`codpro`),
  ADD KEY `codtipolad` (`codtipolad`),
  ADD KEY `codunimed` (`codunimed`);

--
-- Indexes for table `rol`
--
ALTER TABLE `rol`
  ADD PRIMARY KEY (`codrol`);

--
-- Indexes for table `seguimientoentrega`
--
ALTER TABLE `seguimientoentrega`
  ADD PRIMARY KEY (`idseg`),
  ADD KEY `nroped` (`nroped`),
  ADD KEY `codestent` (`codestent`),
  ADD KEY `codveh` (`codveh`),
  ADD KEY `codcond` (`codcond`);

--
-- Indexes for table `sexo`
--
ALTER TABLE `sexo`
  ADD PRIMARY KEY (`codsex`);

--
-- Indexes for table `tipodocumento`
--
ALTER TABLE `tipodocumento`
  ADD PRIMARY KEY (`codtipd`);

--
-- Indexes for table `tipoladrillo`
--
ALTER TABLE `tipoladrillo`
  ADD PRIMARY KEY (`codtipolad`);

--
-- Indexes for table `unidadmedida`
--
ALTER TABLE `unidadmedida`
  ADD PRIMARY KEY (`codunimed`);

--
-- Indexes for table `vehiculo`
--
ALTER TABLE `vehiculo`
  ADD PRIMARY KEY (`codveh`),
  ADD UNIQUE KEY `placa` (`placa`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `cliente`
--
ALTER TABLE `cliente`
  MODIFY `codcli` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `conductor`
--
ALTER TABLE `conductor`
  MODIFY `codcond` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `detallepedido`
--
ALTER TABLE `detallepedido`
  MODIFY `nrodetped` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `distrito`
--
ALTER TABLE `distrito`
  MODIFY `coddis` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `empleado`
--
ALTER TABLE `empleado`
  MODIFY `codemp` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `estadocivil`
--
ALTER TABLE `estadocivil`
  MODIFY `codestc` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `estadoentrega`
--
ALTER TABLE `estadoentrega`
  MODIFY `codestent` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `pedido`
--
ALTER TABLE `pedido`
  MODIFY `nroped` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `productoladrillo`
--
ALTER TABLE `productoladrillo`
  MODIFY `codpro` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `rol`
--
ALTER TABLE `rol`
  MODIFY `codrol` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `seguimientoentrega`
--
ALTER TABLE `seguimientoentrega`
  MODIFY `idseg` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `sexo`
--
ALTER TABLE `sexo`
  MODIFY `codsex` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `tipodocumento`
--
ALTER TABLE `tipodocumento`
  MODIFY `codtipd` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `tipoladrillo`
--
ALTER TABLE `tipoladrillo`
  MODIFY `codtipolad` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `unidadmedida`
--
ALTER TABLE `unidadmedida`
  MODIFY `codunimed` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `vehiculo`
--
ALTER TABLE `vehiculo`
  MODIFY `codveh` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `cliente`
--
ALTER TABLE `cliente`
  ADD CONSTRAINT `cliente_ibfk_1` FOREIGN KEY (`coddis`) REFERENCES `distrito` (`coddis`),
  ADD CONSTRAINT `cliente_ibfk_2` FOREIGN KEY (`codtipd`) REFERENCES `tipodocumento` (`codtipd`),
  ADD CONSTRAINT `fk_cliente_sexo` FOREIGN KEY (`codsex`) REFERENCES `sexo` (`codsex`);

--
-- Constraints for table `conductor`
--
ALTER TABLE `conductor`
  ADD CONSTRAINT `conductor_ibfk_1` FOREIGN KEY (`codtipd`) REFERENCES `tipodocumento` (`codtipd`);

--
-- Constraints for table `detallepedido`
--
ALTER TABLE `detallepedido`
  ADD CONSTRAINT `detallepedido_ibfk_1` FOREIGN KEY (`nroped`) REFERENCES `pedido` (`nroped`),
  ADD CONSTRAINT `detallepedido_ibfk_2` FOREIGN KEY (`codpro`) REFERENCES `productoladrillo` (`codpro`);

--
-- Constraints for table `empleado`
--
ALTER TABLE `empleado`
  ADD CONSTRAINT `empleado_ibfk_1` FOREIGN KEY (`coddis`) REFERENCES `distrito` (`coddis`),
  ADD CONSTRAINT `empleado_ibfk_2` FOREIGN KEY (`codrol`) REFERENCES `rol` (`codrol`),
  ADD CONSTRAINT `empleado_ibfk_3` FOREIGN KEY (`codtipd`) REFERENCES `tipodocumento` (`codtipd`),
  ADD CONSTRAINT `empleado_ibfk_4` FOREIGN KEY (`codestc`) REFERENCES `estadocivil` (`codestc`),
  ADD CONSTRAINT `fk_empleado_sexo` FOREIGN KEY (`codsex`) REFERENCES `sexo` (`codsex`);

--
-- Constraints for table `pedido`
--
ALTER TABLE `pedido`
  ADD CONSTRAINT `pedido_ibfk_1` FOREIGN KEY (`codcli`) REFERENCES `cliente` (`codcli`),
  ADD CONSTRAINT `pedido_ibfk_2` FOREIGN KEY (`codemp`) REFERENCES `empleado` (`codemp`),
  ADD CONSTRAINT `pedido_ibfk_3` FOREIGN KEY (`coddis`) REFERENCES `distrito` (`coddis`);

--
-- Constraints for table `productoladrillo`
--
ALTER TABLE `productoladrillo`
  ADD CONSTRAINT `productoladrillo_ibfk_1` FOREIGN KEY (`codtipolad`) REFERENCES `tipoladrillo` (`codtipolad`),
  ADD CONSTRAINT `productoladrillo_ibfk_2` FOREIGN KEY (`codunimed`) REFERENCES `unidadmedida` (`codunimed`);

--
-- Constraints for table `seguimientoentrega`
--
ALTER TABLE `seguimientoentrega`
  ADD CONSTRAINT `seguimientoentrega_ibfk_1` FOREIGN KEY (`nroped`) REFERENCES `pedido` (`nroped`),
  ADD CONSTRAINT `seguimientoentrega_ibfk_2` FOREIGN KEY (`codestent`) REFERENCES `estadoentrega` (`codestent`),
  ADD CONSTRAINT `seguimientoentrega_ibfk_3` FOREIGN KEY (`codveh`) REFERENCES `vehiculo` (`codveh`),
  ADD CONSTRAINT `seguimientoentrega_ibfk_4` FOREIGN KEY (`codcond`) REFERENCES `conductor` (`codcond`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
