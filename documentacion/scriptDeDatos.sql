USE EmpresaDistribucionElectrica;
-- Insertamos Usuarios
INSERT INTO Usuario (direccion, tel)
VALUES ('Av. Velez Sarsfield', '0358-4676200'),
	   ('Belgrano 1234', '011-4555-8901'),
	   ('Sarmiento 550', '3584123456'),
       ('Ruta 8 Km 601', '+5493585001234'),
       ('Paseo de la Ribera', '0358-154123123'),
       ('Moreno 801, Piso 2', '0261-420-1234'),
       ('Alvear 750', '3515123456'),
       ('Colon 987', '011-15-5678-9012'),
       ('San Martin 300', '490-1122'),
       ('Ituzaingo 1120', '0358-466-1212'),
       ('Bv. Roca 350', '3584990123'),
       ('Sobremonte 1500', '0299-442-5678'),
       ('Mendoza 475', '1160504030'),
       ('Gral. Paz 190, 1A', '0351-422-9090'),
       ('Fotheringham 234', '3585112233');
-- Insertamos Personas
INSERT INTO Persona (nro_usuario, dni, NombreYApellido)
VALUES (1,'28456123', 'Carlos Alberto Rodriguez'), 
	   (2,'30123456', 'Maria Elena Gomez'), 
       (3,'32789012', 'Juan Ignacio Perez'), 
       (4,'25987654', 'Laura Beatriz Fernandez'), 
       (5,'35456789', 'Miguel Angel Lopez'),
       (6,33890123, 'Javier Alejandro Torres'),
       (7,27567890, 'Valeria Beatriz Sosa'),
       (8,39012345, 'Lucas Martin Acosta'),
       (9,34765432, 'Silvia Gabriela Pereyra');

-- Insertar Empleados
INSERT INTO Empleado (nro_usuario, sueldo)
VALUES (6,500000),
	   (7,1400000),
       (8,1400000),
       (9,700000);

-- Insertamos Empresas
INSERT INTO Empresa (nro_usuario, Capacidad, CUIT)
VALUES (10,15000, '30-71001234-5'),
	   (11,30000, '30-65432109-8'),
       (12,7500, '33-70123456-9'),
       (13,20000, '27-50123890-3'),
       (14,1000, '30-71122334-4'),
       (15,12000, '30-68901234-7');

select * from Usuario;
-- Insertamos los materiales
INSERT INTO Material (descripcion)
VALUES ('Fusible 15A tipo T'),
	  ('Cable unipolar 6mm (metro)'),
      ('Medidor monofásico digital'),
      ('Poste de madera 9m'),
      ('Jabalina 5/8" x 1.5m'),
      ('Caja para medidor IP65'),
      ('Conector bimetálico 16mm'),
      ('Transformador 50 kVA');

-- Insertamos La lista de motivos
INSERT INTO Motivo (descripcion)
VALUES ('Corte total de suministro en domicilio'),
	   ('Baja tensión recurrente'),
       ('Poste caído o dañado'),
       ('Chispas en transformador'),
       ('Medidor no registra consumo'),
       ('Cables cortados en vía pública');
      
INSERT INTO Reclamo (fecha, hora, fecha_resolucion, nro_usuario, cod_motivo)
VALUES ('2025-10-15', '08:30:00', '2025-10-15', 1, 1),
	   ('2025-10-16', '10:15:00', '2025-10-17', 9, 4),
       ('2025-10-17', '14:00:00', NULL, 1, 2),
       ('2025-10-18', '11:20:00', '2025-10-18', 12, 3),
       ('2025-10-19', '09:00:00', NULL, 3, 1),
       ('2025-10-20', '17:45:00', '2025-10-21', 10, 5),
       ('2025-10-21', '11:00:00', NULL, 13, 2),
       ('2025-10-21', '15:10:00', NULL, 5, 6);
       
-- Insertamos los Empleados que tienen derivados ciertos reclamos
INSERT INTO tieneDerivado (nro_usuario, nro_reclamo)
VALUES (9, 1),
	   (6, 2),
       (7, 3),
       (8, 4),
       (9, 5),
       (6, 6),
       (7, 7),
       (8, 8),
       (9, 3),
       (7, 8);
       
-- Insertamos los reclamos que tienen rellamados
INSERT INTO Rellamado (nro_reclamo, nro_rellamado, fecha, hora)
VALUES (1, 1, '2025-10-18', '09:00:00'),
	   (2, 1, '2025-10-19', '15:00:00'),
       (3, 2, '2025-10-20', '08:00:00'),
       (4, 1, '2025-10-21', '18:00:00'),
       (5, 1, '2025-10-21', '19:30:00');
       
-- Insertamos los materiales que fueron utilizados durante cada reclamo para solucionarlo
INSERT INTO materialUsado (nro_reclamo, cod_material, cantidad)
VALUES (1, 1, 2),
	   (1, 2, 10),
       (2, 8, 1),
       (2, 7, 4),
       (4, 4, 1),
       (6, 3, 1),
       (6, 6, 1);
