CREATE DATABASE IF NOT EXISTS taskboard CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE taskboard;


CREATE TABLE IF NOT EXISTS boards (
id BIGINT AUTO_INCREMENT PRIMARY KEY,
name VARCHAR(150) NOT NULL,
description TEXT,
created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


-- use "board_columns" para evitar conflito com nomes do Information_Schema
CREATE TABLE IF NOT EXISTS board_columns (
id BIGINT AUTO_INCREMENT PRIMARY KEY,
board_id BIGINT NOT NULL,
name VARCHAR(100) NOT NULL,
position INT NOT NULL,
created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
CONSTRAINT fk_col_board FOREIGN KEY (board_id) REFERENCES boards(id) ON DELETE CASCADE
);


CREATE TABLE IF NOT EXISTS cards (
id BIGINT AUTO_INCREMENT PRIMARY KEY,
column_id BIGINT NOT NULL,
title VARCHAR(255) NOT NULL,
description TEXT,
position INT NOT NULL,
status ENUM('OPEN','BLOCKED','CANCELLED','DONE') DEFAULT 'OPEN',
created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
CONSTRAINT fk_card_col FOREIGN KEY (column_id) REFERENCES board_columns(id) ON DELETE CASCADE
);


CREATE INDEX IF NOT EXISTS idx_cards_column ON cards(column_id);


-- Dados de exemplo
INSERT INTO boards (name, description) VALUES ('Meu Board', 'Board de estudos');
SET @board_id = LAST_INSERT_ID();


INSERT INTO board_columns (board_id, name, position) VALUES
(@board_id, 'A Fazer', 0),
(@board_id, 'Fazendo', 1),
(@board_id, 'Feito', 2);


INSERT INTO cards (column_id, title, description, position, status)
SELECT id, CONCAT('Tarefa exemplo ', ROW_NUMBER() OVER()), 'Descrição', 0, 'OPEN'
FROM board_columns WHERE board_id = @board_id AND name = 'A Fazer' LIMIT 1;