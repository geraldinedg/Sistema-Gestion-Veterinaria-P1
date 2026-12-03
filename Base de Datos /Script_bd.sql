CREATE DATABASE sistema_refugios_campanas; USE sistema_refugios_campanas; -- ROL CREATE TABLE rol (id_rol INT AUTO_INCREMENT PRIMARY KEY, nombre_rol VARCHAR(30) NOT NULL); -- PROPIETARIO CREATE TABLE propietario (id_propietario INT AUTO_INCREMENT PRIMARY KEY, nombre_propietario VARCHAR(100) NOT NULL, telefono VARCHAR(20) NOT NULL, direccion VARCHAR(200) NULL); -- VACUNA CREATE TABLE vacuna (id_vacuna INT AUTO_INCREMENT PRIMARY KEY, intervalo_dias INT NOT NULL, nombre_vacuna VARCHAR(80) NOT NULL UNIQUE); -- USUARIO_SISTEMA CREATE TABLE usuario_sistema (id_usuario_sistema INT AUTO_INCREMENT PRIMARY KEY, id_rol INT NOT NULL, login VARCHAR(50) NOT NULL UNIQUE, clave VARCHAR(255) NOT NULL, activo BOOLEAN NOT NULL DEFAULT TRUE, CONSTRAINT fk_usuario_sistema_rol FOREIGN KEY (id_rol) REFERENCES rol(id_rol)); -- ANIMAL CREATE TABLE animal (id_animal INT AUTO_INCREMENT PRIMARY KEY, id_usuario_registro INT NOT NULL, edad INT NULL, fecha_ingreso DATE NOT NULL, activo BOOLEAN NOT NULL DEFAULT TRUE, id_propietario INT NULL, nombre_animal VARCHAR(60) NOT NULL, especie VARCHAR(40) NOT NULL, raza VARCHAR(60) NULL, sexo CHAR(1) NOT NULL, CONSTRAINT fk_animal_usuario_registro FOREIGN KEY (id_usuario_registro) REFERENCES usuario_sistema(id_usuario_sistema), CONSTRAINT fk_animal_propietario FOREIGN KEY (id_propietario) REFERENCES propietario(id_propietario)); -- CAMPANA CREATE TABLE campana (id_campana INT AUTO_INCREMENT PRIMARY KEY, id_coordinador INT NOT NULL, fecha_inicio DATE NOT NULL, fecha_fin DATE NOT NULL, nombre_campana VARCHAR(100) NOT NULL, tipo_campana VARCHAR(50) NOT NULL, estado_campana VARCHAR(20) NOT NULL, CONSTRAINT fk_campana_coordinador FOREIGN KEY (id_coordinador) REFERENCES usuario_sistema(id_usuario_sistema)); -- PARTICIPACION CREATE TABLE participacion (id_participacion INT AUTO_INCREMENT PRIMARY KEY, id_campana INT NOT NULL, id_animal INT NOT NULL, fecha_atencion DATETIME NOT NULL, id_usuario_sistema INT NOT NULL, estado_atencion VARCHAR(20) NOT NULL, UNIQUE (id_campana, id_animal), CONSTRAINT fk_participacion_campana FOREIGN KEY (id_campana) REFERENCES campana(id_campana), CONSTRAINT fk_participacion_animal FOREIGN KEY (id_animal) REFERENCES animal(id_animal), CONSTRAINT fk_participacion_usuario_sistema FOREIGN KEY (id_usuario_sistema) REFERENCES usuario_sistema(id_usuario_sistema));
-- CONSULTA
CREATE TABLE consulta (id_consulta INT AUTO_INCREMENT PRIMARY KEY, id_animal INT NOT
NULL, fecha_consulta DATETIME NOT NULL, observaciones TEXT NULL, id_usuario_sistema INT
NOT NULL, motivo VARCHAR(200) NOT NULL, peso_kg DECIMAL(6,2) NULL, CONSTRAINT
fk_consulta_animal FOREIGN KEY (id_animal) REFERENCES animal(id_animal), CONSTRAINT
fk_consulta_usuario_sistema FOREIGN KEY (id_usuario_sistema) REFERENCES
usuario_sistema(id_usuario_sistema));
-- TRATAMIENTO
CREATE TABLE tratamiento (id_tratamiento INT AUTO_INCREMENT PRIMARY KEY, id_consulta
INT NOT NULL, fecha_inicio DATE NOT NULL, fecha_fin DATE NULL, medicamento
VARCHAR(100) NOT NULL, dosis VARCHAR(60) NOT NULL, CONSTRAINT
fk_tratamiento_consulta FOREIGN KEY (id_consulta) REFERENCES consulta(id_consulta));
-- DIAGNOSTICO
CREATE TABLE diagnostico (id_diagnostico INT AUTO_INCREMENT PRIMARY KEY, id_consulta
INT NOT NULL, descripcion TEXT NOT NULL, condicion_salud VARCHAR(100) NOT NULL,
CONSTRAINT fk_diagnostico_consulta FOREIGN KEY (id_consulta) REFERENCES
consulta(id_consulta));
-- APLICACION_VACUNA
CREATE TABLE aplicacion_vacuna (id_aplicacion INT AUTO_INCREMENT PRIMARY KEY,
id_animal INT NOT NULL, id_vacuna INT NOT NULL, fecha_aplicacion DATE NOT NULL,
fecha_proxima_dosis DATE NULL, id_usuario_sistema INT NOT NULL, lote VARCHAR(40) NULL,
CONSTRAINT fk_aplicacion_vacuna_animal FOREIGN KEY (id_animal) REFERENCES
animal(id_animal), CONSTRAINT fk_aplicacion_vacuna_vacuna FOREIGN KEY (id_vacuna)
REFERENCES vacuna(id_vacuna), CONSTRAINT fk_aplicacion_vacuna_usuario_sistema
FOREIGN KEY (id_usuario_sistema) REFERENCES usuario_sistema(id_usuario_sistema));
SHOW TABLES;
