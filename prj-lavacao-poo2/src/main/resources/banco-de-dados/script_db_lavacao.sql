DROP DATABASE IF EXISTS db_lavacao;

CREATE DATABASE IF NOT EXISTS db_lavacao;
USE db_lavacao;

CREATE TABLE cor(
   id int NOT NULL auto_increment,
   nome  varchar(30) NOT NULL,
   CONSTRAINT pk_cor
      PRIMARY KEY(id)
) engine=InnoDB;

CREATE TABLE marca(
    id int NOT NULL auto_increment,
    nome  varchar(30) NOT NULL,
    CONSTRAINT pk_marca
        PRIMARY KEY(id)
) engine=InnoDB;

CREATE TABLE servico(
    id INT NOT NULL AUTO_INCREMENT,
    descricao VARCHAR(30) NOT NULL,
    valor DOUBLE NOT NULL,
    CONSTRAINT pk_servico
        PRIMARY KEY(id)
) ENGINE=InnoDB;

CREATE TABLE configuracoes_do_sistema (
    id INT NOT NULL,
    pontos INT NOT NULL,
        PRIMARY KEY (id)
)ENGINE=InnoDB;

CREATE TABLE veiculo(
    id int NOT NULL auto_increment,
    placa varchar(30) NOT NULL,
    observacoes varchar(255),
    CONSTRAINT pk_veiculo
        PRIMARY KEY(id)
) engine=InnoDB;

INSERT INTO cor(nome) VALUES('AZUL');
INSERT INTO cor(nome) VALUES('PRETO');
INSERT INTO cor(nome) VALUES('BRANCO');

INSERT INTO marca(nome) VALUES('VW');

INSERT INTO servico(descricao, valor) VALUES('Lavação simples', '50.00');

INSERT INTO configuracoes_do_sistema (id, pontos) VALUES (1, 0);

INSERT INTO veiculo(PLACA, OBSERVACOES) VALUES('QIA-8296', 'Não limpar o porta mala');








