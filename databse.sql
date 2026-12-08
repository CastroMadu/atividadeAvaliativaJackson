CREATE DATABASE IF NOT EXISTS campeonato CHARACTER SET utf8mb4;
USE campeonato;

CREATE TABLE robo (
    codigo INT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    ataque INT NOT NULL,
    defesa INT NOT NULL,
    energia INT NOT NULL DEFAULT 100,
    vitorias INT NOT NULL DEFAULT 0,
    derrotas INT NOT NULL DEFAULT 0,
    empates INT NOT NULL DEFAULT 0,
    pontos INT NOT NULL DEFAULT 0,
    combates INT NOT NULL DEFAULT 0,
    tipo VARCHAR(20) NOT NULL,
    CHECK (codigo > 0),
    CHECK (ataque BETWEEN 10 AND 30),
    CHECK (defesa BETWEEN 0 AND 20),
    CHECK (energia BETWEEN 0 AND 100),
    CHECK (vitorias >= 0),
    CHECK (derrotas >= 0),
    CHECK (empates >= 0),
    CHECK (pontos >= 0),
    CHECK (combates >= 0),
    CHECK (tipo IN ('Ofensivo', 'Defensivo', 'Equilibrado'))
);
-- A trigger para simular a falha
DELIMITER //
CREATE TRIGGER falha BEFORE UPDATE ON robo
FOR EACH ROW
BEGIN
  IF NEW.codigo = 2 THEN
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'falha simulada';
  END IF;
END//
DELIMITER ;

-- remover a trigger 
DROP TRIGGER falha; 