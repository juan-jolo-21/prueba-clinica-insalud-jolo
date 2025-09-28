CREATE TABLE persona (
    id SERIAL PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    apellido_paterno VARCHAR(100) NOT NULL,
    apellido_materno VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    celular VARCHAR(15)
);

CREATE TABLE empleado (
    id SERIAL PRIMARY KEY,
    persona_id INT NOT NULL,
    rol VARCHAR(20) NOT NULL CHECK (rol IN ('MEDICO', 'ADMIN')),
    CONSTRAINT fk_persona FOREIGN KEY (persona_id) REFERENCES persona (id)
);

CREATE TABLE especialidad (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL
);

CREATE TABLE medico_especialidad (
    id SERIAL PRIMARY KEY,
    empleado_id INT NOT NULL,
    especialidad_id INT NOT NULL,
    CONSTRAINT fk_empleado FOREIGN KEY (empleado_id) REFERENCES empleado (id),
    CONSTRAINT fk_especialidad FOREIGN KEY (especialidad_id) REFERENCES especialidad (id)
);

INSERT INTO especialidad (nombre) VALUES
('Medicina General'),
('Pediatría'),
('Ginecología'),
('Cardiología');

INSERT INTO persona (nombres, apellido_paterno, apellido_materno, email, celular) VALUES
('Lady Dayanne', 'Cadenillas', 'Rivera', 'lady.cadenillas@insalud.pe', '900111111'),
('Marlon Franco', 'Reynoso', 'Salazar', 'marlon.reynoso@insalud.pe', '900111112'),
('David Andres', 'Matta', 'Hoyos', 'david.matta@insalud.pe', '900111113'),
('Sandra Brillit', 'Chavarry', 'Alvarez', 'sandra.chavarry@insalud.pe', '900111114'),
('Eduardo Axel', 'Pullo', 'Pisco', 'eduardo.pullo@insalud.pe', '900111115'),
('Jesus Andres', 'Lujan', 'Carrion', 'jesus.lujan@insalud.pe', '900111116'),
('Jenniffer Johanna', 'Ponte', 'Guerrero', 'jenniffer.ponte@insalud.pe', '900111117'),
('Erick Adrian', 'Lazaro', 'Llacua', 'erick.lazaro@insalud.pe', '900111118'),
('Jesus Damian', 'Soto', 'Morante', 'jesus.soto@insalud.pe', '900111119'),
('Walter Alvaro', 'Arauco', 'Vera', 'walter.arauco@insalud.pe', '900111120'),
('Ashley Elena', 'Barahona', 'Carrillo', 'ashley.barahona@insalud.pe', '900111121'),
('Alvaro Daniel', 'Espiritu', 'Inga', 'alvaro.espiritu@insalud.pe', '900111122'),
('Maria Fernanda', 'Martinez', 'Bobadilla', 'maria.martinez@insalud.pe', '900111123'),
('Mateo Andres', 'Chuan', 'Simon', 'mateo.chuan@insalud.pe', '900111124'),
('Leslie Yuliana', 'Farro', 'Gamarra', 'leslie.farro@insalud.pe', '900111125'),
('Abigail Marife', 'Montes', 'Yngar', 'abigail.montes@insalud.pe', '900111126'),
('Johanna Irene', 'Valderrama', 'Fernandez', 'johanna.valderrama@insalud.pe', '900111127'),
('Luis Miguel', 'Casas', 'Moya', 'luis.casas@insalud.pe', '900111128'),
('Briana Nicole', 'Jimenez', 'Samillan', 'briana.jimenez@insalud.pe', '900111129'),
('Jose Antonio', 'Parraguez', 'Castro', 'jose.parraguez@insalud.pe', '900111130'),
('Freddy Gabriel', 'Tinoco', 'Palacios',   'freddy.tinoco@insalud.pe',      '900111131'),
('Sergio Gorki',   'Argandona', 'Mamani',   'sergio.argandona@insalud.pe',  '900111132'),
('Gerson Georgino','Quito',     'Polo',      'gerson.quito@insalud.pe',      '900111133'),
('Cecilia Gabriela','Cilloniz','Valenzuela','cecilia.cilloniz@insalud.pe',  '900111134'),
('Angie Alexandra','Olaya',    'Silupu',    'angie.olaya@insalud.pe',       '900111135'),
('Mayra Alexandra','Ortiz',    'Aranibar',  'mayra.ortiz@insalud.pe',       '900111136'),
('Suri Maritza',   'Flores',    'Mendoza',   'suri.flores@insalud.pe',       '900111137'),
('Mayra Daniela',  'Ceron',     'Velarde',   'mayra.ceron@insalud.pe',       '900111138'),
('Jahir Rodrigo',  'Bojorquez', 'Arevalo',   'jahir.bojorquez@insalud.pe',   '900111139'),
('Diego Elias',    'Soto',      'Bejar',     'diego.soto@insalud.pe',        '900111140'),
('Jyoti Enrique',  'Rospigliosi','Pinedo',   'jyoti.rospigliosi@insalud.pe', '900111141'),
('Julia Melissa',  'Pradell',   'Lartiga',   'julia.pradell@insalud.pe',     '900111142'),
('Andrea Juliana', 'Coria',     'Aliaga',    'andrea.coria@insalud.pe',      '900111143');

