
# Pastelería Mil Sabores - Backend

Proyecto académico FullStack II - DSY1104
Evaluación Parcial 3 - Grupo 3
Duoc UC

## Descripción

Backend desarrollado con Spring Boot para gestionar
productos, categorías, usuarios y órdenes de compra
de la Pastelería Mil Sabores.

## Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT
- MySQL 8
- Maven
- Swagger
- JUnit
- Mockito

## Requisitos de instalación

- Java JDK 21
- MySQL Server 8
- Visual Studio Code
- PowerShell

## Configuración de la base de datos

1. Iniciar MySQL Server.
2. Importar el archivo mil_sabores.sql mediante
   MySQL Workbench o la consola de MySQL.
3. Verificar que exista la base de datos mil_sabores.
4. Utilizar el usuario root de MySQL.

## Ejecutar el backend

Abrir una terminal PowerShell en la carpeta del
proyecto y ejecutar:

powershell -ExecutionPolicy Bypass -File .\iniciar.ps1

Ingresar la contraseña local de MySQL cuando
el sistema la solicite.

El servidor estará disponible en:

http://localhost:8080

## Documentación de la API

Swagger:

http://localhost:8080/swagger-ui/index.html

Ruta base de la API:

http://localhost:8080/api/v1

## Usuarios de demostración

| Rol | Correo | Contraseña |
|---|---|---|
| Administrador | admin@milsabores.cl | Admin12345 |
| Vendedor | vendedor@milsabores.cl | Vendedor12345 |
| Cliente | cliente@milsabores.cl | Cliente12345 |

Estas cuentas son exclusivamente de demostración.

## Funcionalidades

- Registro e inicio de sesión.
- Autenticación mediante JWT.
- Autorización según roles.
- Gestión de productos.
- Gestión de categorías.
- Gestión de usuarios.
- Registro de compras.
- Control de stock.
- Aplicación de cupones.
- Gestión de estados de órdenes.

## Pruebas automatizadas

Ejecutar en una terminal con las variables
DB_PASSWORD y JWT_SECRET configuradas:

.\mvnw.cmd test

Resultado obtenido:

- Pruebas ejecutadas: 9
- Fallos: 0
- Errores: 0
- Pruebas omitidas: 0

## Consideraciones

Proyecto desarrollado con fines académicos.
Los pagos son simulados y no realizan cobros reales.
Los datos de despacho no se almacenan en el backend.
