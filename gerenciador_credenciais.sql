CREATE DATABASE gerenciador_credenciais_db;

USE gerenciador_credenciais_db;

CREATE TABLE usuarios (
  id_usuario INT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  senha VARCHAR(60) NOT NULL,
  criado_em DATETIME,
  PRIMARY KEY (id_usuario)
);

CREATE TABLE servicos (
  id_servico INT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(100) NOT NULL,
  dominio_principal VARCHAR(255) NOT NULL,
  url_principal VARCHAR(255),
  descricao VARCHAR(255),
  criado_em DATETIME,
  PRIMARY KEY (id_servico)
);

CREATE TABLE credenciais (
  id_credencial INT NOT NULL AUTO_INCREMENT,
  id_usuario INT NOT NULL,
  id_servico INT NOT NULL,
  titulo VARCHAR(100) NOT NULL,
  login VARCHAR(150) NOT NULL,
  senha VARCHAR(255) NOT NULL,
  observacao VARCHAR(500),
  favorita BOOLEAN,
  criada_em DATETIME,
  PRIMARY KEY (id_credencial),
  FOREIGN KEY (id_usuario) REFERENCES usuarios (id_usuario),
  FOREIGN KEY (id_servico) REFERENCES servicos (id_servico)
);