INSERT INTO empleado (persona_id, rol) VALUES
(2, 'MEDICO'),   
(4, 'MEDICO'),   
(5, 'MEDICO'),   
(8, 'MEDICO'),   
(10, 'MEDICO'),  
(13, 'MEDICO'),  
(16, 'MEDICO'),  
(19, 'MEDICO');  

INSERT INTO empleado (persona_id, rol) VALUES
(6, 'ADMIN'), 
(18, 'ADMIN'); 

INSERT INTO medico_especialidad (empleado_id, especialidad_id) VALUES
(1, 1),
(2, 2),
(3, 3),
(4, 4),
(5, 1),
(6, 2),
(7, 3),
(8, 4);

CREATE TABLE paciente (
    id SERIAL PRIMARY KEY,
    persona_id INT NOT NULL,
    estado VARCHAR(20) NOT NULL CHECK (estado IN ('ACTIVO','INACTIVO','EN_TRATAMIENTO','SUSPENDIDO')),
    CONSTRAINT fk_paciente_persona FOREIGN KEY (persona_id) REFERENCES persona (id)
);

INSERT INTO paciente (persona_id, estado) VALUES
(1, 'ACTIVO'),        
(3, 'EN_TRATAMIENTO'),
(7, 'ACTIVO'),        
(9, 'SUSPENDIDO'),    
(11, 'ACTIVO'),       
(12, 'EN_TRATAMIENTO'),
(14, 'INACTIVO'),     
(15, 'ACTIVO'),       
(17, 'EN_TRATAMIENTO'),
(20, 'ACTIVO'),       
(21, 'ACTIVO'),        
(22, 'INACTIVO'),      
(23, 'EN_TRATAMIENTO'),
(24, 'ACTIVO'),        
(25, 'SUSPENDIDO'),    
(26, 'ACTIVO'),        
(27, 'EN_TRATAMIENTO'),
(28, 'ACTIVO'),        
(29, 'ACTIVO'),        
(30, 'SUSPENDIDO'),    
(31, 'ACTIVO'),        
(32, 'EN_TRATAMIENTO'),
(33, 'ACTIVO');        



CREATE TABLE atencion (
    id SERIAL PRIMARY KEY,
    fecha DATE NOT NULL,
    motivo VARCHAR(255) NOT NULL,
    paciente_id INT NOT NULL,
    empleado_id INT NOT NULL,
    estado VARCHAR(20) NOT NULL CHECK (estado IN ('programado','en curso','finalizado','cancelado'))
);

-- Relaciones
ALTER TABLE atencion 
    ADD CONSTRAINT fk_atencion_paciente FOREIGN KEY (paciente_id) REFERENCES paciente(id);

ALTER TABLE atencion 
    ADD CONSTRAINT fk_atencion_empleado FOREIGN KEY (empleado_id) REFERENCES empleado(id);


INSERT INTO atencion (fecha, motivo, paciente_id, empleado_id, estado) VALUES
('2025-09-01', 'motivo-atención-1', 1, 2, 'programado'),
('2025-09-02', 'motivo-atención-2', 2, 4, 'en curso'),
('2025-09-03', 'motivo-atención-3', 3, 7, 'finalizado'),
('2025-09-04', 'motivo-atención-4', 4, 1, 'cancelado'),
('2025-09-05', 'motivo-atención-5', 5, 6, 'programado'),
('2025-09-06', 'motivo-atención-6', 6, 3, 'en curso'),
('2025-09-07', 'motivo-atención-7', 7, 8, 'finalizado'),
('2025-09-08', 'motivo-atención-8', 8, 5, 'programado'),
('2025-09-09', 'motivo-atención-9', 9, 4, 'en curso'),
('2025-09-10', 'motivo-atención-10', 10, 2, 'finalizado');
