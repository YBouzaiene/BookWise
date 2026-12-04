-- Atelier 3 section 3 : base demo
CREATE DATABASE IF NOT EXISTS demo CHARACTER SET utf8mb4;
CREATE TABLE IF NOT EXISTS demo.employee (
  EmpID INT NOT NULL PRIMARY KEY,
  EmpName VARCHAR(60) NOT NULL,
  EmpAge INT NOT NULL,
  EmpDept VARCHAR(45) NOT NULL
);
INSERT IGNORE INTO demo.employee VALUES (1,'Provider Demo',35,'Decision Support');

-- Atelier 3 section 5 / Atelier 4 : base BookWise (equivalent de gestionetudiants)
CREATE DATABASE IF NOT EXISTS bookwise CHARACTER SET utf8mb4;
CREATE TABLE IF NOT EXISTS bookwise.customer (
  id INT NOT NULL PRIMARY KEY,
  nom VARCHAR(45)
);