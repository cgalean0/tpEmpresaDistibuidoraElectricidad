USE EmpresaDistribucionElectrica;
-- Insertamos Usuarios
INSERT INTO Usuario (nro_usuario, direccion, tel)
VALUES (0,'Av. Velez Sarsfield', '0358-4676200'),
	   (1,'Belgrano 1234', '011-4555-8901'),
	   (2,'Sarmiento 550', '3584123456'),
       (3,'Ruta 8 Km 601', '+5493585001234'),
       (4,'Paseo de la Ribera', '0358-154123123'),
       (5,'Moreno 801, Piso 2', '0261-420-1234'),
       (6,'Alvear 750', '3515123456'),
       (7,'Colon 987', '011-15-5678-9012'),
       (8,'San Martin 300', '490-1122'),
       (9,'Ituzaingo 1120', '0358-466-1212'),
       (10,'Bv. Roca 350', '3584990123'),
       (11,'Sobremonte 1500', '0299-442-5678'),
       (12,'Mendoza 475', '1160504030'),
       (13,'Gral. Paz 190, 1A', '0351-422-9090'),
       (14,'Fotheringham 234', '3585112233');
-- Insertamos Personas
INSERT INTO Persona (nro_usuario, dni, NombreYApellido)
VALUES (0,'28456123', 'Carlos Alberto Rodriguez'), 
	   (1,'30123456', 'Maria Elena Gomez'), 
       (2,'32789012', 'Juan Ignacio Perez'), 
       (3,'25987654', 'Laura Beatriz Fernandez'), 
       (4,'35456789', 'Miguel Angel Lopez'),
       (5,33890123, 'Javier Alejandro Torres'),
       (6,27567890, 'Valeria Beatriz Sosa'),
       (7,39012345, 'Lucas Martin Acosta'),
       (8,34765432, 'Silvia Gabriela Pereyra');

-- Insertar Empleados
INSERT INTO Empleado (nro_usuario, sueldo)
VALUES (5,500000),
	   (6,1400000),
       (7,1400000),
       (8,700000);

-- Insertamos Empresas
INSERT INTO Empresa (nro_usuario, Capacidad, CUIT)
VALUES (9,15000, '30-71001234-5'),
	   (10,50000, '30-65432109-8'),
       (11,7500, '33-70123456-9'),
       (12,20000, '27-50123890-3'),
       (13,100000, '30-71122334-4'),
       (14,12000, '30-68901234-7');

-- Insertamos los materiales
INSERT INTO Material (cod_material, descripcion)
VALUES (101, 'Fusible 15A tipo T'),
	  (102, 'Cable unipolar 6mm (metro)'),
      (103, 'Medidor monofásico digital'),
      (104, 'Poste de madera 9m'),
      (105, 'Jabalina 5/8" x 1.5m'),
      (106, 'Caja para medidor IP65'),
      (107, 'Conector bimetálico 16mm'),
      (108, 'Transformador 50 kVA');

-- Insertamos La lista de motivos
INSERT INTO Motivo (cod_motivo, descripcion)
VALUES (10, 'Corte total de suministro en domicilio'),
	   (20, 'Baja tensión recurrente'),
       (30, 'Poste caído o dañado'),
       (40, 'Chispas en transformador'),
       (50, 'Medidor no registra consumo'),
       (60, 'Cables cortados en vía pública');
      
INSERT INTO Reclamo (nro_reclamo, fecha, hora, fecha_resolucion, nro_usuario, cod_motivo)
VALUES (1001, '2025-10-15', '08:30:00', '2025-10-15', 0, 10),
	   (1002, '2025-10-16', '10:15:00', '2025-10-17', 9, 40),
       (1003, '2025-10-17', '14:00:00', NULL, 1, 20),
       (1004, '2025-10-18', '11:20:00', '2025-10-18', 12, 30),
       (1005, '2025-10-19', '09:00:00', NULL, 3, 10),
       (1006, '2025-10-20', '17:45:00', '2025-10-21', 10, 50),
       (1007, '2025-10-21', '11:00:00', NULL, 0, 20),
       (1008, '2025-10-21', '15:10:00', NULL, 5, 60);
       
-- Insertamos los Empleados que tienen derivados ciertos reclamos
INSERT INTO tieneDerivado (nro_usuario, nro_reclamo)
VALUES (5, 1001),
	   (6, 1002),
       (7, 1003),
       (8, 1004),
       (5, 1005),
       (6, 1006),
       (7, 1007),
       (8, 1008),
       (5, 1003),
       (7, 1008);
       
-- Insertamos los reclamos que tienen rellamados
INSERT INTO Rellamado (nro_reclamo, nro_rellamado, fecha, hora)
VALUES (1003, 1, '2025-10-18', '09:00:00'),
	   (1005, 1, '2025-10-19', '15:00:00'),
       (1005, 2, '2025-10-20', '08:00:00'),
       (1007, 1, '2025-10-21', '18:00:00'),
       (1008, 1, '2025-10-21', '19:30:00');
       
-- Insertamos los materiales que fueron utilizados durante cada reclamo para solucionarlo
INSERT INTO materialUsado (nro_reclamo, cod_material, cantidad)
VALUES (1001, 101, 2),
	   (1001, 102, 10),
       (1002, 108, 1),
       (1002, 107, 4),
       (1004, 104, 1),
       (1006, 103, 1),
       (1006, 106, 1);
