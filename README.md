# Tienda de Móviles
[![CI](https://img.shields.io/github/actions/workflow/status/NereaTM/phone-shop-api/ci.yml?style=for-the-badge&logo=githubactions&logoColor=white&label=CI)](https://github.com/NereaTM/phone-shop-api/actions/workflows/ci.yml)

API REST del catálogo de una tienda de móviles y sus pedidos. Está desarrollada con arquitectura hexagonal.

## Stack

![Java](https://img.shields.io/badge/Java_25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot_4-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![H2](https://img.shields.io/badge/H2-09476B?style=for-the-badge)
![OpenAPI](https://img.shields.io/badge/OpenAPI-6BA539?style=for-the-badge&logo=openapiinitiative&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)
![MapStruct](https://img.shields.io/badge/MapStruct-D0021B?style=for-the-badge)
![Lombok](https://img.shields.io/badge/Lombok-BC4521?style=for-the-badge)
![JUnit5](https://img.shields.io/badge/JUnit5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![Mockito](https://img.shields.io/badge/Mockito-78A641?style=for-the-badge)
![JaCoCo](https://img.shields.io/badge/JaCoCo-B22222?style=for-the-badge)
![Spotless](https://img.shields.io/badge/Spotless-4B32C3?style=for-the-badge)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![Postman](https://img.shields.io/badge/Postman-FF6C37?style=for-the-badge&logo=postman&logoColor=white)

## Requisitos

- JDK 25 o superior
- No hace falta tener Maven instalado: se incluye el *Maven Wrapper* (`mvnw` / `mvnw.cmd`).
- Un archivo `.env` en la raíz del proyecto. Está en `.gitignore`, así que no se incluye en el repositorio. Puedes usar `.env.example` como referencia:
```env
API_KEY=tu_api_key
```

## Arrancar

```bash
./mvnw verify                                  # compila, genera la API y ejecuta tests unitarios + integración
java -jar boot/target/tienda-moviles.jar       # arranca la aplicación en http://localhost:8080
```
También puedes arrancar la aplicación desde IntelliJ ejecutando `com.nertom.tiendamoviles.TiendaMovilesApplication`.

## Arrancar con Docker

Solo hace falta tener Docker instalado. 
Necesitas el archivo `.env` en la raíz del proyecto.

```bash
docker build -t tienda-tlf-back .  # genera la imagen
docker run -d -p 8080:8080 --env-file .env --name tienda-tlf-back tienda-tlf-back  # arranca la aplicación en http://localhost:8080
```

| Comando útiles | Para qué sirve |
|---------|----------------|
| `docker logs -f tienda-tlf-back` | Ver los logs de la aplicación |
| `docker stop tienda-tlf-back` | Parar el contenedor |
| `docker start tienda-tlf-back` | Volver a arrancarlo |
| `docker rm -f tienda-tlf-back` | Borrarlo |
| `docker ps -a` | Ver los contenedores y su estado |

## Perfiles

| Perfil | Para qué sirve | Base de datos | Consola H2 | API key |
|--------|----------------|---------------|------------|---------|
| `dev` (por defecto) | Desarrollo local | H2 en memoria (`tiendamoviles`) | Activa en `/h2-console` | `API_KEY` del `.env` |
| `test` | Ejecución de tests | H2 en memoria (`tiendamoviles-test`) | Desactivada | `test-key` en `application-test.yml` |

Los datos no se conservan: la base de datos se crea de nuevo en cada arranque con `schema.sql` (tablas) y `data.sql` (datos iniciales).

## Swagger UI

Con la aplicación arrancada, puedes consultar la documentación de la API en:

| URL | Qué es |
|-----|--------|
| http://localhost:8080/swagger-ui/index.html | Swagger UI: documentación interactiva para probar los endpoints |
| http://localhost:8080/v3/api-docs | Contrato OpenAPI en JSON |

Para probar los endpoints, pulsa **Authorize** e introduce el valor de `API_KEY` del `.env`. Se enviará en la cabecera `X-API-Key`.


## Endpoints

Todos requieren la cabecera `X-API-Key`.

### Teléfonos

| Método | URL | Qué hace |
|--------|-----|----------|
| GET | `/phones` | Lista los teléfonos con paginación (`page`, `size`) y búsqueda opcional por nombre o marca (`search`) |
| GET | `/phones/{id}` | Devuelve el detalle de un teléfono |
| GET | `/phones/{id}/similar` | Lista los teléfonos similares (misma marca) |
| GET | `/phones/{id}/price` | Devuelve el precio según el almacenamiento (`storage`) |
| POST | `/phones` | Crea un teléfono con sus specs, colores y almacenamientos. El id se genera con el prefijo de `brand` y el nombre (ej. SMG-GALAXY-S24) |
| PUT | `/phones/{id}` | Edita un teléfono: reemplaza sus datos, specs, colores y almacenamientos, y devuelve el detalle actualizado |
| DELETE | `/phones/{id}` | Elimina un teléfono junto con sus specs, colores y almacenamientos |

### Pedidos

| Método | URL | Qué hace |
|--------|-----|----------|
| GET | `/orders` | Lista todos los pedidos |
| GET | `/orders/{id}` | Devuelve el detalle de un pedido |
| POST | `/orders` | Crea un pedido a partir de las líneas del carrito y lo genera como pendiente de pago (`pending_payment`) |
| POST | `/orders/{id}/payment` | Paga un pedido y lo pasa a pagado (`paid`) |
| POST | `/orders/{id}/cancel` | Cancela un pedido y lo pasa a cancelado (`cancelled`) |

### Marcas

| Método | URL | Qué hace |
|--------|-----|----------|
| GET | `/brands` | Lista todas las marcas, activas e inactivas |
| POST | `/brands` | Crea una marca activa con su nombre y un acrónimo de 3 letras |

### Configuración

| Método | URL | Qué hace |
|--------|-----|----------|
| GET | `/settings/order-expiration` | Devuelve el tiempo de caducidad de los pedidos pendientes y la frecuencia del cron |
| PUT | `/settings/order-expiration` | Cambia en caliente los dos valores de la caducidad de los pedidos y la frecuencia del cron |

### Cancelación automática de pedidos

Un cron cancela los pedidos que siguen en `pending_payment` pasado el tiempo de caducidad.

Los valores iniciales se leen de `application.yml`:

| Propiedad | Valor | Qué es |
|-----------|-------|--------|
| `orders.expiration-minutes` | `1440` (24 h) | Tiempo hasta que un pedido pendiente caduca, en minutos |
| `orders.check-interval-seconds` | `60` (1 min) | Cada cuánto salta el cron, en segundos |

Con la aplicación arrancada, se pueden cambiar sin reiniciar con `PUT /settings/order-expiration`. Los cambios se guardan en memoria: al reiniciar, vuelven los valores de `application.yml`.

## Colección de Postman

En `docs/postman/TM-Dev.postman_collection.json` está la colección con todos los endpoints
y sus casos de éxito y error.

1. En Postman: **Import** y selecciona el archivo.
2. En las variables de la colección, rellena:
   - `baseUrl`: por ejemplo `http://localhost:8080`
   - `apiKey`: la clave configurada en tu perfil
3. El resto de variables se rellenan solas

## Arquitectura hexagonal

El núcleo (`domain` y `application`) contiene la lógica de negocio. El exterior se comunica con él a través de adaptadores.

![Hexagonal.png](docs/diagrams/Hexagonal.png)

| Parte | Módulo | Responsabilidad | Ejemplos |
|-------|--------|-----------------|----------|
| Núcleo | `domain` | Entidades, reglas de negocio, excepciones y puertos de entrada y salida | `Phone`, `PhoneNotFoundException`, `GetPhoneListUseCase`, `PhoneRepositoryPort` |
| Núcleo | `application` | Implementa los casos de uso definidos en `domain` | `GetPhoneListUseCaseImpl` |
| Adaptador de entrada | `api-rest` | Define el contrato OpenAPI, recibe las peticiones HTTP, valida la API key, convierte las entidades en DTOs y gestiona los errores | `PhoneApiController`, `ApiKeyFilter`, `GlobalExceptionHandler` |
| Adaptador de salida | `infrastructure` | Implementa `PhoneRepositoryPort` con Spring Data JPA, convierte las entidades JPA en entidades de dominio e inicializa H2 con `schema.sql` y `data.sql` | `JpaPhoneRepositoryAdapter`, `PhoneJpaRepository`, `JpaPhoneMapper` |
| Arranque | `boot` | Inicia la aplicación, contiene la configuración y registra los casos de uso como beans | `TiendaMovilesApplication`, `UseCaseConfiguration` |

### Recorrido de una petición
![Peticion.png](docs/diagrams/Peticion.png)


## Tests

| Tipo | Clases | Qué demuestran |
|------|--------|----------------|
| Dominio | `PhoneTest` | El cálculo del precio y la búsqueda de color y almacenamiento |
| Casos de uso | `*UseCaseImplTest` | La lógica de `application`, con el repositorio simulado |
| Persistencia | `PhoneJpaRepositoryTest`, `JpaPhoneRepositoryAdapterTest`, `JpaBrandRepositoryAdapterTest` | Las consultas y los adaptadores contra H2 |
| API REST | `ApiKeyFilterTest`, `GlobalExceptionHandlerTest` | La validación de la API key y la gestión de errores |
| Integración | `PhoneApiControllerIT`, `OrderApiControllerIT`, `BrandApiControllerIT` | Los endpoints de principio a fin y, en los casos principales, el contrato OpenAPI |

`./mvnw test` ejecuta solo los unitarios; `./mvnw verify` ejecuta también los de integración (`*IT`).


