# Plazoleta – Backend de Microservicios

## Descripción

Plazoleta es un proyecto backend desarrollado con Java y Spring Boot, utilizando una arquitectura de microservicios y una estructura basada en arquitectura hexagonal.

El sistema permite gestionar usuarios, restaurantes, platos, pedidos y notificaciones.

## Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT para autenticación y autorización
- PostgreSQL
- Supabase como servicio de base de datos
- Maven
- BCrypt para el cifrado de contraseñas

## Arquitectura del proyecto

El proyecto está dividido en cuatro microservicios independientes:

| Microservicio | Puerto | Responsabilidad |
|---|---:|---|
| user-service | 8081 | Gestión de usuarios, autenticación y roles |
| restaurant-service | 8082 | Gestión de restaurantes y platos |
| order-service | 8083 | Gestión de pedidos y estados |
| notification-service | 8084 | Creación y consulta de notificaciones |

## Funcionalidades implementadas

### 1. User-service

- Inicio de sesión mediante correo electrónico y contraseña.
- Generación de tokens JWT.
- Registro de propietarios.
- Registro de empleados.
- Registro de clientes.
- Manejo de roles: ADMIN, OWNER, EMPLOYEE y CUSTOMER.
- Almacenamiento de contraseñas mediante BCrypt.

### 2. Restaurant-service

- Creación de restaurantes.
- Asociación de restaurantes con propietarios.
- Creación de platos.
- Consulta de platos por identificador.
- Validación de datos de los platos.
- Validación del propietario al crear platos.
- Manejo del estado activo de los platos.

### 3. Order-service

- Creación de pedidos por parte de clientes.
- Validación de platos mediante comunicación con restaurant-service.
- Validación de disponibilidad de los platos.
- Cálculo automático del total del pedido.
- Almacenamiento de pedidos y sus respectivos productos.
- Gestión de estados:
  - PENDING
  - PREPARING
  - READY
  - DELIVERED
  - CANCELED
- Validación de transiciones permitidas según el rol del usuario.

### 4. Notification-service

- Creación de notificaciones.
- Asociación de notificaciones con usuarios.
- Consulta de notificaciones por identificador de usuario.
- Registro de fecha de creación.
- Campo para identificar si una notificación ha sido leída.

## Seguridad

El proyecto utiliza autenticación basada en JWT.

Los servicios protegidos validan los tokens recibidos mediante el encabezado:

`Authorization: Bearer TOKEN`

Se implementa control de acceso según los roles de usuario y cifrado de contraseñas con BCrypt.

## Base de datos

Se utiliza PostgreSQL alojado en Supabase.

La conexión se configura mediante variables de entorno:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `JWT_SECRET`

Las entidades se gestionan mediante Spring Data JPA y Hibernate.

## Ejecución del proyecto

Cada microservicio se ejecuta de manera independiente.

Desde la terminal, ingresar a la carpeta del microservicio y ejecutar:

```bash
mvnw.cmd clean compile
```

Para iniciar cada servicio:

```bash
mvnw.cmd spring-boot:run
```

Puertos configurados:

- User-service: `8081`
- Restaurant-service: `8082`
- Order-service: `8083`
- Notification-service: `8084`

## Endpoints principales

### User-service

| Método | Endpoint |
|---|---|
| POST | `/api/v1/auth/login` |
| POST | `/api/v1/owners` |
| POST | `/api/v1/employees` |
| POST | `/api/v1/customers` |

### Restaurant-service

| Método | Endpoint |
|---|---|
| POST | `/api/v1/restaurants` |
| POST | `/api/v1/dishes` |
| GET | `/api/v1/dishes/{id}` |

### Order-service

| Método | Endpoint |
|---|---|
| POST | `/api/v1/orders` |
| PATCH | `/api/v1/orders/{id}/status` |

### Notification-service

| Método | Endpoint |
|---|---|
| POST | `/api/v1/notifications` |
| GET | `/api/v1/notifications/user/{userId}` |

## Pruebas

Se realizaron pruebas de los endpoints mediante Thunder Client, extensión de Visual Studio Code.

Se verificaron respuestas exitosas, validaciones de datos, autenticación JWT y restricciones de acceso según los roles.

## Estado del proyecto

Los cuatro microservicios cuentan con sus funcionalidades principales implementadas y sus endpoints principales probados.

La creación y consulta de notificaciones funciona de manera independiente. La integración automática entre los cambios de estado de los pedidos y la generación de notificaciones no está implementada.
