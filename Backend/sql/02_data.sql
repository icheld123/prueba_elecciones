INSERT INTO partido (id, nombre, siglas, descripcion) VALUES
(1, 'Pacto Histórico', 'PH', 'Coalición política de izquierda'),
(2, 'Centro Democrático', 'CD', 'Partido político de centro derecha'),
(3, 'Partido Liberal Colombiano', 'PLC', 'Partido tradicional colombiano'),
(4, 'Partido Conservador Colombiano', 'PCC', 'Partido conservador tradicional'),
(5, 'Alianza Verde', 'AV', 'Partido político ambientalista');

INSERT INTO cargo (id, nombre, ambito) VALUES
(1, 'Presidente',                'nacional'),
(2, 'Gobernador',                'departamental'),
(3, 'Alcalde',                   'municipal'),
(4, 'Senador',                   'nacional'),
(5, 'Representante a la Cámara', 'departamental');

INSERT INTO candidato
(id, nombre, apellido, documento, partido_id, cargo_id, ubicacion_id, activo)
VALUES
(1, 'Gustavo',     'Bolívar',       '100000001', 1, 4, NULL, true),
(2, 'María',       'Fernanda Cabal','100000002', 2, 4, NULL, true),
(3, 'Alejandro',   'Gaviria',       '100000003', 3, 4, NULL, true),
(4, 'Enrique',     'Peñalosa',      '100000004', 5, 4, NULL, true),
(5, 'Juan Carlos', 'Echeverry',     '100000005', 4, 4, NULL, true);

INSERT INTO voto (id, candidato_id, fecha_hora) VALUES
(1, 1, NOW()),
(2, 1, NOW()),
(3, 1, NOW()),
(4, 2, NOW()),
(5, 2, NOW()),
(6, 3, NOW()),
(7, 3, NOW()),
(8, 3, NOW()),
(9, 4, NOW()),
(10, 5, NOW());

INSERT INTO departamento (id, nombre) VALUES
(1, 'Amazonas'),
(2, 'Antioquia'),
(3, 'Arauca'),
(4, 'Atlántico'),
(5, 'Bolívar'),
(6, 'Boyacá'),
(7, 'Caldas'),
(8, 'Caquetá'),
(9, 'Casanare'),
(10, 'Cauca'),
(11, 'Cesar'),
(12, 'Chocó'),
(13, 'Córdoba'),
(14, 'Cundinamarca'),
(15, 'Guainía'),
(16, 'Guaviare'),
(17, 'Huila'),
(18, 'La Guajira'),
(19, 'Magdalena'),
(20, 'Meta'),
(21, 'Nariño'),
(22, 'Norte de Santander'),
(23, 'Putumayo'),
(24, 'Quindío'),
(25, 'Risaralda'),
(26, 'San Andrés y Providencia'),
(27, 'Santander'),
(28, 'Sucre'),
(29, 'Tolima'),
(30, 'Valle del Cauca'),
(31, 'Vaupés'),
(32, 'Vichada'),
(33, 'Bogotá D.C.');

INSERT INTO municipio (id, nombre, departamento_id) VALUES
(33, 'Envigado', 2),
(34, 'Bello', 2),
(35, 'Itagüí', 2),
(36, 'Rionegro', 2),
(37, 'Soacha', 14),
(38, 'Chía', 14),
(39, 'Zipaquirá', 14),
(40, 'Facatativá', 14),
(41, 'Palmira', 30),
(42, 'Buenaventura', 30),
(43, 'Tuluá', 30),
(44, 'Buga', 30),
(45, 'Soledad', 4),
(46, 'Malambo', 4),
(47, 'Sabanalarga', 4),
(48, 'Floridablanca', 27),
(49, 'Girón', 27),
(50, 'Piedecuesta', 27),
(51, 'Dosquebradas', 25),
(52, 'Santa Rosa de Cabal', 25),
(53, 'Fusagasugá', 14),
(54, 'Girardot', 14),
(55, 'Mosquera', 14),
(56, 'Funza', 14),
(57, 'Madrid', 14),
(58, 'Jamundí', 30),
(59, 'Yumbo', 30),
(60, 'Turbo', 2);

