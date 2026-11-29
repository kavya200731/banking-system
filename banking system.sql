CREATE DATABASE IF NOT EXISTS banking_db;

USE banking_db;

CREATE TABLE IF NOT EXISTS bank_accounts (
    accountId INT PRIMARY KEY,
    customerName VARCHAR(100),
    accountType VARCHAR(30),
    balance DOUBLE
);