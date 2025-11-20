# Proyecto CRUD Seguros  
### Gestión completa de Usuarios y Pólizas (Spring Boot + Angular)

Este proyecto es una aplicación **full-stack** que permite gestionar **usuarios** y **pólizas de seguros** mediante un panel administrativo moderno.

Incluye:

- **Backend:** Spring Boot (API REST)
- **Frontend:** Angular 20 + Angular Material
- **Base de Datos:** MySQL  
- **Relación:** 1 Usuario → N Pólizas

---

## Estructura del repositorio

```
PROYECTO_CRUD_SEGUROS/
│
├── backend/        # API Spring Boot
├── frontend/       # Aplicación Angular
└── database/       # Scripts SQL
```

--

## Tecnologías empleadas

### **Frontend**
- Angular 20
- Angular Material
- Angular Standalone (con NX)
- TypeScript
- Signals API
- Reactive Forms

### **Backend**
- Spring Boot 3
- Spring Web
- Spring Data JPA
- Hibernate
- MariaDB Driver
- OpenAPI

### **Base de Datos**
- MySQL 8

---

## Instalación y ejecución

### 1. Clonar el repositorio

```bash
git clone https://github.com/RodrigoGC96/PROYECTO_CRUD_SEGUROS.git
cd PROYECTO_CRUD_SEGUROS
```

---

## 2. Configurar la Base de Datos (MySQL)

Ejecuta el archivo SQL o copia este contenido:

```sql
DROP DATABASE IF EXISTS springboot_practica;
CREATE DATABASE springboot_practica;
USE springboot_practica;

CREATE TABLE users (
  user_id INT AUTO_INCREMENT PRIMARY KEY,
  first_name VARCHAR(60) NOT NULL,
  last_name VARCHAR(100) NOT NULL,
  email VARCHAR(120) NOT NULL UNIQUE,
  user_password VARCHAR(255) NOT NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  last_access DATETIME DEFAULT NULL
);

CREATE TABLE policies (
  policy_number INT AUTO_INCREMENT PRIMARY KEY,
  policy_type VARCHAR(40) NOT NULL,
  premium DECIMAL(6,2) NOT NULL CHECK (premium >= 0),
  user_id INT NOT NULL,
  FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);
```

---

## 3. Backend (Spring Boot)

Ir a la carpeta backend:

```bash
cd backend
mvn spring-boot:run
```

Servidor disponible en:

```
http://localhost:8080/api/
```

---

## 4. Frontend (Angular)

Ir a la carpeta frontend:

```bash
cd frontend
npm install
ng serve -o
```

Se abrirá en:

```
http://localhost:4200
```

---

## Endpoints principales

### **Usuarios**
```
GET    /api/users
GET    /api/users/{id}
POST   /api/users
PUT    /api/users/{id}
DELETE /api/users/{id}
```

### **Pólizas**
```
GET    /api/policies
GET    /api/policies/{policyNumber}
POST   /api/policies
PUT    /api/policies/{policyNumber}
DELETE /api/policies/{policyNumber}
```

---

## Características principales

- CRUD completo de Usuarios y Pólizas
- Diseño moderno con Angular Material
- Validaciones con Reactive Forms
- Uso de Signals para reactividad
- Eliminación en cascada de pólizas al borrar usuario
- Arquitectura modular y escalable

---

## Autor

**Rodrigo García Carreño**  
Proyecto desarrollado durante la **FCT 2025/2026**.

---

---

## `.gitignore` recomendado

```
### BACKEND ###
backend/target/
backend/.settings/
backend/.project
backend/.classpath
backend/*.log

### FRONTEND ###
frontend/node_modules/
frontend/dist/
frontend/.angular/cache/
frontend/.vscode/
frontend/.idea/

# Logs
*.log
npm-debug.log*
yarn-debug.log*
yarn-error.log*

# OS files
.DS_Store
Thumbs.db

# IDE
/.idea/
/.vscode/
*.iml

# Env
.env
```

## 📸 Capturas de pantalla

A continuación se muestran algunas vistas del proyecto para ilustrar su funcionamiento completo:

### Home (Página principal)
![Home](./docs/images/home.png)

### Lista de usuarios
![Lista de usuarios](./docs/images/userList.png)

### Formulario de usuarios
![Formulario de usuarios](./docs/images/userForm.png)

### Lista de pólizas
![Lista de pólizas](./docs/images/policyList.png)

### Formulario de pólizas
![Formulario de pólizas](./docs/images/policyForm.png)