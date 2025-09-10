
# Documento de Análisis y Diseño Técnico: Agencia Médica

**Versión:** 1.1
**Fecha:** 2024-05-23
**Autor:** Gemini AI

---

## 1. Resumen Ejecutivo

Este documento detalla la arquitectura y el diseño técnico para el sistema "Agencia Médica", una plataforma web integral diseñada para optimizar la gestión de clínicas y consultorios. El sistema facilitará la administración de pacientes, médicos, citas y registros médicos, mejorando la eficiencia operativa y la experiencia de todos los usuarios. La solución se basa en una arquitectura de monolito modular, utilizando tecnologías modernas como **Java 17 con Spring Boot** para el backend, y **MySQL** como base de datos. Una característica clave del sistema es la integración de **Google Generative AI (Gemini)** a través del framework Spring AI para potenciar futuras funcionalidades inteligentes. Este documento sirve como guía para el equipo de desarrollo, estableciendo una base sólida para la construcción del producto.

## 2. Objetivos del Proyecto

### 2.1. Objetivo General

Desarrollar una plataforma web centralizada y segura que automatice la gestión de citas médicas, historiales clínicos y comunicación entre pacientes y personal de la clínica, con el fin de mejorar la eficiencia administrativa y la calidad de la atención.

### 2.2. Objetivos Específicos

- **OE-1:** Reducir el tiempo de gestión de citas en un 40% mediante un sistema de agendamiento, reprogramación y cancelación en línea.
- **OE-2:** Centralizar el 100% de los registros de pacientes e historiales médicos en un formato digital seguro y de fácil acceso para el personal autorizado.
- **OE-3:** Mejorar la satisfacción del paciente ofreciendo un portal de autogestión para sus citas e información médica, disponible 24/7.
- **OE-4:** Proveer a la administración herramientas para generar reportes estadísticos sobre citas, ocupación de médicos y rendimiento de la clínica.
- **OE-5:** Integrar capacidades de IA generativa (Gemini) para asistir a los médicos en la creación de resúmenes de historiales clínicos.
- **OE-6:** Garantizar el cumplimiento de normativas de privacidad de datos mediante un diseño de seguridad robusto.

## 3. Justificación

### 3.1. Problema Actual

Actualmente, muchas clínicas gestionan sus operaciones con métodos manuales o sistemas de software obsoletos. Esto provoca ineficiencias como doble agendamiento de citas, pérdida de expedientes, dificultades para acceder al historial del paciente y una comunicación deficiente. Los pacientes experimentan frustración por los largos tiempos de espera telefónica para agendar una cita y la falta de acceso a su propia información de salud.

### 3.2. Beneficios Esperados

- **Para la Organización:** Optimización de recursos, reducción de errores manuales, mejora en la toma de decisiones a través de reportes y una imagen de modernidad y eficiencia.
- **Para los Médicos:** Acceso rápido a la agenda y al historial clínico. **Uso de IA como asistente para resumir información y agilizar la documentación.**
- **Para los Pacientes:** Autonomía para gestionar sus citas, acceso a su historial y recordatorios automáticos, mejorando su experiencia.

## 4. Alcance del Proyecto

### 4.1. In-Scope (Dentro del Alcance)

- **Gestión de Usuarios:** Registro y autenticación para roles (Admin, Médico, Paciente).
- **Portal de Pacientes:** Funcionalidades básicas para la gestión de citas e historial.
- **Portal de Médicos:** Acceso a agenda y registro de notas en el historial clínico.
- **Módulo de Administración:** Gestión de usuarios, especialidades y horarios.
- **Servicio de IA Generativa:** Un servicio backend (`GeminiServicio`) que se conecta a la API de Vertex AI (Gemini) para procesar texto.
- **Notificaciones:** Envío de recordatorios por correo electrónico.

### 4.2. Out-of-Scope (Fuera del Alcance - para futuras fases)

- **Frontend Completo:** No se desarrollará una interfaz de usuario web completa en esta fase. La interacción se centrará en la API.
- **Facturación y Pagos en línea.**
- **Telemedicina.**
- **Aplicación móvil nativa.**

## 5. Entorno de Trabajo

| Componente | Tecnología | Justificación |
| :--- | :--- | :--- |
| **Backend** | **Java 17 + Spring Boot 3.2.1** | Framework robusto, escalable y con un amplio ecosistema. Ideal para aplicaciones empresariales seguras. |
| **Base de Datos**| **MySQL** | Motor de base de datos relacional de código abierto, ampliamente adoptado y soportado por la comunidad y herramientas de nube. |
| **IA Generativa**| **Spring AI (Vertex AI - Gemini)** | Provee una abstracción para interactuar con modelos de IA de Google, facilitando la integración de funcionalidades inteligentes. |
| **Autenticación**| **Spring Security + JWT** | Estándar de la industria para APIs RESTful. Spring Security ofrece una base sólida y personalizable para la protección de endpoints. |
| **Dependencias** | **Maven** | Herramienta estándar para la gestión de dependencias y construcción de proyectos Java. |
| **CI/CD** | GitHub Actions | Integrado con el repositorio de código, permite automatizar pruebas y despliegues. |
| **Despliegue** | Docker | Contenerización para consistencia entre entornos de desarrollo, pruebas y producción. |

