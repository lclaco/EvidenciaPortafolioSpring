# EvidenciaPortafolioSpring
## CFT Spring

### Evidencia Portafolio 07-05-2022
- Archivo TXT con enlace a repositorio GITHUB de los avances realizados del proyecto CFT
### Evidencia Portafolio 14-05-2022
- Archivo TXT con enlace a repositorio GITHUB de los avances realizados del proyecto CFT
### Evidencia Portafolio20-05-2022
- Archivo TXT con enlace a repositorio GITHUB de los avances realizados en CMS
### Evidencia Portafolio 27-05-2022
- Proyecto Spring Security (cms)
- Proyecto en Heroku (solo el enlace) https://lclaco-spring.herokuapp.com/
- Proyecto API REST (productos)

## Módulos incluidos

| Carpeta | Contenido | JDK declarado |
|---|---|---|
| cft-spring | CRUD académico (MariaDB) | 11 |
| cft-spring-sql | Alumnos y JDBC (PostgreSQL) | 11 |
| cms-security | Spring Security y usuarios (MariaDB) | 11 |
| tesoreria-jpa | Facturas/proveedores y JPA (MariaDB) | 11 |
| consumo-rest | Consumo de API de demostración | 17 |
| holamundospring | MVC y Thymeleaf | 11 |
| prueba-heroku | Ejemplo de despliegue antiguo | 18 |
| prueba-lombok | Ejercicio de Lombok/JPA | 11 |

Cada módulo es independiente, con su propio `pom.xml`. Desde el módulo correspondiente, ejecutar `./mvnw test` y `./mvnw spring-boot:run` (Windows: `mvnw.cmd`). Para los módulos que usan base de datos, definir `DB_URL`, `DB_USER`, `DB_PASSWORD` como variables de entorno y preparar el esquema en una base local nueva. Los módulos JPA usan `validate` por defecto, no deberían alterar bases existentes al arrancar; `DB_DDL_AUTO=update` solamente para prácticas desechables.

En CMS se elimina la inicialización pública de administrador. Para inicializar una base vacía por primera vez, definir `APP_ADMIN_EMAIL` y `APP_ADMIN_PASSWORD` (mínimo 12 caracteres); después retirar estas variables. No usar credenciales de ejemplo ni las que existían previamente en el código. Se mantienen ejercicios históricos y se recomienda actualizar Spring/dependencias en una migración probada y por módulo. Los enlaces de despliegue históricos no están verificados.
