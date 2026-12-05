-- Atelier 6 : L'heritage sous Hibernate
-- Trois schemas, un par strategie d'heritage.

--------------------------------------------------------------------------
-- 1ere strategie : table par hierarchie (single table)
-- Schema "hierarchy" : une seule table employee, avec la colonne
-- discriminatrice "type" valant emp / reg_emp / con_emp.
--------------------------------------------------------------------------
CREATE DATABASE IF NOT EXISTS hierarchy CHARACTER SET utf8mb4;

CREATE TABLE IF NOT EXISTS hierarchy.employee (
  id                INT NOT NULL AUTO_INCREMENT,
  name              VARCHAR(60),
  type              VARCHAR(10) NOT NULL,  -- colonne discriminatrice
  -- Colonnes des sous-classes : NULL selon le type d'employe.
  salary            FLOAT,
  bonus             INT,
  pay_per_hour      FLOAT,
  contract_duration VARCHAR(45),
  PRIMARY KEY (id)
) ENGINE=InnoDB;

--------------------------------------------------------------------------
-- 2eme strategie : table par sous-classe (joined)
-- Schema "subclass" : trois tables reliees par cle primaire/etrangere.
-- idregular et idcontract referencent employee.id.
--------------------------------------------------------------------------
CREATE DATABASE IF NOT EXISTS subclass CHARACTER SET utf8mb4;

CREATE TABLE IF NOT EXISTS subclass.employee (
  id   INT NOT NULL AUTO_INCREMENT,
  name VARCHAR(60),
  PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS subclass.regular_employee (
  idregular INT NOT NULL,   -- cle primaire ET etrangere vers employee.id
  salary    FLOAT,
  bonus     INT,
  PRIMARY KEY (idregular),
  CONSTRAINT fk_regular_employee FOREIGN KEY (idregular)
    REFERENCES subclass.employee (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS subclass.contract_employee (
  idcontract        INT NOT NULL,  -- cle primaire ET etrangere vers employee.id
  pay_per_hour      FLOAT,
  contract_duration VARCHAR(45),
  PRIMARY KEY (idcontract),
  CONSTRAINT fk_contract_employee FOREIGN KEY (idcontract)
    REFERENCES subclass.employee (id)
) ENGINE=InnoDB;

--------------------------------------------------------------------------
-- 3eme strategie : table par classe concrete (table per class)
-- Schema "concreteclass" : une table complete par classe concrete,
-- plus une table de generation d'identifiants partagee.
--------------------------------------------------------------------------
CREATE DATABASE IF NOT EXISTS concreteclass CHARACTER SET utf8mb4;

CREATE TABLE IF NOT EXISTS concreteclass.regular_employee (
  id     INT NOT NULL,
  name   VARCHAR(60),
  salary FLOAT,
  bonus  INT,
  PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS concreteclass.contract_employee (
  id                INT NOT NULL,
  name              VARCHAR(60),
  pay_per_hour      FLOAT,
  contract_duration VARCHAR(45),
  PRIMARY KEY (id)
) ENGINE=InnoDB;

-- Table utilisee par @TableGenerator pour ne pas dupliquer les id
-- entre les deux tables concretes.
CREATE TABLE IF NOT EXISTS concreteclass.id_generator (
  gen_name  VARCHAR(50) NOT NULL,
  gen_value INT NOT NULL,
  PRIMARY KEY (gen_name)
) ENGINE=InnoDB;

INSERT IGNORE INTO concreteclass.id_generator (gen_name, gen_value)
VALUES ('employee_id', 0);
