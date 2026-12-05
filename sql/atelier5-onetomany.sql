-- Atelier 5 : Les associations sous Hibernate (OneToMany / ManyToOne)
-- Schema "onetomany" : un EMPLOYEE possede 1..* ACCOUNT ; chaque ACCOUNT
-- appartient a un seul EMPLOYEE via la cle etrangere idemployee.

CREATE DATABASE IF NOT EXISTS onetomany CHARACTER SET utf8mb4;

CREATE TABLE IF NOT EXISTS onetomany.EMPLOYEE (
  ID         INT NOT NULL AUTO_INCREMENT,
  FIRST_NAME VARCHAR(60),
  LAST_NAME  VARCHAR(60),
  EMAIL      VARCHAR(120),
  PRIMARY KEY (ID)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS onetomany.ACCOUNT (
  IDACCOUNT  INT NOT NULL AUTO_INCREMENT,
  ACC_NUMBER VARCHAR(60),
  -- Cle etrangere vers EMPLOYEE.ID : plusieurs comptes pour un employe.
  idemployee INT,
  PRIMARY KEY (IDACCOUNT),
  CONSTRAINT fk_account_employee FOREIGN KEY (idemployee)
    REFERENCES onetomany.EMPLOYEE (ID)
) ENGINE=InnoDB;
