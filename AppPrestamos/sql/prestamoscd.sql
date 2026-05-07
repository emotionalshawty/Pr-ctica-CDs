-- Ejercicio A: Creacion de la base de datos prestamoscd
-- Ejecutar en MySQL/MariaDB

DROP DATABASE IF EXISTS prestamoscd;
CREATE DATABASE prestamoscd CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE prestamoscd;

CREATE TABLE cds (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    titulo   VARCHAR(255) NOT NULL,
    autor    VARCHAR(255),
    genero   VARCHAR(100),
    prestamo VARCHAR(255)
);

INSERT INTO cds (titulo, autor, genero, prestamo) VALUES
('Plays Monk',                                'Jamie Saft Trio',           'Jazz',       NULL),
('The Bricktionary',                          'Boldy James & Harry Fraud', 'Hip-Hop',    'Prestado a Rosa el 11/09/2024'),
('Ballads of Harry Houdini',                  'Papa M',                    'Indie',      'Prestado a Marc el 15/09/2024'),
('Dead Slow',                                 'Heavy Moss',                'Rock',       NULL),
('¿Y Que Si Todo Acaba Mal?',                 'Kendall Pena',              'Pop',        'Prestado a Tomas el 22/10/2024'),
('Merciless',                                 'Body Count',                'Indie',      'Prestado a Julian el 01/11/2024'),
('Happy New Year EP',                         'The Staves',                'Country',    NULL),
('Real Striker Music',                        'Babyfxce E',                'Hip-Hop',    'Prestado a Esther el 17/11/2024'),
('Peace of Action',                           'Damu The Fudgemunk',        'Jazz',       NULL),
('Phantom Brickworks',                        'Bibio',                     'Electronic', 'Prestado a Josep el 01/12/2024'),
('10 Years of Rhythm Section International',  'Various Artists',           'Electronic', NULL),
('Wicked OST',                                'Various Artists',           'Pop',        NULL),
('Live From Brooklyn Paramount',              'Black Pumas',               'Rock',       'Prestado a Sandra el 02/11/2024'),
('In Rainbows',                               'Radiohead',                 'Rock',       NULL),
('Random Access Memories',                    'Daft Punk',                 'Electronic', 'Prestado a Laura el 05/12/2024'),
('Kind of Blue',                              'Miles Davis',               'Jazz',       NULL),
('Currents',                                  'Tame Impala',               'Indie',      'Prestado a Pol el 14/01/2025'),
('To Pimp a Butterfly',                       'Kendrick Lamar',            'Hip-Hop',    NULL),
('Folklore',                                  'Taylor Swift',              'Pop',        NULL),
('Back in Black',                             'AC/DC',                     'Rock',       'Prestado a Eva el 18/02/2025');
