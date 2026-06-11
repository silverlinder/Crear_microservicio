# rest_multiModule

API REST multi-módulo para la gestión de clientes, desarrollada en Java con Maven, Open Liberty, MicroProfile, JAX-RS, CDI y JPA. El proyecto aplica una separación por capas inspirada en arquitectura hexagonal y DDD para aislar la lógica de negocio de los detalles de infraestructura.

## Índice

- [Descripción](#descripción)
- [Tecnologías](#tecnologías)
- [Instalación y uso](#instalación-y-uso)
- [Capturas de pantalla y evidencias](#capturas-de-pantalla-y-evidencias)
- [Funcionalidades principales](#funcionalidades-principales)
- [Arquitectura del proyecto](#arquitectura-del-proyecto)
- [Aprendizajes clave](#aprendizajes-clave)
- [Mejoras futuras](#mejoras-futuras)
- [Autor](#autor)

## Descripción

Este proyecto forma parte de mi periodo de prácticas y consiste en una API REST para gestionar clientes mediante operaciones CRUD. La aplicación permite crear, consultar, listar, actualizar y eliminar clientes, aplicando validaciones de dominio como nombre obligatorio, formato correcto de email, normalización del email a minúsculas y control de duplicados.

Durante el desarrollo he trabajado especialmente la organización de una aplicación empresarial Java en varios módulos Maven, separando responsabilidades entre dominio, casos de uso, adaptadores REST, persistencia y arranque de la aplicación. El objetivo principal ha sido entender cómo construir una API mantenible, con reglas de negocio claras y una infraestructura desacoplada.

## Tecnologías

- Java 17
- Maven multi-módulo
- Open Liberty
- Eclipse MicroProfile 4.1
- JAX-RS para servicios REST
- CDI para inyección de dependencias
- JPA para persistencia
- MySQL como base de datos
- Bean Validation para validación de DTOs
- MicroProfile OpenAPI para documentación de endpoints
- MicroProfile Health para comprobaciones de estado

## Instalación y uso

### Requisitos previos

- JDK 17 instalado
- Maven instalado y configurado
- MySQL en ejecución
- Driver JDBC de MySQL disponible para Open Liberty

### Configuración de base de datos

La aplicación usa un `DataSource` definido en `boot/src/main/liberty/config/server.xml` con el JNDI `jdbc/myDS`. Configura las siguientes variables de entorno antes de arrancar el servidor:

```powershell
$env:DB_HOST="localhost"
$env:DB_PORT="3306"
$env:DB_NAME="customers_db"
$env:DB_USER="root"
$env:DB_PASS="password"
```

El driver JDBC debe estar disponible en:

```text
boot/src/main/liberty/config/jdbc/
```

### Compilación

Desde la raíz del proyecto:

```bash
mvn clean install
```

### Ejecución con Open Liberty

Desde el módulo `boot`:

```bash
cd boot
mvn liberty:run
```

La API queda expuesta por defecto en:

```text
http://localhost:9080/api
```

### Endpoints principales

| Método | Endpoint | Descripción |
| --- | --- | --- |
| `POST` | `/api/customers` | Crear un cliente |
| `GET` | `/api/customers` | Listar todos los clientes |
| `GET` | `/api/customers/{id}` | Obtener un cliente por ID |
| `PUT` | `/api/customers/{id}` | Actualizar un cliente |
| `DELETE` | `/api/customers/{id}` | Eliminar un cliente |

Ejemplo de creación de cliente:

```bash
curl -X POST http://localhost:9080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"name":"Sergio","email":"sergio@example.com"}'
```

## Capturas de pantalla y evidencias

Las capturas pueden guardarse en una carpeta `docs/evidencias/` para documentar el funcionamiento del proyecto:

```text
docs/evidencias/
|-- 01-build-maven.png
|-- 02-open-liberty-running.png
|-- 03-postman-create-customer.png
|-- 04-postman-list-customers.png
|-- 05-database-customers-table.png
`-- 06-health-check.png
```

Evidencias recomendadas:

- Compilación correcta con `mvn clean install`.
- Servidor Open Liberty arrancado en el puerto `9080`.
- Pruebas de endpoints REST desde Postman, Insomnia o `curl`.
- Registros insertados en la tabla `customers` de MySQL.
- Respuestas de error ante validaciones de dominio.
- Health checks de MicroProfile.

## Funcionalidades principales

- Alta de clientes con validación de nombre y email.
- Normalización del email a minúsculas desde el dominio.
- Comprobación de email único antes de guardar.
- Consulta de clientes por identificador.
- Listado completo de clientes ordenado por ID.
- Actualización de nombre y email.
- Eliminación de clientes.
- Respuestas REST con códigos HTTP adecuados.
- DTOs de entrada y salida para no exponer directamente la entidad de persistencia.
- Persistencia en base de datos mediante JPA.
- Health checks para comprobar el estado de la aplicación.

## Arquitectura del proyecto

El proyecto está dividido en cuatro módulos principales:

```text
rest_multiModule/
|-- domain/
|   `-- Reglas de negocio, modelo CustomerModel y Value Objects
|-- application/
|   `-- Puertos de entrada, puertos de salida y servicios de aplicación
|-- infrastructure/
|   `-- Adaptadores REST, DTOs, health checks y repositorio JPA
`-- boot/
    `-- Arranque de la aplicación, configuración de Liberty y recursos
```

### domain

Contiene el núcleo de negocio. En este módulo he definido la entidad `CustomerModel` y los Value Objects `CustomerId`, `CustomerName` y `CustomerEmail`. También se incluye la regla de negocio que evita registrar dos clientes con el mismo email.

### application

Define los casos de uso y los puertos de comunicación. `CustomerCaseUsePort` representa las operaciones disponibles para la aplicación y `CustomerRepositoryPort` abstrae la persistencia para que el dominio no dependa de JPA ni de una base de datos concreta.

### infrastructure

Implementa los adaptadores externos. Incluye el controlador REST `CustomerControllerRest`, los DTOs de entrada y salida, los health checks y el repositorio `CustomerRepositoryJPA`, que adapta las operaciones del puerto de salida a JPA.

### boot

Contiene la clase `RestApplication`, la configuración de Open Liberty, el `DataSource`, los recursos de persistencia y el empaquetado final en formato WAR.

## Aprendizajes clave

Durante mis prácticas he aprendido a:

- Estructurar un proyecto Java empresarial en varios módulos Maven.
- Separar responsabilidades entre dominio, aplicación, infraestructura y arranque.
- Aplicar conceptos de arquitectura hexagonal mediante puertos y adaptadores.
- Modelar reglas de negocio con entidades y Value Objects.
- Validar datos tanto en DTOs REST como en el propio dominio.
- Diseñar endpoints REST usando JAX-RS y respuestas HTTP adecuadas.
- Usar CDI para inyectar servicios y repositorios.
- Configurar Open Liberty para desplegar una aplicación Java.
- Conectar una aplicación Java con MySQL mediante JPA y un `DataSource`.
- Convertir entre modelos de dominio, entidades JPA y DTOs REST.
- Documentar y probar una API de forma profesional.

## Mejoras futuras

- Añadir pruebas unitarias para Value Objects, servicios de aplicación y repositorio.
- Añadir pruebas de integración para los endpoints REST.
- Implementar un `ExceptionMapper` global para centralizar el manejo de errores.
- Completar el endpoint `PATCH` para actualizaciones parciales.
- Revisar y alinear el nombre de la unidad de persistencia entre `persistence.xml` y el repositorio JPA.
- Añadir migraciones de base de datos con Flyway o Liquibase.
- Mejorar la documentación OpenAPI con ejemplos de request y response.
- Crear perfiles de configuración para desarrollo, pruebas y producción.
- Automatizar el despliegue o la validación con un pipeline de CI.

## Autor

**Sergio**  
Alumno en prácticas  
Proyecto desarrollado como parte del aprendizaje de Java empresarial, APIs REST, arquitectura hexagonal, DDD, Maven multi-módulo, Open Liberty y persistencia con JPA/MySQL.
