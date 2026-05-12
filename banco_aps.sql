CREATE DATABASE IF NOT EXISTS aps;
USE aps;

DROP TABLE IF EXISTS casos;
DROP TABLE IF EXISTS cidade;
DROP TABLE IF EXISTS doenca;

CREATE TABLE cidade (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    populacao INT NOT NULL
);

CREATE TABLE doenca (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(100) NOT NULL
);

CREATE TABLE casos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cidade_id INT,
    doenca_id INT,
    data DATE,
    quantidade INT,
    FOREIGN KEY (cidade_id) REFERENCES cidade(id),
    FOREIGN KEY (doenca_id) REFERENCES doenca(id)
);

INSERT INTO cidade (nome, populacao) VALUES
('Sao Bernardo do Campo', 810729),
('Diadema', 393237),
('Sao Caetano do Sul', 165655),
('Santo Andre', 748919),
('Maua', 418261);

INSERT INTO doenca (nome, descricao) VALUES
('Dengue', 'Infeccao viral transmitida pelo mosquito Aedes aegypti.'),
('Febre Amarela', 'Doenca viral grave transmitida por vetores.'),
('Zika Virus', 'Transmitida pelo Aedes, associada a casos de microcefalia.'),
('Chikungunya', 'Causa febre e dores intensas nas articulacoes.'),
('Leptospirose', 'Comum em areas urbanas apos enchentes.');

INSERT INTO casos (cidade_id, doenca_id, data, quantidade) VALUES
(1, 1, '2024-03-10', 45),
(2, 5, '2024-03-12', 8),
(3, 1, '2024-03-15', 12),
(4, 4, '2024-03-20', 25),
(5, 1, '2024-03-22', 38),
(4, 2, '2024-04-05', 2);
