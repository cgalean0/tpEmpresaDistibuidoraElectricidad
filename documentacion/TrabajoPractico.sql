drop database if exists `EmpresaDistribucionElectrica`;
Create database EmpresaDistribucionElectrica;
use EmpresaDistribucionElectrica;
drop table if exists `Usuario`;
create table `Usuario`(
nro_usuario integer primary key auto_increment,
direccion varchar(20),
tel varchar(20)
);
drop table if exists `Empresa`;
create table `Empresa`(
nro_usuario integer primary key,
Capacidad integer,
CUIT varchar(13),
constraint checkCapacidad check (Capacidad > 0 and Capacidad < 50000),
constraint fkUsuarioEmpresa foreign key (nro_usuario) references Usuario(nro_usuario) on delete cascade
);
drop table if exists `Persona`;
create table `Persona`(
nro_usuario integer primary key,
dni varchar(8) not null unique,
NombreYApellido varchar(30),
constraint checkDni check (dni < 1000000000),
constraint fkUsuarioPersona foreign key (nro_usuario) references Usuario(nro_usuario) on delete cascade
);
drop table if exists `Empleado`;
create table `Empleado`(
nro_usuario integer primary key,
sueldo integer,
constraint fkPersonaEmpleado foreign key (nro_usuario) references Persona(nro_usuario) on delete cascade
);
drop table if exists `Motivo`;
create table `Motivo`(
cod_motivo integer primary key auto_increment,
descripcion varchar(100)
);
drop table if exists `Reclamo`;
create table `Reclamo`(
nro_reclamo integer primary key auto_increment,
fecha date,
hora time,
fecha_resolucion date,
nro_usuario integer,
cod_motivo integer,
constraint fkUsuarioReclamo foreign key (nro_usuario) references Usuario(nro_usuario) on delete cascade,
constraint fkMotivoReclamo foreign key (cod_motivo) references Motivo(cod_motivo)
);
drop table if exists `Material`;
create table `Material`(
cod_material integer primary key auto_increment,
descripcion varchar(100)
);
drop table if exists `Rellamado`;
create table `Rellamado`(
nro_reclamo integer,
nro_rellamado smallint,
fecha date,
hora time,
constraint PkRellamado primary key (nro_reclamo,nro_rellamado),
constraint fkReclamoRellamado foreign key (nro_reclamo) references Reclamo(nro_reclamo) on delete cascade
);
drop table if exists `tieneDerivado`;
create table `tieneDerivado`(
nro_usuario integer,
nro_reclamo integer,
constraint PkTieneDerivado primary key (nro_reclamo,nro_usuario),
constraint fkEmpleado foreign key (nro_usuario) references Empleado(nro_usuario) on delete cascade,
constraint fkReclamo foreign key (nro_reclamo) references Reclamo(nro_reclamo) on delete cascade
);
drop table if exists `materialUsado`;
create table `materialUsado`(
nro_reclamo integer,
cod_material integer,
cantidad integer,
constraint PkmaterialUsado primary key (nro_reclamo,cod_material),
constraint fkMaterial foreign key (cod_material) references Material(cod_material),
constraint fkReclamoMaterialUsado foreign key (nro_reclamo) references Reclamo(nro_reclamo) on delete cascade
);

drop table if exists `auditoria`;
create table `auditoria` (
	nro_reclamo integer,
    fecha_eliminacion date,
    usuario_db varchar(50)
);
DELIMITER $$
create trigger audit
after delete on Reclamo
for each row
begin
	insert into auditoria (
		nro_reclamo,
        fecha_eliminacion,
        usuario_db
    ) values (OLD.nro_reclamo, NOW(), CURRENT_USER());
end;
$$
DELIMITER ;