-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 18-05-2026 a las 05:10:42
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `bd_uno`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `curso`
--

CREATE TABLE `curso` (
  `cod_curso` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `curso`
--

INSERT INTO `curso` (`cod_curso`, `nombre`) VALUES
(1, 'SEXTO'),
(2, 'SEPTIMO'),
(3, 'OCTAVO'),
(4, 'NOVENO'),
(5, 'DECIMO'),
(6, 'Claudio Cursoss'),
(7, 'Matematica');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `estudiante`
--

CREATE TABLE `estudiante` (
  `cod_estudiante` int(11) NOT NULL,
  `num_documento` bigint(20) NOT NULL,
  `nombres` varchar(50) NOT NULL,
  `apellido1` varchar(20) NOT NULL,
  `apellido2` varchar(20) NOT NULL,
  `fecha_nacimiento` date NOT NULL,
  `direccion` varchar(50) NOT NULL,
  `telefono` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `estudiante`
--

INSERT INTO `estudiante` (`cod_estudiante`, `num_documento`, `nombres`, `apellido1`, `apellido2`, `fecha_nacimiento`, `direccion`, `telefono`) VALUES
(1, 1129543026, 'GENESIS', 'VARGAS', 'JIMENEZ', '2013-09-01', 'CARRERA 27 N 9 05', 3012263915),
(2, 1045721619, 'MARIA JUANA', 'PEREZ', 'RODRIGUEZ', '2013-09-06', 'CARRERA 75 N 90 - 67', 330750),
(3, 1234567890, 'JUAN CARLOS', 'JIMENEZ', 'PEREZ', '2013-09-07', 'CARRERA 34 N 98 - 56', 320546890);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `foto`
--

CREATE TABLE `foto` (
  `codigo` int(11) NOT NULL,
  `foto` longblob DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `matricula`
--

CREATE TABLE `matricula` (
  `cod_matricula` int(20) NOT NULL,
  `tipo_matricula` varchar(50) NOT NULL,
  `cod_estudiante` int(11) NOT NULL,
  `cod_curso` int(11) NOT NULL,
  `cod_jornada` int(11) NOT NULL,
  `fecha_matricula` date NOT NULL,
  `monto` bigint(20) NOT NULL,
  `cod_usuario` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `matricula`
--

INSERT INTO `matricula` (`cod_matricula`, `tipo_matricula`, `cod_estudiante`, `cod_curso`, `cod_jornada`, `fecha_matricula`, `monto`, `cod_usuario`) VALUES
(1, 'NUEVA', 1, 4, 1, '2013-09-06', 200500, 2),
(2, 'RENOVACIÓN', 2, 3, 2, '2013-09-07', 521000, 2),
(3, 'NUEVA', 2, 4, 1, '2013-09-19', 2012541, 2);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuario`
--

CREATE TABLE `usuario` (
  `cod_usuario` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL,
  `fecha` varchar(25) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Volcado de datos para la tabla `usuario`
--

INSERT INTO `usuario` (`cod_usuario`, `nombre`, `password`, `fecha`) VALUES
(1, 'GENESIS', '12345', ''),
(2, 'ADMIN', 'admin', ''),
(4, 'cayo', 'cayo', '02/10/2014'),
(7, 'kk', 'kk', '03/10/2014'),
(14, 'cay', 'cay', '03/10/2014'),
(26, 'dd', 'dd', '01/04/2026'),
(27, 'dd', 'dd', '01/04/2026'),
(28, 'fds', 'fds', '05/04/2026');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuarios_oauth`
--

CREATE TABLE `usuarios_oauth` (
  `id` int(11) NOT NULL,
  `email` varchar(255) NOT NULL,
  `name` varchar(255) NOT NULL,
  `google_id` varchar(255) NOT NULL,
  `picture_url` varchar(500) DEFAULT NULL,
  `created_at` timestamp NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `usuarios_oauth`
--

INSERT INTO `usuarios_oauth` (`id`, `email`, `name`, `google_id`, `picture_url`, `created_at`) VALUES
(1, 'cayoss.77@gmail.com', 'Claudio Huancahuire Bravo', '109445574512237251254', 'https://lh3.googleusercontent.com/a/ACg8ocLou9lYIu4JQxF5LJihzxn9cbJ92ylTJeVDHjn367HrZ3Evd8OM=s96-c', '2026-05-18 02:53:30');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `curso`
--
ALTER TABLE `curso`
  ADD PRIMARY KEY (`cod_curso`);

--
-- Indices de la tabla `estudiante`
--
ALTER TABLE `estudiante`
  ADD PRIMARY KEY (`cod_estudiante`);

--
-- Indices de la tabla `foto`
--
ALTER TABLE `foto`
  ADD PRIMARY KEY (`codigo`);

--
-- Indices de la tabla `matricula`
--
ALTER TABLE `matricula`
  ADD PRIMARY KEY (`cod_matricula`),
  ADD KEY `cod_estudiante` (`cod_estudiante`),
  ADD KEY `cod_usuario` (`cod_usuario`),
  ADD KEY `cod_jornada` (`cod_jornada`),
  ADD KEY `cod_curso` (`cod_curso`);

--
-- Indices de la tabla `usuario`
--
ALTER TABLE `usuario`
  ADD PRIMARY KEY (`cod_usuario`);

--
-- Indices de la tabla `usuarios_oauth`
--
ALTER TABLE `usuarios_oauth`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `email` (`email`),
  ADD UNIQUE KEY `google_id` (`google_id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `curso`
--
ALTER TABLE `curso`
  MODIFY `cod_curso` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT de la tabla `estudiante`
--
ALTER TABLE `estudiante`
  MODIFY `cod_estudiante` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `foto`
--
ALTER TABLE `foto`
  MODIFY `codigo` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `matricula`
--
ALTER TABLE `matricula`
  MODIFY `cod_matricula` int(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `usuario`
--
ALTER TABLE `usuario`
  MODIFY `cod_usuario` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=29;

--
-- AUTO_INCREMENT de la tabla `usuarios_oauth`
--
ALTER TABLE `usuarios_oauth`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `foto`
--
ALTER TABLE `foto`
  ADD CONSTRAINT `foto_ibfk_1` FOREIGN KEY (`codigo`) REFERENCES `estudiante` (`cod_estudiante`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Filtros para la tabla `matricula`
--
ALTER TABLE `matricula`
  ADD CONSTRAINT `matricula_ibfk_1` FOREIGN KEY (`cod_usuario`) REFERENCES `usuario` (`cod_usuario`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `matricula_ibfk_2` FOREIGN KEY (`cod_estudiante`) REFERENCES `estudiante` (`cod_estudiante`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `matricula_ibfk_3` FOREIGN KEY (`cod_curso`) REFERENCES `curso` (`cod_curso`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
