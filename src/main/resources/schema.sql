-- Run this once before starting the backend
CREATE DATABASE IF NOT EXISTS hospital_db;
USE hospital_db;

-- Spring Boot (JPA) will auto-create the 'patients' table
-- but you can also create it manually:

CREATE TABLE IF NOT EXISTS patients (
  id          BIGINT AUTO_INCREMENT PRIMARY KEY,
  name        VARCHAR(150) NOT NULL,
  age         INT NOT NULL,
  gender      VARCHAR(20) NOT NULL,
  blood_group VARCHAR(5),
  phone       VARCHAR(15),
  disease     VARCHAR(255) NOT NULL,
  status      VARCHAR(50) NOT NULL DEFAULT 'Active',
  admit_date  DATE,
  notes       TEXT
);
