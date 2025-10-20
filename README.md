
# 🏛️ Municipio Central — Microservicios (Java 17, Spring Boot 3 + Spring Cloud)

Este monorepo implementa el ecosistema de **microservicios** para el caso de examen, con **arquitectura hexagonal** por servicio, **descubrimiento (Eureka)**, **configuración centralizada (Config Server)** y **API Gateway**.

> Servicios incluidos: `eureka-server`, `config-server`, `gateway-service`, `auth-service`, `citizens-service`, `records-service`, `documents-service`.

---

## ⚙️ Tecnologías principales

- **Java 17**, **Gradle 8+**
- **Spring Boot 3.2.x**, **Spring Cloud 2023.0.x**
- **Spring WebFlux** (reactivo)
- **Spring Cloud Netflix**: **Eureka Server/Client**
- **Spring Cloud Config Server**
- **Spring Cloud Gateway**
- **R2DBC + PostgreSQL** (documents-service; los demás listos para conectar)
- **OpenPDF** (generación de PDFs en documents-service)
- **RSA Sign (demo)**, extensible a HSM/KMS
- **Lombok** (boilerplate)

---

## 🧱 Arquitectura general

```
             ┌────────────────────────────┐
             │       Gateway Service      │  (8080)
             │   (Spring Cloud Gateway)   │
             └──────────────┬─────────────┘
                            │ lb://
                            ▼
      ┌──────────────────────────────────────────────┐
      │                  Services                    │
      │  Auth  | Citizens | Records | Documents     │  (puerto 0 = aleatorio)
      └──────────────────────────────────────────────┘
                            │
                            ▼
           ┌──────────────────────────────────┐
           │  Eureka (8761) + Config (8888)   │
           └──────────────────────────────────┘
```

### Hexagonal por servicio
```
domain  ->  application  ->  infrastructure(web/persistence/pdf/storage/sign)
```

---

## 🗂️ Estructura del repositorio (resumen)

```
/eureka-server
/config-server
  └─ src/main/resources/configs/
     ├─ application.yml                 # global
     ├─ gateway-service.yml             # rutas del gateway
     ├─ auth-service.yml                # propiedades del servicio
     ├─ citizens-service.yml
     ├─ records-service.yml
     └─ documents-service.yml
/gateway-service
/auth-service
/citizens-service
/records-service
/documents-service
```

> Cada microservicio sigue paquetes por capa: `domain/`, `application/`, `infrastructure/` (hexagonal).

---

## 📦 Configuración (Config Server)

### 1) `config-server/src/main/resources/configs/application.yml` (global)
```yaml
spring:
  cloud:
    config:
      allow-override: true
      override-none: false
      override-system-properties: false

management:
  endpoints:
    web:
      exposure:
        include: "*"
```

### 2) `configs/gateway-service.yml`
```yaml
spring:
  application:
    name: gateway-service
  cloud:
    gateway:
      routes:
        - id: records
          uri: lb://records-service
          predicates: [ Path=/api/records/** ]
        - id: citizens
          uri: lb://citizens-service
          predicates: [ Path=/api/citizens/** ]
        - id: documents
          uri: lb://documents-service
          predicates: [ Path=/api/documents/** ]
        - id: auth
          uri: lb://auth-service
          predicates: [ Path=/auth/** ]
eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
server:
  port: 8080
```

### 3) `configs/documents-service.yml` (ejemplo específico)
```yaml
spring:
  application:
    name: documents-service
  r2dbc:
    url: r2dbc:postgresql://localhost:5432/documentsdb
    username: documents
    password: documents

storage:
  local:
    base-path: ./data/docs

sign:
  enabled: true
  key-alias: demo

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
server:
  port: 0
```

> Crea también `auth-service.yml`, `citizens-service.yml`, `records-service.yml` según lo que necesites (puertos, DB, etc.).

---

## 🧪 Requisitos previos

- **JDK 17** en `JAVA_HOME`
- **PostgreSQL** (solo para `documents-service` por defecto)
  - Base: `documentsdb`
  - Usuario: `documents` / `documents` (ajusta en el YAML)
  - Tablas sugeridas incluidas en el README del documents-service (o usa Flyway)
- **Puertos libres**: 8761 (Eureka), 8888 (Config), 8080 (Gateway)

---

## 🚀 Ejecución — Orden recomendado

En **ventanas separadas** o usando el panel Gradle (IntelliJ/STS).

1. **Eureka Server (8761)**
   ```bash
   cd eureka-server
   ./gradlew bootRun
   ```

2. **Config Server (8888)**
   ```bash
   cd config-server
   ./gradlew bootRun
   ```

3. **Gateway Service (8080)**
   ```bash
   cd gateway-service
   ./gradlew bootRun
   ```

4. **Servicios de negocio** (puerto aleatorio: `server.port: 0`)
   ```bash
   cd auth-service && ./gradlew bootRun
   cd citizens-service && ./gradlew bootRun
   cd records-service && ./gradlew bootRun
   cd documents-service && ./gradlew bootRun
   ```

