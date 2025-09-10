# Proyecto de Agencia Médica con Spring Boot y Gemini AI

Este proyecto es una aplicación de agencia médica desarrollada con Spring Boot, diseñada para gestionar usuarios, roles y citas. La aplicación se integra con la IA de Google Gemini para proporcionar funcionalidades avanzadas y está preparada para un despliegue seguro y escalable.

## ✨ Características

- **Gestión de Usuarios y Roles**: Sistema completo para crear, leer, actualizar y eliminar (CRUD) usuarios y roles.
- **Seguridad**: Implementación de Spring Security para la autenticación y autorización, con contraseñas cifradas usando BCrypt.
- **Base de Datos Flexible**: Configurado para trabajar con MySQL, pero fácilmente adaptable a otras bases de datos como PostgreSQL.
- **Integración con IA de Gemini**: Preparado para interactuar con los modelos de IA generativa de Google para funcionalidades futuras.
- **Configuración Segura**: Las credenciales y claves de API se gestionan de forma segura a través de un archivo `.env`, manteniendo los datos sensibles fuera del código fuente.

## 🚀 Tecnologías Utilizadas

- **Backend**: Java 17, Spring Boot 3.2.1
- **Base de Datos**: MySQL (conector `mysql-connector-java`)
- **Seguridad**: Spring Security
- **ORM**: Spring Data JPA (Hibernate)
- **IA**: Google Gemini (a través de `vertex-ai-spring-boot-starter`)
- **Gestión de Dependencias**: Maven
- **Variables de Entorno**: `spring-boot-dotenv`

## ⚙️ Configuración del Entorno

Sigue estos pasos para configurar y ejecutar el proyecto en tu entorno local.

### 1. Prerrequisitos

- **Java 17** o superior.
- **Maven** instalado y configurado.
- Una **base de datos MySQL** accesible.

### 2. Clona el Repositorio

```bash
git clone <url-del-repositorio>
cd <nombre-del-directorio>
```

### 3. Configura las Variables de Entorno

Este proyecto utiliza un archivo `.env` para gestionar las credenciales de la base de datos y las claves de API. **Este archivo no se debe subir al repositorio de Git.**

1.  **Crea un archivo llamado `.env`** en la raíz del proyecto.
2.  **Copia y pega el siguiente contenido** en el archivo, reemplazando los valores con tus propias credenciales.

    ```
    # ======================================
    # =   CREDENCIALES DE BASE DE DATOS    =
    # ======================================
    # Reemplaza con los datos de tu base de datos MySQL
    DB_HOST=tu-host-de-mysql
    DB_PORT=3306
    DB_NAME=tu-nombre-de-base-de-datos
    DB_USER=tu-usuario
    DB_PASSWORD=tu-contraseña

    # ======================================
    # =     CREDENCIALES DE GEMINI AI      =
    # ======================================
    # Reemplaza con tu configuración de Google Cloud AI
    GEMINI_PROJECT_ID=tu-proyecto-gcp
    GEMINI_LOCATION=us-central1
    GEMINI_MODEL_NAME=gemini-1.5-pro
    GEMINI_API_KEY=tu-api-key
    ```

### 4. Construye el Proyecto

Usa Maven para descargar las dependencias y compilar el proyecto. Esto es especialmente importante después de modificar el archivo `pom.xml`.

```bash
mvn clean install
```

## ▶️ Cómo Ejecutar la Aplicación

Una vez que el proyecto esté configurado y construido, puedes ejecutar la aplicación con el siguiente comando:

```bash
mvn spring-boot:run
```

La aplicación se iniciará y se conectará automáticamente a la base de datos configurada. Podrás acceder a la API en `http://localhost:8080`.

## 📂 Estructura del Proyecto

El proyecto sigue una estructura estándar de Spring Boot:

```
src
├── main
│   ├── java
│   │   └── com
│   │       └── example
│   │           └── demo
│   │               ├── config       # Clases de configuración (Ej. SecurityConfig)
│   │               ├── controlador  # Controladores REST
│   │               ├── modelo       # Entidades JPA
│   │               ├── repositorio  # Repositorios de Spring Data JPA
│   │               └── servicio     # Lógica de negocio
│   └── resources
│       ├── application.properties # Configuración de la aplicación
│       └── static                 # Archivos estáticos (CSS, JS, imágenes)
└── test                         # Pruebas unitarias y de integración
.env                             # (¡Ignorado por Git!) Credenciales y secretos
.gitignore                       # Archivos y directorios ignorados por Git
pom.xml                          # Dependencias y configuración de Maven
README.md                        # Este archivo
```

¡Listo para empezar a construir! Si tienes alguna pregunta, no dudes en consultarme.