## 6. Perfiles y Control de Acceso Basado en Roles (RBAC)

El control de acceso se gestiona mediante Spring Security, basado en los roles definidos en la entidad `Rol`.

| Permiso | Administrador | Médico | Paciente |
| :--- | :---: | :---: | :---: |
| Gestionar usuarios (CRUD) | ✅ | ❌ | ❌ |
| Gestionar especialidades | ✅ | ❌ | ❌ |
| Agendar cita para otros | ✅ | ❌ | ❌ |
| Agendar cita para sí mismo | ❌ | ❌ | ✅ |
| Ver su propia agenda | ❌ | ✅ | ❌ |
| Registrar nota/diagnóstico | ❌ | ✅ | ❌ |
| **Usar asistente de IA** | ❌ | ✅ | ❌ |
| Ver historial clínico | ✅ (Auditoría) | ✅ (Sus pacientes) | ✅ (Propio) |

## 7. Requisitos Funcionales

- **RF-001 (Alta):** El sistema debe permitir el registro de nuevos pacientes, médicos y administradores.
- **RF-002 (Alta):** El sistema debe permitir a los pacientes agendar una cita con un médico disponible.
- **RF-003 (Alta):** El sistema debe permitir a los médicos visualizar su agenda de citas.
- **RF-004 (Alta):** El sistema debe permitir a un médico registrar un diagnóstico y notas en una cita.
- **RF-005 (Media):** El sistema debe permitir a los médicos utilizar el servicio de IA para generar un resumen de la historia clínica de un paciente.

## 8. Requisitos No Funcionales

- **RNF-001 (Seguridad):** Todas las contraseñas deben ser almacenadas usando un algoritmo de hashing fuerte (proporcionado por Spring Security, e.g., bcrypt).
- **RNF-002 (Seguridad):** Toda la comunicación debe ser cifrada usando TLS 1.2 o superior.
- **RNF-003 (Seguridad):** La clave de la API de Gemini debe ser gestionada de forma segura a través de variables de entorno y no hardcodeada.
- **RNF-004 (Performance):** El tiempo de respuesta de la API para consultas comunes no debe superar los 500ms.
- **RNF-005 (Disponibilidad):** El sistema debe tener un Service Level Objective (SLO) de 99.5% de tiempo de actividad.

## 9. Casos de Uso

A continuación, se describen los flujos para los casos de uso más importantes. El diagrama completo se encuentra en el archivo `plantuml/casos_uso.puml`.

## 10. Diagrama de Clases

El diagrama de clases muestra las entidades principales del sistema y sus relaciones. El diagrama completo se encuentra en el archivo `plantuml/diagrama_clases.puml`.

## 11. Diseño de la Base de Datos

Se utilizará **MySQL**. El script `sql/schema_init.sql` contiene la definición inicial de las tablas, la cual es compatible con la sintaxis de MySQL.

## 12. Diseño de API (RESTful)

El diseño de la API se mantiene como se especificó, gestionado a través de controladores de Spring Boot. Se añade un nuevo endpoint para la funcionalidad de IA.

### Asistente de IA (Resumen de Historial)
**Endpoint:** `POST /api/ai/summarize-history`
**Request:**
```json
{
    "patientId": "patient-uuid-789",
    "fullHistory": "2023-01-15: Diagnóstico de gripe... 2023-08-20: Chequeo de rutina... 2024-03-10: Lesión en el tobillo..."
}
```
**Response (Success):**
```json
{
    "summary": "El paciente tiene un historial de gripe, un chequeo de rutina y una lesión reciente en el tobillo."
}
```

## 13. Seguridad y Privacidad

- **TLS:** Se forzará HTTPS en todas las comunicaciones.
- **Hashing:** Bcrypt, gestionado por Spring Security.
- **Auditoría:** Se pueden añadir logs de acceso y modificaciones a datos sensibles utilizando AOP de Spring.
- **Backups:** Se deben configurar políticas de backup directamente en el proveedor de la base de datos MySQL.

## 14. Próximos Pasos

1.  **Configurar CI/CD:** Asegurar que el pipeline en GitHub Actions ejecuta las pruebas de Spring Boot (`mvn test`) en cada push.
2.  **Poblar la Base de Datos:** Utilizar la clase `DataLoader` para insertar datos de prueba al iniciar la aplicación.
3.  **Implementar Autenticación:** Continuar el desarrollo de los endpoints de autenticación y la validación de JWT con Spring Security.
4.  **Desarrollar Frontend:** Iniciar el desarrollo de una aplicación cliente (React, Vue, etc.) que consuma la API del backend.