> Verifica el **Eureka Dashboard** en `http://localhost:8761` para confirmar que todos están registrados.

---

## 🔗 Configuración del cliente (cada microservicio)

En `src/main/resources/application.yml` de cada servicio:
```yaml
spring:
  application:
    name: <nombre-del-servicio>
  config:
    import: "optional:configserver:"   # carga configs desde Config Server
eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
server:
  port: 0
```

---

## 🧭 Endpoints (vía Gateway http://localhost:8080)

> Los siguientes cURL/Postman pasan **por el Gateway** y balancean mediante **Eureka**.

### 1) Auth Service
**Login**
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin"}'
```
_Rpta esperada (demo)_: `{"accessToken":"jwt-dummy","refreshToken":"refresh-dummy"}`

**Refresh**
```bash
curl -X POST http://localhost:8080/auth/refresh \
  -H "Content-Type: application/json" \
  -d '{"accessToken":"jwt-dummy","refreshToken":"refresh-dummy"}'
```

### 2) Citizens Service
**Registrar ciudadano**
```bash
curl -X POST http://localhost:8080/api/citizens \
  -H "Content-Type: application/json" \
  -d '{"dni":"12345678","nombre":"Ana","apellido":"Pérez"}'
```

**Buscar por DNI**
```bash
curl http://localhost:8080/api/citizens/12345678
```

**Buscar por nombre**
```bash
curl "http://localhost:8080/api/citizens?name=ana"
```

### 3) Records Service
**Crear acta/registro**
```bash
curl -X POST http://localhost:8080/api/records \
  -H "Content-Type: application/json" \
  -d '{"type":"NACIMIENTO","place":"Lima","date":"2025-01-01","citizenId":"<UUID-DEL-CIUDADANO>"}'
```

**Obtener registro por ID**
```bash
curl http://localhost:8080/api/records/<UUID-DEL-REGISTRO>
```

### 4) Documents Service
**Generar acta (PDF) + versión 1**
```bash
curl -X POST http://localhost:8080/api/documents/actas \
  -H "Content-Type: application/json" \
  -d '{"recordId":"<UUID-REGISTRO>","type":"NACIMIENTO","title":"Acta de Nacimiento"}'
```

**Subir nueva versión (multipart)**
```bash
curl -X POST "http://localhost:8080/api/documents/<UUID-DOCUMENTO>/versions" \
  -H "Content-Type: multipart/form-data" \
  -F "file=@/ruta/a/archivo.pdf"
```

**Listar versiones**
```bash
curl http://localhost:8080/api/documents/<UUID-DOCUMENTO>/versions
```

**Descargar PDF (bytes)**
```bash
curl -L http://localhost:8080/api/documents/<UUID-DOCUMENTO>/versions/1/download \
  -o acta-v1.pdf
```

**Firmar versión**
```bash
curl -X POST "http://localhost:8080/api/documents/<UUID-DOCUMENTO>/versions/1/sign?signer=oficial"
```

**Listar firmas**
```bash
curl http://localhost:8080/api/documents/<UUID-DOCUMENTO>/versions/1/signatures
```

---

## 🧪 Postman (colección rápida)

1. Crea una colección “Municipio Central”.
2. Añade las requests anteriores apuntando a `http://localhost:8080`.
3. (Opcional) Añade variable de entorno `baseUrl = http://localhost:8080` y usa `{{baseUrl}}` en cada request.

---

## 🩺 Health / Actuator
Todos los servicios tienen Actuator habilitado (exposición global en configs):
```
GET http://localhost:<puerto>/actuator/health
```
A través del Gateway (si enrutas `/actuator/**`):
```
GET http://localhost:8080/actuator/health
```

---

## 🧰 Troubleshooting

- **Missing ExternalProject for :** falta `settings.gradle` en el root del subproyecto. Asegúrate de abrir cada servicio en la carpeta que contiene su `settings.gradle`.
- **No conecta a Config Server:** verifica `spring.config.import: "optional:configserver:"` y que `config-server` está arriba en `:8888`.
- **Eureka vacío:** revisa `eureka.client.service-url.defaultZone` en cada servicio y que `eureka-server` está en `:8761`.
- **Postgres (documents-service):** confirma credenciales/puerto; crea DB `documentsdb` y tablas (ver README del documents-service).
- **Puertos ocupados:** cambia en YAML o usa `server.port: 0` para aleatorio.

---

## 🧾 Perfiles y puertos

- Fijos: **Eureka 8761**, **Config 8888**, **Gateway 8080**
- Servicios: **`server.port: 0`** (aleatorio). Para puertos fijos:
```yaml
server:
  port: 8091   # ejemplo
```

---

## 📌 Notas de seguridad

- El `auth-service` expone tokens **dummy** por simplicidad del examen.
- Para entorno real: JWT RS256, filtros en Gateway, CORS, rate limiting.

---

## 👤 Autor

**Luis Ángel Angulo Chuquicondor** — Semi Senior Java Developer  
Arquitectura Hexagonal • Spring Boot • Microservicios Reactivos
