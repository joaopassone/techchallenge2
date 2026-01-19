CREATE SCHEMA IF NOT EXISTS TEST;

DROP TABLE IF EXISTS usuarios CASCADE;
DROP TABLE IF EXISTS tipos_usuario CASCADE;
DROP TABLE IF EXISTS restaurantes CASCADE;
DROP TABLE IF EXISTS itens_cardapio CASCADE;

CREATE TABLE tipos_usuario (
  id int NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nome_tipo_usuario varchar(255) DEFAULT NULL
);

CREATE TABLE usuarios (
  id binary(16) NOT NULL PRIMARY KEY,
  email varchar(255) DEFAULT NULL UNIQUE,
  nome varchar(255) DEFAULT NULL,
  tipo_usuario_id int DEFAULT NULL,
  FOREIGN KEY (tipo_usuario_id) REFERENCES tipos_usuario (id)
);

CREATE TABLE restaurantes (
  id int NOT NULL AUTO_INCREMENT PRIMARY KEY,
  endereco varchar(255) DEFAULT NULL,
  horario_funcionamento varchar(255) DEFAULT NULL,
  nome varchar(255) DEFAULT NULL,
  tipo_cozinha varchar(255) DEFAULT NULL,
  dono_restaurante_id binary(16) DEFAULT NULL,
  FOREIGN KEY (dono_restaurante_id) REFERENCES usuarios (id)
);

CREATE TABLE itens_cardapio (
  id int NOT NULL AUTO_INCREMENT PRIMARY KEY,
  descricao varchar(255) DEFAULT NULL,
  disponibilidade_apenas_restaurante varchar(1) NOT NULL,
  foto varchar(255) DEFAULT NULL,
  nome varchar(255) DEFAULT NULL,
  preco decimal(5,2) DEFAULT NULL
);
