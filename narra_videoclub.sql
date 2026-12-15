create database narra_videoclub;
use narra_videoclub;

-- ======= CLIENTES =====

create table cliente(
	rut_cliente int primary key,
    dv_cliente char(1) not null,
    nombres_cliente varchar(50) not null,
    apellidos_cliente varchar(50) not null,
    telefono_cliente varchar(15) not null,
    correo_cliente varchar(100)
);
create table empleado(
	rut_empleado int primary key,
    dv_empleado char(1) not null,
    nombres_empleado varchar(50) not null,
    apellidos_empleado varchar (50) not null,
    telefono_empleado varchar(15) not null,
    correo_empleado varchar(100) not null
);
insert into empleado (rut_empleado,dv_empleado,nombres_empleado,apellidos_empleado,telefono_empleado,correo_empleado)
values (12345678,9,'Jane','Doe','+56911223344','user@mail.com');


-- ========== PRODUCTOS =========

create table producto(
	id_producto int auto_increment primary key,
	nombre_producto varchar(100) not null,
	anio_producto int not null,
    tipo_producto varchar(25) not null,
	constraint ck_anio check (anio_producto >= 1880),
    constraint ck_tipo check(tipo_producto = 'Película' or tipo_producto = 'Serie')
)auto_increment = 1000;

insert into producto(nombre_producto, anio_producto, tipo_producto)
values ('Shrek', 2001, 'Película');

create table pelicula(
	fk_id_producto int primary key,
    director varchar(100) not null,
    duracion int not null,
    constraint fk_id_producto_pelicula foreign key (fk_id_producto) references producto(id_producto)
);
insert into pelicula(fk_id_producto, director, duracion)
values (1000, 'Andrew Adamson & Vicky Jenson', 90);

create table serie(
	fk_id_producto int primary key,
    saga varchar(100) not null,
    nro_temporada int not null,
    nro_episodios int not null,
    constraint fk_id_producto_serie foreign key (fk_id_producto) references producto(id_producto)
);

create table ejemplar(
	id_ejemplar varchar(7) primary key,
    fk_id_producto int not null,
    dv_ejemplar int not null,
    estado_ejemplar varchar(20) not null,
    precio_ejemplar int not null,
    dias_prestamo int not null,
    constraint ck_estado_ejemplar check(
    estado_ejemplar = 'Disponible' or
    estado_ejemplar = 'Rentado' or
    estado_ejemplar = 'En revisión' or
    estado_ejemplar = 'No devuelto'),
    constraint fk_id_producto_ejemplar foreign key (fk_id_producto) references producto(id_producto)
);


DELIMITER $$

CREATE TRIGGER trg_ejemplar_before_insert
BEFORE INSERT ON ejemplar
FOR EACH ROW
BEGIN
    IF NEW.dv_ejemplar IS NULL OR NEW.dv_ejemplar <= 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'dv_ejemplar debe ser un número de copia mayor que 0';
    END IF;

    SET NEW.id_ejemplar = CONCAT(NEW.fk_id_producto, '-', NEW.dv_ejemplar);
END$$

DELIMITER ;

insert into ejemplar(fk_id_producto, dv_ejemplar, estado_ejemplar,precio_ejemplar,dias_prestamo)
values (1000, 1, 'En revisión',2590,7), (1000, 2, 'Disponible',2590,7);

-- ============ ACCIONES ============
create table prestamo(
	id_prestamo int auto_increment primary key,
	fk_id_ejemplar varchar(7) not null,
	fecha_ingreso date not null,
	fecha_limite date not null,
	fk_rut_cliente int not null,
	constraint fk_rut_cliente_prestamo foreign key (fk_rut_cliente) references cliente(rut_cliente),
	constraint fk_id_ejemplar_renta foreign key (fk_id_ejemplar)references ejemplar(id_ejemplar)
)auto_increment = 10000;

create table boleta(
	id_boleta int auto_increment primary key,
	fecha_emision date not null,
	total int not null,
	fk_rut_cliente int not null,
	fk_rut_empleado int not null,
    constraint fk_rut_cliente_boleta foreign key (fk_rut_cliente) references cliente (rut_cliente),
	constraint fk_rut_empleado_boleta foreign key (fk_rut_empleado) references empleado(rut_empleado)
);
-- tabla intermedia entre prestamo y voleta
create table detalle_boleta_prestamo(
	fk_id_boleta int not null,
    fk_id_prestamo int not null,
    primary key (fk_id_boleta, fk_id_prestamo),
    constraint fk_detalle_boleta foreign key (fk_id_boleta) references boleta(id_boleta),
    constraint fk_detalle_prestamo foreign key (fk_id_prestamo) references prestamo(id_prestamo)
);

create table devolucion(
	id_devolucion int auto_increment primary key,
	fk_id_prestamo int not null,
    dias_atraso int not null,
    total_pagar int not null,
    fk_id_boleta int,
    constraint ck_dias_atraso check (dias_atraso >= 0),
    constraint fk_id_prestamo_devolucion foreign key (fk_id_prestamo) references prestamo(id_prestamo),
    constraint fk_id_boleta_devolucion foreign key (fk_id_boleta) references boleta(id_boleta)
)auto_increment = 10000;

commit;