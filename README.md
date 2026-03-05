# Coworkings Empresariales - API REST

API REST para el control de acceso a coworkings empresariales. Permite gestionar sedes, registrar ingresos/salidas de personas, generar cupones de fidelidad y consultar indicadores.

## Tecnologias

- Java 25
- Spring Boot 4.0.3
- Spring Security + JWT
- Spring Data JPA + Hibernate
- PostgreSQL
- Lombok
- Swagger / OpenAPI
- Gradle

## Requisitos Previos

- Java 25+
- PostgreSQL
- Gradle

## Configuracion de Base de Datos

1. Crear la base de datos en PostgreSQL:
```sql
CREATE DATABASE "coworkingsEmpresariales";
```

2. Crear los schemas:
```sql
CREATE SCHEMA comun;
CREATE SCHEMA coworking;
```

3. Configurar credenciales en `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/coworkingsEmpresariales
spring.datasource.username=postgres
spring.datasource.password=1234
```

## Modelo Entidad-Relacion

```
Schema: comun
┌─────────────────────┐
│       users         │
├─────────────────────┤
│ PK user_id (BIGINT) │
│    user_email       │
│    user_password    │
│    user_name        │
│    user_role (ENUM) │
│    ADMIN | OPERADOR │
└────────┬────────────┘
         │
         │ N:M (user_branch)
         │
┌────────┴────────────┐       Schema: coworking
│    user_branch      │       ┌──────────────────────────┐
├─────────────────────┤       │        branch            │
│ FK user_id          │───────│ PK branch_id (BIGINT)    │
│ FK branch_id        │       │    branch_name           │
└─────────────────────┘       │    branch_address        │
                              │    branch_maxcapacity    │
                              │    branch_costhour       │
                              └──────┬───────────────────┘
                                     │
                    ┌────────────────┼────────────────┐
                    │ 1:N            │ 1:N            │ 1:N
                    ▼                ▼                ▼
┌──────────────────────────┐  ┌────────────┐  ┌──────────────────┐
│    historicalaccess      │  │   coupon    │  │     person       │
├──────────────────────────┤  ├────────────┤  ├──────────────────┤
│ PK historicalaccessid    │  │ PK coup_id │  │ PK pers_id       │
│ FK bran_id → branch      │  │ FK pers_id │  │    pers_name     │
│ FK pers_id → person      │  │ FK bran_id │  │    pers_document │
│ FK user_id → users       │  │ coup_state │  │    pers_email    │
│    hiac_entrytime        │  │ coup_gen.. │  └──────────────────┘
│    hiac_exittime         │  │ coup_exp.. │         ▲
│    hiac_stayedtime       │  │ coup_use.. │         │ 1:N
│    hiac_amountpaid       │  └────────────┘         │
└──────────────────────────┘                         │
         │                                           │
         └───────────────────────────────────────────┘
              N:1 (person)
```

### Relaciones
- **Users ↔ Branch**: N:M (tabla intermedia `user_branch`) — un operador puede trabajar en varias sedes
- **Branch → HistoricalAccess**: 1:N — una sede tiene muchos registros de acceso
- **Person → HistoricalAccess**: 1:N — una persona tiene muchos ingresos
- **Users → HistoricalAccess**: 1:N — un operador registra muchos ingresos
- **Person → Coupon**: 1:N — una persona puede tener varios cupones
- **Branch → Coupon**: 1:N — los cupones se generan por sede

## Ejecucion Local

### 1. App Principal (puerto 8080)
```bash
./gradlew bootRun
```

### 2. Microservicio de Notificaciones (puerto 8081)
```bash
cd notification-service
../gradlew bootRun
```

## Usuario Precargado

Al iniciar la aplicacion se crea automaticamente:
- **Email:** admin@mail.com
- **Password:** admin
- **Rol:** ADMIN

## Endpoints

### Auth (Publico)
| Metodo | Endpoint | Descripcion |
|--------|----------|-------------|
| POST | `/api/auth/login` | Login (retorna JWT) |

### Users (ADMIN)
| Metodo | Endpoint | Descripcion |
|--------|----------|-------------|
| POST | `/api/users/operador` | Crear operador |
| GET | `/api/users` | Listar usuarios |
| GET | `/api/users/{id}` | Obtener usuario |
| PUT | `/api/users/{userId}/branches/{branchId}` | Asignar sede a operador |

### Branches (ADMIN)
| Metodo | Endpoint | Descripcion |
|--------|----------|-------------|
| POST | `/api/branches` | Crear sede |
| GET | `/api/branches` | Listar sedes |
| GET | `/api/branches/{id}` | Obtener sede |
| PUT | `/api/branches/{id}` | Actualizar sede |
| DELETE | `/api/branches/{id}` | Eliminar sede |

### Access (OPERADOR)
| Metodo | Endpoint | Descripcion |
|--------|----------|-------------|
| POST | `/api/access/entry` | Registrar ingreso |
| POST | `/api/access/exit` | Registrar salida |
| GET | `/api/access/active/{branchId}` | Personas activas en sede |

### Coupons (ADMIN + OPERADOR)
| Metodo | Endpoint | Descripcion |
|--------|----------|-------------|
| GET | `/api/coupons/person/{document}` | Cupones por persona |
| PUT | `/api/coupons/{couponId}/redeem` | Redimir cupon |

### Indicators
| Metodo | Endpoint | Rol | Descripcion |
|--------|----------|-----|-------------|
| GET | `/api/indicators/top10-persons` | Ambos | Top 10 personas mas ingresos |
| GET | `/api/indicators/top10-persons/branch/{id}` | Ambos | Top 10 por sede |
| GET | `/api/indicators/first-time` | Ambos | Personas primera vez |
| GET | `/api/indicators/income` | OPERADOR | Ingresos economicos |
| GET | `/api/indicators/top3-operators` | ADMIN | Top 3 operadores semana |
| GET | `/api/indicators/top3-branches` | ADMIN | Top 3 sedes facturacion |

### Notificaciones (Microservicio 8081)
| Metodo | Endpoint | Descripcion |
|--------|----------|-------------|
| POST | `/api/notifications` | Enviar notificacion (simulado) |

## Autenticacion

Todos los endpoints (excepto login y swagger) requieren JWT en el header:
```
Authorization: Bearer <token>
```

El token se obtiene con `POST /api/auth/login` y tiene una expiracion de 6 horas.

## Swagger

Disponible en: `http://localhost:8080/swagger-ui.html`

## Coleccion Postman

Importar el archivo `postman_collection.json` ubicado en la raiz del proyecto.

## Estructura del Proyecto

```
src/main/java/com/example/coworkingsempresariales/
├── client/              # Clientes HTTP (NotificationClient)
├── config/              # Configuracion (Security, AppConfig, DataLoader)
├── controller/          # Controllers REST
├── dto/                 # Data Transfer Objects
├── entity/              # Entidades JPA
│   └── enums/           # Enums (Role, CouponState)
├── exception/           # Manejo global de excepciones
├── repository/          # Repositorios JPA
├── security/            # JWT (JwtUtil, Filter, UserDetailsService)
└── service/             # Servicios (interfaces)
    └── impl/            # Implementaciones
```
