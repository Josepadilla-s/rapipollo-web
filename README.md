# RAPIPOLLO - Módulo Web (Galpones)

**Evidencia:** GA7-220501096-AA3-EV01 — Codificación de módulos del software stand-alone, web y móvil.
**Aprendiz:** Jose David Padilla Sierra
**Programa:** Análisis y Desarrollo de Software (ADS) — SENA

## 1. Descripción

Este proyecto corresponde a la versión **web** del sistema RAPIPOLLO (gestión de granjas
avícolas), construida sobre el framework **Spring Boot**, y continúa el trabajo realizado en
la evidencia anterior (GA7-220501096-AA2-EV01), donde se desarrolló el módulo *stand-alone*
en Java con JDBC y Swing.

El módulo web implementa el **CRUD completo de galpones**: listar, registrar, editar,
eliminar y buscar por nombre.

## 2. Tecnologías y framework aplicado

- **Java 17**
- **Spring Boot 3.2.5**
  - Spring MVC (controladores web)
  - Spring Data JPA (persistencia, sobre Hibernate)
  - Thymeleaf (vistas HTML del lado del servidor)
  - Spring Validation (validación de formularios)
- **MySQL** como motor de base de datos
- **Maven** como gestor de dependencias y build
- **JUnit 5 + Mockito** para pruebas unitarias

## 3. Arquitectura del proyecto

El código sigue una arquitectura en capas, coherente con el diagrama de clases y el
diseño definido en las evidencias previas del ciclo de software:

```
com.rapipollo.web
├── model         -> Entidades JPA (Galpon)
├── repository    -> Interfaces de acceso a datos (GalponRepository)
├── service       -> Lógica de negocio (GalponService / GalponServiceImpl)
└── controller    -> Controladores Spring MVC (GalponController, HomeController)
```

Las vistas se ubican en `src/main/resources/templates/galpones/` y los estilos en
`src/main/resources/static/css/`.

## 4. Estándares de codificación aplicados

- Nomenclatura **camelCase** para variables y métodos, **PascalCase** para clases,
  siguiendo la convención estándar de Java.
- Separación de responsabilidades por capas (modelo, repositorio, servicio, controlador),
  evitando lógica de negocio dentro de los controladores.
- Uso de **inyección de dependencias por constructor** en lugar de inyección por campo.
- **Javadoc** en todas las clases y métodos públicos, explicando su propósito.
- Validación de datos de entrada mediante anotaciones de Bean Validation
  (`@NotBlank`, `@NotNull`, `@Positive`, `@Size`).
- Nombres de paquetes en minúsculas, siguiendo la convención `com.rapipollo.web.*`.
- Uso de `Optional<T>` para representar la posible ausencia de un resultado en
  las búsquedas por id.

## 5. Cómo ejecutar el proyecto

1. Crear la base de datos ejecutando el script `database/rapipollo_db.sql`, o dejar que
   Hibernate la actualice automáticamente al iniciar la aplicación
   (`spring.jpa.hibernate.ddl-auto=update`).
2. Ajustar usuario y contraseña de MySQL en `src/main/resources/application.properties`.
3. Ejecutar:
   ```
   mvn spring-boot:run
   ```
4. Abrir en el navegador: `http://localhost:8080`

## 6. Pruebas

Ejecutar las pruebas unitarias con:
```
mvn test
```

## 7. Control de versiones

El proyecto fue inicializado como repositorio Git local. El enlace del repositorio remoto
se encuentra en el archivo `REPOSITORIO.txt`.
