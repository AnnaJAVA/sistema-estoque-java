CREATE DATABASE IF NOT EXISTS estoque;

USE estoque;

CREATE TABLE IF NOT EXISTS produtos(
    id INT PRIMARY KEY AUTO_INCREMENT NOT NULL,
    nome VARCHAR (100),
    preco DECIMAL (10,2),
    quantidade int
);
