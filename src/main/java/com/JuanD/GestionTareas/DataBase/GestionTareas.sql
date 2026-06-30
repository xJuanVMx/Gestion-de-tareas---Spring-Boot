create database GestionTareas;
use GestionTareas;

create table tarea(
id bigint primary key auto_increment,
titulo varchar(150),
descripcion text,
estado enum('PENDIENTE', 'EN_PROGRESO', 'COMPLETADA', 'CANCELADA') not null default 'PENDIENTE',
prioridad enum('BAJA', 'MEDIA', 'ALTA', 'URGENTE') not null,
fechaCreacion datetime,
fechaActualizacion datetime);

insert into tarea (titulo, descripcion, estado, prioridad, fechaCreacion, fechaActualizacion) values
('Diseñar logo de la empresa',    'Crear propuesta de logo en 3 variantes de color',  'COMPLETADA',  'ALTA',    '2025-06-01 08:00:00', '2025-06-03 17:30:00'),
('Reunión con el cliente',        'Preparar presentación del avance del proyecto',     'PENDIENTE',   'URGENTE', '2025-06-10 09:00:00', '2025-06-10 09:00:00'),
('Corregir errores del login',    'El formulario no valida el campo de contraseña',    'EN_PROGRESO', 'ALTA',    '2025-06-12 10:15:00', '2025-06-13 11:00:00'),
('Actualizar documentación',      'Revisar y actualizar el README del repositorio',    'PENDIENTE',   'BAJA',    '2025-06-14 08:30:00', '2025-06-14 08:30:00'),
('Migrar base de datos a la nube','Exportar y subir la BD al servidor de producción',  'CANCELADA',   'MEDIA',   '2025-06-05 07:00:00', '2025-06-08 16:45:00');


select*from tarea;
drop table tarea;
