DELETE FROM policies;
DELETE FROM users;

/* INSERT INTO users (first_name, last_name, email, user_password, created_at, last_access) VALUES 
('Rodrigo', 'García Carreño', 'rgcarreno@minsait.com', SHA2('rodrigo',256),'2025-10-16', '2025-10-16'),
('Raúl', 'Tébar Molina', 'rtebar@minsait.com', SHA2('raul',256),'2025-10-16', NULL),
('Ana', 'López Díaz', 'anald@gmail.com', SHA2('ana',256),'2025-08-11', NULL),
('Lucía', 'Gómez Lobo', 'luciagl@gmail.com', SHA2('lucia',256),'2024-05-18', '2025-09-10'),
('Juan', 'Colmenero', 'juanc@outlook.com', SHA2('juan',256),'2024-05-18', NULL),
('Pablo', 'López Ruiz', 'pablolr@yahoo.com', SHA2('pablo',256),'2025-08-11', '2025-10-16'),
('Samuel', 'Sevillano Morales', 'samuelsm@google.com', SHA2('samuel',256),'2023-02-22', '2025-10-02'),
('Luis', 'Rueda Rincón', 'luisrr@google.com', SHA2('luis',256),'2023-02-24', '2025-10-15'); */

INSERT INTO users (first_name, last_name, email, user_password, created_at, last_access, role) VALUES 
('Rodrigo', 'García Carreño', 'rgcarreno@minsait.com', '$2a$10$sdbjpr/iSusEJ2qeeLysKup/E5YF157AyVSNnCMLHF6giYW/YQlrS','2025-10-16', '2025-10-16', 'ADMIN'),
('Raúl', 'Tébar Molina', 'rtebar@minsait.com', '$2a$10$cbzfRcKi7MIqv1.uAoP10OTP9FjP3t0msD7tla9XCbEQfgsISnQE.','2025-10-16', NULL, 'ADMIN'),
('Ana', 'López Díaz', 'anald@gmail.com', '$2a$10$7zQyIRCZ5SExEEdDf0dGIOf95RxbOfKAY/s4QSpVXcXKUQ/h/fDRy','2025-08-11', NULL, 'USER'),
('Lucía', 'Gómez Lobo', 'luciagl@gmail.com', '$2a$10$bQZHJ0I8Lvjp.Osdj24voeiLgCMtlxU5W1N5gEoDrXh1RCJ4M6l7i','2024-05-18', '2025-09-10', 'USER'),
('Juan', 'Colmenero', 'juanc@outlook.com', '$2a$10$kaYo1Ud37KFpZTGOSYYwDu5ehHYhoNp/LoWHnBh4jZMf3olZCcu2e','2024-05-18', NULL, 'USER'),
('Pablo', 'López Ruiz', 'pablolr@yahoo.com', '$2a$10$z5hzeNCQDgfb.DGDW6DGD.eeyxMr4TnXhkJKZDfn9nfaorVn3Stou','2025-08-11', '2025-10-16', 'USER'),
('Samuel', 'Sevillano Morales', 'samuelsm@google.com', '$2a$10$.9nEFuS.2KBP7HABZmMVZ.ZthK90jpjkm5G6PnS.FqDvbvSIH0642','2023-02-22', '2025-10-02', 'USER'),
('Luis', 'Rueda Rincón', 'luisrr@google.com', '$2a$10$CmLAnyeZPpCrq26ZhDwTVumiToBi1PR4MoFFretRQtYoKq.Myv6a2','2023-02-24', '2025-10-15', 'USER');

INSERT INTO policies (policy_type, premium, user_id) VALUES
('Decesos', 38.40, (select user_id from users where first_name = 'Rodrigo' and last_name = 'García Carreño')),
('Coche', 134, (select user_id from users where first_name = 'Rodrigo' and last_name = 'García Carreño')),
('Hogar', 200.60, (select user_id from users where first_name = 'Rodrigo' and last_name = 'García Carreño')),
('Responsabilidad Civil',100, (select user_id from users where first_name = 'Rodrigo' and last_name = 'García Carreño')),
('Decesos',20.40, (select user_id from users where first_name = 'Raúl' and last_name = 'Tébar Molina')),
('Salud',120, (select user_id from users where first_name = 'Raúl' and last_name = 'Tébar Molina')),
('Coche',120.40, (select user_id from users where first_name = 'Raúl' and last_name = 'Tébar Molina')),
('Hogar',350, (select user_id from users where first_name = 'Ana' and last_name = 'López Díaz')),
('Salud',120, (select user_id from users where first_name = 'Ana' and last_name = 'López Díaz')),
('Vida',250, (select user_id from users where first_name = 'Lucía' and last_name = 'Gómez Lobo')),
('Vida',250, (select user_id from users where first_name = 'Pablo' and last_name = 'López Ruiz')),
('Coche',210.70, (select user_id from users where first_name = 'Pablo' and last_name = 'López Ruiz')),
('Decesos',20, (select user_id from users where first_name = 'Pablo' and last_name = 'López Ruiz')),
('Viajes', 100, (select user_id from users where first_name = 'Pablo' and last_name = 'López Ruiz')),
('Responsabilidad Civil', 92.50, (select user_id from users where first_name = 'Luis' and last_name = 'Rueda Rincón')),
('Coche', 125,(select user_id from users where first_name = 'Luis' and last_name = 'Rueda Rincón')),
('Hogar', 200, (select user_id from users where first_name = 'Luis' and last_name = 'Rueda Rincón'));
